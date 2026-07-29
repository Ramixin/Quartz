package net.ramixin.quartz;

import net.ramixin.quartz.Instruction.*;

public interface InstructionActions {

    static void execute(Process process) {
        Frame frame = process.currentFrame();
        ProcessStack stack = process.getStack();
        Instruction instruction = null;
        try {
            instruction = frame.nextInstruction();
            if (instruction instanceof DebugInstruction debugInstruction) {
                if (process.debugEnabled()) executeDebug(process, stack, frame, debugInstruction);
                else execute(process);
            } else
                executeNormal(process, stack, frame, instruction);
        } catch (QuartzRuntimeException e) {
            System.err.println(e.getMessage());
            if(instruction != null)
                System.err.println("Instruction: " + instruction);
            process.terminate();
        }
    }

    static void executeNormal(Process process, ProcessStack stack, Frame frame, Instruction instruction) throws QuartzRuntimeException {
        switch(instruction) {
            case PushConstInt(int value) -> stack.push(new Value.Int(value));
            case PushConstString(String value) -> stack.push(new Value.String(value));
            case PushConstBool(boolean value) -> stack.push(new Value.Bool(value));
            case PushConstDouble(double value) -> stack.push(new Value.Double(value));
            case Pop() -> stack.pop();
            case Dup() -> stack.push(stack.peek());
            case Swap() -> {
                Value top = stack.pop();
                Value secondTop = stack.pop();
                stack.push(top);
                stack.push(secondTop);
            }
            case AddInt() -> {
                int first = coerceInt(stack.pop());
                int second = coerceInt(stack.pop());
                stack.push(new Value.Int(first + second));
            }
            case SubInt() -> {
                int first = coerceInt(stack.pop());
                int second = coerceInt(stack.pop());
                stack.push(new Value.Int(second - first));
            }
            case MulInt() -> {
                int first = coerceInt(stack.pop());
                int second = coerceInt(stack.pop());
                stack.push(new Value.Int(second * first));
            }
            case DivInt() -> {
                int first = coerceInt(stack.pop());
                int second = coerceInt(stack.pop());
                stack.push(new Value.Int(second / first));
            }
            case AddDouble() -> {
                double first = coerceDouble(stack.pop());
                double second = coerceDouble(stack.pop());
                stack.push(new Value.Double(second + first));
            }
            case SubDouble() -> {
                double first = coerceDouble(stack.pop());
                double second = coerceDouble(stack.pop());
                stack.push(new Value.Double(second - first));
            }
            case MulDouble() -> {
                double first = coerceDouble(stack.pop());
                double second = coerceDouble(stack.pop());
                stack.push(new Value.Double(second * first));
            }
            case DivDouble() -> {
                double first = coerceDouble(stack.pop());
                double second = coerceDouble(stack.pop());
                stack.push(new Value.Double(second / first));
            }
            case Return() -> {
                stack.popFrame(frame.returnArity());
                process.popFrame();
            }
            case Call(int protoIdx) -> process.pushFrame(protoIdx);
            case LoadLocal(int localIdx) -> {
                Value value = checkBounds(localIdx, frame.locals());
                stack.push(value);
            }
            case StoreLocal(int localIdx) -> frame.locals()[localIdx] = stack.pop();
            default -> throw new UnsupportedOperationException("Instruction not supported yet: " + instruction);
        }
    }

    static void executeDebug(Process process, ProcessStack stack, Frame frame, DebugInstruction instruction) throws QuartzRuntimeException {
        switch(instruction) {
            case DebugInstruction.Print(String message) -> System.out.println(message);
            case DebugInstruction.PrintStack() -> System.out.println(stack);
            case DebugInstruction.Run(DebugRunnable runnable) -> runnable.run(process, frame, stack);
            default -> throw new UnsupportedOperationException("Instruction not supported yet: " + instruction);
        }
    }

    static <T> T checkBounds(int index, T[] array) throws QuartzRuntimeException {
        if(index < 0 || index >= array.length) {
            throw new QuartzRuntimeException("Index %s out of bounds for size %s", index, array.length);
        }
        return array[index];
    }

    static int enforceInt(Value value) throws QuartzRuntimeException {
        if(value instanceof Value.Int(int intVal)) return intVal;
        throw new QuartzRuntimeException("Expected INT value, got %s", value.type());
    }

    static int coerceInt(Value value) throws QuartzRuntimeException {
        if(value instanceof Value.Int(int intVal)) return intVal;
        if(value instanceof Value.Double(double doubleVal)) return (int) doubleVal;
        throw new QuartzRuntimeException("Expected INT or DOUBLE value, got %s", value.type());
    }

    static double coerceDouble(Value value) throws QuartzRuntimeException {
        if(value instanceof Value.Int(int intVal)) return intVal;
        if(value instanceof Value.Double(double doubleVal)) return doubleVal;
        throw new QuartzRuntimeException("Expected INT or DOUBLE value, got %s", value.type());
    }

}

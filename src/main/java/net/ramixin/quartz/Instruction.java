package net.ramixin.quartz;

public sealed interface Instruction {

    record PushConstInt(int value) implements Instruction {}

    record PushConstString(String value) implements Instruction {}

    record PushConstBool(boolean value) implements Instruction {}

    record PushConstDouble(double value) implements Instruction {}

    record Pop() implements Instruction {}

    record AddInt() implements Instruction {}

    record SubInt() implements Instruction {}

    record MulInt() implements Instruction {}

    record DivInt() implements Instruction {}

    record AddDouble() implements Instruction {}

    record SubDouble() implements Instruction {}

    record MulDouble() implements Instruction {}

    record DivDouble() implements Instruction {}

    record Dup() implements Instruction {}

    record Swap() implements Instruction {}

    record StoreLocal(int localIdx) implements Instruction {}

    record LoadLocal(int localIdx) implements Instruction {}

    record Return() implements Instruction {}

    record Call(int protoIdx) implements Instruction {}

    record Closure(int protoIdx, int[] localIdxs, int[] upvalueIdxs) implements Instruction {}

    record CallClosure() implements Instruction {}

    sealed interface DebugInstruction extends Instruction {

        record Print(String message) implements DebugInstruction {}

        record PrintStack() implements DebugInstruction {}

        record Run(DebugRunnable runnable) implements DebugInstruction {}

    }

}

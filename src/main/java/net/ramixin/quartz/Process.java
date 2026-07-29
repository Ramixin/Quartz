package net.ramixin.quartz;

import java.util.ArrayDeque;

public class Process {

    private final ProgramFile programFile;
    private final ArrayDeque<Frame> frames = new ArrayDeque<>();
    private final ProcessStack stack = new ProcessStack();
    private final boolean debug;
    private boolean terminated = false;

    public Process(ProgramFile programFile, boolean debug) {
        this.programFile = programFile;
        this.debug = debug;
        Prototype proto = programFile.prototypes()[0];
        if(proto.localCount() != 0)
            throw new IllegalArgumentException("First prototype must have no locals");
        else if(proto.upValueTypes().length != 0)
            throw new IllegalArgumentException("First prototype must have no upvalues");
        frames.push(new Frame(proto, new Value[0], new UpValueRef.Heap[0], proto.returnArity()));
        stack.pushFrame();
    }

    public void step() {
        if(frames.isEmpty()) return;
        InstructionActions.execute(this);
    }

    public boolean isRunning() {
        return !frames.isEmpty() && !terminated;
    }

    public void terminate() {
        terminated = true;
    }

    public Value[] getReturnValues() {
        if(isRunning())
            throw new IllegalStateException("Process is not done");
        else if(terminated)
            throw new IllegalStateException("Process has terminated");
        return stack.getStack();
    }

    public boolean debugEnabled() {
        return debug;
    }

    protected ProcessStack getStack() {
        return stack;
    }

    protected Frame currentFrame() {
        return frames.peekFirst();
    }

    protected void popFrame() {
        frames.pop();
    }

    public ExitCode exitCode() {
        if(isRunning())
            throw new IllegalStateException("Process is not done");
        return terminated ? ExitCode.FAILURE : ExitCode.SUCCESS;
    }

    protected void pushFrame(int protoIdx) throws QuartzRuntimeException {
        pushFrame(getPrototype(protoIdx), new UpValueRef.Heap[0]);
    }

    protected void pushFrame(Prototype proto, UpValueRef.Heap[] upValues) throws QuartzRuntimeException {
        Value[] locals = new Value[proto.localTypes().length];
        for(int i = 0; i < proto.argCount(); i++) {
            Value val = stack.pop();
            if(val.type() != proto.localTypes()[i])
                throw new QuartzRuntimeException("local %s is of type %s instead of %s", i, val.type(), proto.localTypes()[i]);
            locals[i] = val;
        }
        stack.pushFrame();
        frames.push(new Frame(proto, locals, upValues, proto.returnArity()));
    }

    protected Prototype getPrototype(int protoIdx) throws QuartzRuntimeException {
        if(programFile.prototypes().length <= protoIdx || protoIdx < 0)
            throw new QuartzRuntimeException("Invalid prototype index %s for file with %s prototype(s)", protoIdx, programFile.prototypes().length);
        return programFile.prototypes()[protoIdx];
    }

}

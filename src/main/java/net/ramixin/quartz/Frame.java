package net.ramixin.quartz;

public final class Frame {

    private final Prototype prototype;
    private final Value[] locals;
    private final UpValueRef[] upValues;
    private final int returnArity;

    private int pc = 0;

    public Frame(Prototype prototype, Value[] locals, UpValueRef[] upValues, int returnArity) {
        this.prototype = prototype;
        this.locals = locals;
        this.upValues = upValues;
        this.returnArity = returnArity;
    }

    public Prototype prototype() {
        return prototype;
    }

    public Value[] locals() {
        return locals;
    }

    public UpValueRef[] upValues() {
        return upValues;
    }

    public Instruction nextInstruction() throws QuartzRuntimeException {
        if(pc >= prototype.instructions().length)
            throw new QuartzRuntimeException("Prototype did not end with RETURN");
         return prototype.instructions()[pc++];
    }

    public int pc() {
        return pc-1;
    }

    public int returnArity() {
        return returnArity;
    }

}

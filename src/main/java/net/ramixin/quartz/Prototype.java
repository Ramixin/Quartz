package net.ramixin.quartz;

import java.util.Objects;

public record Prototype(Instruction[] instructions, int argCount, Value.Type[] upValueTypes, Value.Type[] returnTypes, Value.Type... localTypes) {

    public int localCount() {
        return localTypes.length;
    }

    public int returnArity() {
        return returnTypes.length;
    }

    public static class Builder {
        private Instruction[] instructions;
        private int argCount = -1;
        private Value.Type[] upValueTypes = new Value.Type[0];
        private Value.Type[] returnTypes = new Value.Type[0];
        private Value.Type[] localTypes = new Value.Type[0];

        public Builder instructions(Instruction... instructions) {
            this.instructions = instructions;
            return this;
        }

        public Builder argCount(int argCount) {
            this.argCount = argCount;
            return this;
        }

        public Builder upValueTypes(Value.Type... upValueTypes) {
            this.upValueTypes = upValueTypes;
            return this;
        }

        public Builder returnTypes(Value.Type... returnTypes) {
            this.returnTypes = returnTypes;
            return this;
        }

        public Builder localTypes(Value.Type... localTypes) {
            this.localTypes = localTypes;
            return this;
        }

        public Prototype build() {
            Objects.requireNonNull(instructions);
            if(argCount < 0) throw new IllegalArgumentException("argCount must be set");
            return new Prototype(instructions, argCount, upValueTypes, returnTypes, localTypes);
        }
    }

}

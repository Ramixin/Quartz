package net.ramixin.quartz;

public interface Value extends Sizeable {

    Type type();

    record Int(int value) implements Value {
        @Override
        public Type type() {
            return Type.INT;
        }

        @Override
        public int size() {
            return 1;
        }
    }

    record Double(double value) implements Value {
        @Override
        public Type type() {
            return Type.DOUBLE;
        }

        @Override
        public int size() {
            return 2;
        }
    }

    record Bool(boolean value) implements Value {
        @Override
        public Type type() {
            return Type.BOOL;
        }

        @Override
        public int size() {
            return 1;
        }
    }

    record String(java.lang.String value) implements Value {
        @Override
        public Type type() {
            return Type.STRING;
        }

        @Override
        public int size() {
            return value.length();
        }
    }

    record Reference(HeapObject object) implements Value {
        @Override
        public Type type() {
            return Type.REFERENCE;
        }

        @Override
        public int size() {
            return object.size();
        }
    }

    enum Type {
        INT,
        DOUBLE,
        BOOL,
        STRING,
        REFERENCE
    }
}

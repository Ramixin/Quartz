package net.ramixin.quartz;

public sealed interface HeapObject extends Sizeable {

    record ValueObject(Value value) implements HeapObject {
        @Override
        public int size() {
            return 1;
        }
    }

    record ArrayObject(Value.Type type, Value[] array) implements HeapObject {
        @Override
        public int size() {
            return array.length > 0 ? array[0].size() * array.length : 0;
        }
    }

    record StructObject(StructType type, Value[] fields) implements HeapObject {
        @Override
        public int size() {
            int size = 0;
            for (Value field : fields) {
                size += field.size();
            }
            return size;
        }
    }

    record ClosureObject(Prototype prototype, UpValueRef[] upValues) implements HeapObject {
        @Override
        public int size() {
            int size = 1;
            for (UpValueRef upValue : upValues) {
                if (upValue instanceof UpValueRef.Heap(ValueObject value)) {
                    size += value.size();
                }
            }
            return size;
        }
    }

}

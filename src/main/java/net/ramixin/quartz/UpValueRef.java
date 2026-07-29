package net.ramixin.quartz;

public sealed interface UpValueRef {

    record Local(int index) implements UpValueRef {}

    record Heap(HeapObject.ValueObject upValue) implements UpValueRef {}

}

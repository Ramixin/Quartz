package net.ramixin.quartz;

import java.util.Arrays;
import java.util.Stack;

public class ProcessStack {

    private Value[] stack = new Value[64];
    private int top = 0;
    private final Stack<Integer> frameTops = new Stack<>();

    public void push(Value value) {
        stack[top++] = value;
        evaluateCapacity();
    }

    public Value pop() throws QuartzRuntimeException {
        if(top == 0)
            throw new QuartzRuntimeException("Stack underflow");
        return stack[--top];
    }

    public Value peek() throws QuartzRuntimeException {
        if(top == 0)
            throw new QuartzRuntimeException("Stack underflow");
        return stack[top-1];
    }

    public void pushFrame() {
        frameTops.push(top);
    }

    public void popFrame(int returnArity) throws QuartzRuntimeException {
        int top = frameTops.pop();
        if(this.top - top != returnArity)
            throw new QuartzRuntimeException("return arity %s does not match %s value(s) left on the stack", returnArity, this.top - top);
    }

    public Value[] getStack() {
        return Arrays.copyOfRange(stack, 0, top);
    }

    private void evaluateCapacity() {
        if (top == stack.length) {
            Value[] newStack = new Value[stack.length * 2];
            System.arraycopy(stack, 0, newStack, 0, stack.length);
            stack = newStack;
        }
    }

    @Override
    public String toString() {
        return "Top: " + top +" | " + Arrays.toString(getStack());
    }
}

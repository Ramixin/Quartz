package net.ramixin.quartz;

@FunctionalInterface
public interface DebugRunnable {

    void run(Process process, Frame frame, ProcessStack stack);

}

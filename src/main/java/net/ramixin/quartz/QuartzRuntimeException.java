package net.ramixin.quartz;

public class QuartzRuntimeException extends Exception {

    public QuartzRuntimeException(String message) {
        super(message);
    }

    public QuartzRuntimeException(String message, Object... args) {
        super(String.format(message, args));
    }
}

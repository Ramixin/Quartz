package net.ramixin.quartz;

import java.util.Arrays;

public record ProgramFile(Prototype... prototypes) {

    public ProgramFile(Prototype.Builder... builders) {
        this(Arrays.stream(builders).map(Prototype.Builder::build).toArray(Prototype[]::new));
    }

}

import net.ramixin.quartz.*;
import net.ramixin.quartz.Process;

import java.util.Arrays;

public interface TestUtil {

    static Value[] createProcess(Prototype.Builder... builders) {
        ProgramFile program = new ProgramFile(builders);
        Process process = new Process(program, true);
        while(process.isRunning()) process.step();
        assert process.exitCode() == ExitCode.SUCCESS : "Process exited with code " + process.exitCode();
        int expectedReturnArity = program.prototypes()[0].returnArity();
        Value[] returnValues = process.getReturnValues();
        assert returnValues.length == expectedReturnArity : "Expected " + expectedReturnArity + " return values, got " + Arrays.toString(returnValues);
        Value.Type[] expectedReturnTypes = program.prototypes()[0].returnTypes();
        for(int i = 0; i < expectedReturnTypes.length; i++)
            assert returnValues[i].type() == expectedReturnTypes[i] : "Expected " + expectedReturnTypes[i] + " return value, got " + returnValues[i].type() + " at index " + i;
        return returnValues;
    }

}

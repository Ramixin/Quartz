import net.ramixin.quartz.Instruction;
import net.ramixin.quartz.Prototype;
import net.ramixin.quartz.Value;
import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicBoolean;

public class ProcessTests {

    @Test
    public void runsToEndTest() {
        AtomicBoolean ran = new AtomicBoolean(false);
        TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(
                                new Instruction.DebugInstruction.Run((_, _, _) -> ran.set(true)),
                                new Instruction.Return()
                        )
                        .argCount(0)
        );
        assert ran.get() : "Did not run";
    }

    @Test
    public void returnsTest() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(
                                new Instruction.PushConstInt(1),
                                new Instruction.PushConstString("hello"),
                                new Instruction.Return()
                        )
                        .argCount(0)
                        .returnTypes(Value.Type.INT, Value.Type.STRING)
        );

        Value.Int intValue = (Value.Int) values[0];
        assert intValue.value() == 1 : "Expected 1, got " + intValue.value();

        Value.String stringValue = (Value.String) values[1];
        assert stringValue.value().equals("hello") : "Expected 'hello', got '" + stringValue.value() + "'";
    }

}

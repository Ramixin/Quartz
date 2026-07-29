import net.ramixin.quartz.Instruction;
import net.ramixin.quartz.Prototype;
import net.ramixin.quartz.Value;
import org.junit.jupiter.api.Test;

public class ArithmeticTests {

    @Test
    public void testAdd() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(
                                new Instruction.PushConstInt(2),
                                new Instruction.PushConstDouble(3.14),
                                new Instruction.AddDouble(),
                                new Instruction.PushConstInt(2),
                                new Instruction.PushConstDouble(3.14),
                                new Instruction.AddDouble(),
                                new Instruction.Return()
                        )
                        .returnTypes(Value.Type.INT, Value.Type.DOUBLE)
                        .argCount(0)
        );
        Value.Int intValue = (Value.Int) values[0];
        assert intValue.value() == 5 : "Expected 5, got " + intValue.value();
    }

}

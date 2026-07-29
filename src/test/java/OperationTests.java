import net.ramixin.quartz.Instruction;
import net.ramixin.quartz.Prototype;
import net.ramixin.quartz.Value;
import org.junit.jupiter.api.Test;

public class OperationTests {

    @Test
    public void testPop() {
        TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(
                                new Instruction.PushConstInt(1),
                                new Instruction.Pop(),
                                new Instruction.Return()
                        )
                        .argCount(0)
        );
    }

    @Test
    public void TestDup() {
        int i = (int) (Math.random() * 779);
        Value[] values = TestUtil.createProcess(
                 new Prototype.Builder()
                         .instructions(
                                 new Instruction.PushConstInt(i),
                                 new Instruction.Dup(),
                                 new Instruction.Return()
                         )
                         .returnTypes(Value.Type.INT, Value.Type.INT)
                         .argCount(0)
        );
        Value.Int intValue = (Value.Int) values[0];
        assert intValue.value() == i : "Expected " + i + ", got " + intValue.value();
        Value.Int intValue2 = (Value.Int) values[1];
        assert intValue2.value() == i : "Expected " + i + ", got " + intValue2.value();
    }

    @Test
    public void TestSwap() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(
                                new Instruction.PushConstInt(1),
                                new Instruction.PushConstInt(2),
                                new Instruction.Swap(),
                                new Instruction.Return()
                        )
                        .returnTypes(Value.Type.INT, Value.Type.INT)
                        .argCount(0)
        );
        Value.Int intValue = (Value.Int) values[0];
        assert intValue.value() == 2 : "Expected 2, got " + intValue.value();
        Value.Int intValue2 = (Value.Int) values[1];
        assert intValue2.value() == 1 : "Expected 1, got " + intValue2.value();
    }

}

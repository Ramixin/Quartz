import net.ramixin.quartz.Instruction;
import net.ramixin.quartz.Prototype;
import net.ramixin.quartz.Value;
import org.junit.jupiter.api.Test;

public class ConstTests {

    @Test
    public void testPushConstInt() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(new Instruction.PushConstInt(1), new Instruction.Return())
                        .argCount(0)
                        .returnTypes(Value.Type.INT)

        );
        Value.Int intValue = (Value.Int) values[0];
        assert intValue.value() == 1 : "Expected 1, got " + intValue.value();
    }

    @Test
    public void testPushConstString() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(new Instruction.PushConstString("hello"), new Instruction.Return())
                        .argCount(0)
                        .returnTypes(Value.Type.STRING)
        );
        Value.String stringValue = (Value.String) values[0];
        assert stringValue.value().equals("hello") : "Expected 'hello', got '" + stringValue.value() + "'";
    }

    @Test
    public void testPushConstBool() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(new Instruction.PushConstBool(true), new Instruction.Return())
                        .argCount(0)
                        .returnTypes(Value.Type.BOOL)
        );
        Value.Bool booleanValue = (Value.Bool) values[0];
        assert booleanValue.value() : "Expected true, got false";
    }

    @Test
    public void testPushConstDouble() {
        Value[] values = TestUtil.createProcess(
                new Prototype.Builder()
                        .instructions(new Instruction.PushConstDouble(1.0), new Instruction.Return())
                        .argCount(0)
                        .returnTypes(Value.Type.DOUBLE)
        );
        Value.Double doubleValue = (Value.Double) values[0];
        assert doubleValue.value() == 1.0 : "Expected 1.0, got " + doubleValue.value();
    }

}

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadTokenReopensValve() {

        SmartMeter meter = new SmartMeter("KIS001", 100);

        meter.recordConsumption(3); // Costs UGX 150, closes valve

        meter.loadToken(500);

        assertTrue(meter.isValveOpen());
    }

    @Test
    public void testConsumptionClosesValve() {

        SmartMeter meter = new SmartMeter("KIS002", 100);

        meter.recordConsumption(3); // Costs UGX 150

        assertFalse(meter.isValveOpen());
    }
}

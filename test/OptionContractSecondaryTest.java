import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * JUnit test class for OptionContractSecondary methods.
 */
public class OptionContractSecondaryTest {

    @Test
    public void testIsInTheMoneyCallSPY() {
        OptionContract1L contract = new OptionContract1L(
                "SPY", "call", 500.0, "2026-05-17",
                8.50, 0.50, 0.06, 0.15, -0.07);
        assertEquals(true, contract.isInTheMoney(520.0));
    }

    @Test
    public void testIsNotInTheMoneyCallNVDA() {
        OptionContract1L contract = new OptionContract1L(
                "NVDA", "call", 1000.0, "2026-05-17",
                12.50, 0.55, 0.10, 0.20, -0.08);
        assertEquals(false, contract.isInTheMoney(950.0));
    }

    @Test
    public void testIsInTheMoneyPutPLTR() {
        OptionContract1L contract = new OptionContract1L(
                "PLTR", "put", 90.0, "2026-06-21",
                4.20, -0.42, 0.09, 0.11, -0.05);
        assertEquals(true, contract.isInTheMoney(80.0));
    }

    @Test
    public void testIsNotInTheMoneyPutTSM() {
        OptionContract1L contract = new OptionContract1L(
                "TSM", "put", 180.0, "2026-06-21",
                3.80, -0.38, 0.07, 0.09, -0.04);
        assertEquals(false, contract.isInTheMoney(190.0));
    }

    @Test
    public void testIntrinsicValueCallLMT() {
        OptionContract1L contract = new OptionContract1L(
                "LMT", "call", 450.0, "2026-05-17",
                6.00, 0.40, 0.07, 0.10, -0.04);
        assertEquals(10.0, contract.intrinsicValue(460.0), 0.001);
    }

    @Test
    public void testIntrinsicValueCallZeroPANW() {
        OptionContract1L contract = new OptionContract1L(
                "PANW", "call", 380.0, "2026-05-17",
                7.20, 0.48, 0.08, 0.13, -0.06);
        assertEquals(0.0, contract.intrinsicValue(370.0), 0.001);
    }

    @Test
    public void testIntrinsicValuePutNET() {
        OptionContract1L contract = new OptionContract1L(
                "NET", "put", 120.0, "2026-05-17",
                4.50, -0.44, 0.09, 0.12, -0.05);
        assertEquals(10.0, contract.intrinsicValue(110.0), 0.001);
    }

    @Test
    public void testTimeValueSPY() {
        OptionContract1L contract = new OptionContract1L(
                "SPY", "call", 500.0, "2026-05-17",
                8.50, 0.50, 0.06, 0.15, -0.07);
        assertEquals(8.50, contract.timeValue(490.0), 0.001);
    }

    @Test
    public void testGetDeltaNVDA() {
        OptionContract1L contract = new OptionContract1L(
                "NVDA", "call", 950.0, "2026-05-17",
                12.50, 0.55, 0.10, 0.20, -0.08);
        assertEquals(0.55, contract.getDelta(), 0.001);
    }

    @Test
    public void testGetGammaPLTR() {
        OptionContract1L contract = new OptionContract1L(
                "PLTR", "call", 90.0, "2026-06-21",
                4.20, 0.42, 0.09, 0.11, -0.05);
        assertEquals(0.09, contract.getGamma(), 0.001);
    }

    @Test
    public void testGetVegaTSM() {
        OptionContract1L contract = new OptionContract1L(
                "TSM", "put", 180.0, "2026-06-21",
                3.80, -0.38, 0.07, 0.09, -0.04);
        assertEquals(0.09, contract.getVega(), 0.001);
    }

    @Test
    public void testGetThetaLMT() {
        OptionContract1L contract = new OptionContract1L(
                "LMT", "put", 450.0, "2026-05-17",
                6.00, -0.40, 0.07, 0.10, -0.04);
        assertEquals(-0.04, contract.getTheta(), 0.001);
    }

    @Test
    public void testSummaryNET() {
        OptionContract1L contract = new OptionContract1L(
                "NET", "call", 120.0, "2026-05-17",
                4.50, 0.44, 0.09, 0.12, -0.05);
        String summary = contract.summary();
        assertEquals(true, summary.contains("CALL"));
        assertEquals(true,
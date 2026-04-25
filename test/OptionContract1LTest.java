import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * JUnit test class for OptionContract1L kernel methods.
 */
public class OptionContract1LTest {

    @Test
    public void testGetStrikePriceSPY() {
        OptionContract1L contract = new OptionContract1L(
                "SPY", "call", 520.0, "2026-05-17",
                8.50, 0.50, 0.06, 0.15, -0.07);
        assertEquals(520.0, contract.getStrikePrice(), 0.001);
    }

    @Test
    public void testGetStrikePricePLTR() {
        OptionContract1L contract = new OptionContract1L(
                "PLTR", "call", 90.0, "2026-06-21",
                4.20, 0.42, 0.09, 0.11, -0.05);
        assertEquals(90.0, contract.getStrikePrice(), 0.001);
    }

    @Test
    public void testSetStrikePriceLMT() {
        OptionContract1L contract = new OptionContract1L(
                "LMT", "put", 450.0, "2026-05-17",
                6.00, -0.40, 0.07, 0.10, -0.04);
        contract.setStrikePrice(460.0);
        assertEquals(460.0, contract.getStrikePrice(), 0.001);
    }

    @Test
    public void testGetTypeCallNVDA() {
        OptionContract1L contract = new OptionContract1L(
                "NVDA", "call", 950.0, "2026-05-17",
                12.50, 0.55, 0.10, 0.20, -0.08);
        assertEquals("call", contract.getType());
    }

    @Test
    public void testGetTypePutTSM() {
        OptionContract1L contract = new OptionContract1L(
                "TSM", "put", 180.0, "2026-06-21",
                3.80, -0.38, 0.07, 0.09, -0.04);
        assertEquals("put", contract.getType());
    }

    @Test
    public void testGetPremiumPANW() {
        OptionContract1L contract = new OptionContract1L(
                "PANW", "call", 380.0, "2026-05-17",
                7.20, 0.48, 0.08, 0.13, -0.06);
        assertEquals(7.20, contract.getPremium(), 0.001);
    }

    @Test
    public void testSetPremiumNET() {
        OptionContract1L contract = new OptionContract1L(
                "NET", "call", 120.0, "2026-05-17",
                4.50, 0.44, 0.09, 0.12, -0.05);
        contract.setPremium(5.00);
        assertEquals(5.00, contract.getPremium(), 0.001);
    }

    @Test
    public void testIsExpiredSPY() {
        OptionContract1L contract = new OptionContract1L(
                "SPY", "put", 510.0, "2026-01-01",
                6.00, -0.45, 0.06, 0.14, -0.06);
        assertEquals(true, contract.isExpired("2026-04-24"));
    }

    @Test
    public void testIsExpiredFalseNVDA() {
        OptionContract1L contract = new OptionContract1L(
                "NVDA", "call", 1000.0, "2026-12-31",
                15.00, 0.60, 0.11, 0.22, -0.09);
        assertEquals(false, contract.isExpired("2026-04-24"));
    }

    @Test
    public void testClearPLTR() {
        OptionContract1L contract = new OptionContract1L(
/**
 * Use Case 1: Could help a trader analyze a set of option contracts and helps a trader
 * decide which contracts are worth trading based on their Greeks and whether they are in the money.
 */
public class OptionTradeAnalyzer {

    /**
     *
     * @param contract the option contract
     * @param stockPrice the current stock price
     */
    public static void analyzeTrade(OptionContract1L contract,
            double stockPrice) {
        System.out.println("Trade Analysis ");
        System.out.println(contract.summary());
        System.out.println("Current Stock Price: $" + stockPrice);
        System.out.println("In the Money: " + contract.isInTheMoney(stockPrice));
        System.out.println("Intrinsic Value: $" + contract.intrinsicValue(stockPrice));
        System.out.println("Time Value: $" + contract.timeValue(stockPrice));

        if (contract.getGamma() > 0.08) {
            System.out.println("High Gamma - High risk/reward gambling potential");
        } else {
            System.out.println("Low Gamma - Boring stable position");
        }

        if (contract.isExpired("2026-04-24")) {
            System.out.println("This contract is expired!");
        } else {
            System.out.println("Contract is still active.");
        }
        System.out.println();
    }

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // SPY call option
        OptionContract1L spy = new OptionContract1L(
                "SPY", "call", 520.0, "2026-05-17",
                8.50, 0.50, 0.06, 0.15, -0.07);

        // NVDA call option
        OptionContract1L nvda = new OptionContract1L(
                "NVDA", "call", 950.0, "2026-05-17",
                12.50, 0.55, 0.10, 0.20, -0.08);

        // PLTR put option
        OptionContract1L pltr = new OptionContract1L(
                "PLTR", "put", 90.0, "2026-06-21",
                4.20, -0.42, 0.09, 0.11, -0.05);

        // TSM put option
        OptionContract1L tsm = new OptionContract1L(
                "TSM", "put", 180.0, "2026-06-21",
                3.80, -0.38, 0.07, 0.09, -0.04);

        analyzeTrade(spy, 525.0);
        analyzeTrade(nvda, 940.0);
        analyzeTrade(pltr, 85.0);
        analyzeTrade(tsm, 185.0);
    }

}
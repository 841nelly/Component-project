/**
 * Use Case 2: Max Pain Calculator
 * Max pain is a common indicator used in options to identify the price point at which the largest number of options
 * contracts expire worthless.
 */
public class MaxPainCalculator {

    private OptionContract1L[] contracts;
    private int size;

    /**
     * Constructor for the MaxPainCalculator.
     *
     * @param capacity the maximum number of contracts
     */
    public MaxPainCalculator(int capacity) {
        this.contracts = new OptionContract1L[capacity];
        this.size = 0;
    }

    /**
     * Adds a contract to the calculator.
     *
     * @param contract the contract to add
     */
    public void addContract(OptionContract1L contract) {
        assert this.size < this.contracts.length : "Calculator is full";
        this.contracts[this.size] = contract;
        this.size++;
    }

    /**
     * Calculates the total pain at a given price.
     *
     * @param testPrice the price to test
     * @return total intrinsic value of all contracts at testPrice
     */
    public double totalPainAt(double testPrice) {
        double totalPain = 0.0;
        for (int i = 0; i < this.size; i++) {
            totalPain += this.contracts[i].intrinsicValue(testPrice);
        }
        return totalPain;
    }

    /**
     *
     * @param minPrice the minimum price to test
     * @param maxPrice the maximum price to test
     * @param increment the price increment to step by
     * @return the price at which total pain is small
     */
    public double findMaxPain(double minPrice, double maxPrice,
            double increment) {
        double maxPainPrice = minPrice;
        double lowestPain = this.totalPainAt(minPrice);

        double currentPrice = minPrice;
        while (currentPrice <= maxPrice) {
            double pain = this.totalPainAt(currentPrice);
            if (pain < lowestPain) {
                lowestPain = pain;
                maxPainPrice = currentPrice;
            }
            currentPrice += increment;
        }
        return maxPainPrice;
    }

    /**
     *
     * @param minPrice the minimum price to test
     * @param maxPrice the maximum price to test
     * @param increment the price increment to step by
     */
    public void printPainAnalysis(double minPrice, double maxPrice,
            double increment) {
        System.out.println("Max Pain Analysis");


        double currentPrice = minPrice;
        while (currentPrice <= maxPrice) {
            System.out.println("$" + currentPrice + "\t\t$"
                    + this.totalPainAt(currentPrice));
            currentPrice += increment;
        }


        double maxPain = this.findMaxPain(minPrice, maxPrice, increment);
        System.out.println();
        System.out.println("Max Pain Price: $" + maxPain);
        System.out.println("At this price, option buyers lose the most!");
    }

    /**
     * Main method demonstrating the MaxPainCalculator.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        MaxPainCalculator calculator = new MaxPainCalculator(10);

        calculator.addContract(new OptionContract1L(
                "SPY", "call", 510.0, "2026-05-17",
                9.00, 0.55, 0.07, 0.16, -0.07));

        calculator.addContract(new OptionContract1L(
                "SPY", "call", 520.0, "2026-05-17",
                8.50, 0.50, 0.06, 0.15, -0.07));

        calculator.addContract(new OptionContract1L(
                "SPY", "call", 530.0, "2026-05-17",
                6.00, 0.40, 0.05, 0.13, -0.06));

        calculator.addContract(new OptionContract1L(
                "SPY", "put", 510.0, "2026-05-17",
                7.00, -0.45, 0.06, 0.14, -0.06));

        calculator.addContract(new OptionContract1L(
                "SPY", "put", 500.0, "2026-05-17",
                5.50, -0.38, 0.05, 0.12, -0.05));

        calculator.addContract(new OptionContract1L(
                "SPY", "put", 490.0, "2026-05-17",
                3.80, -0.30, 0.04, 0.10, -0.04));
                

        calculator.printPainAnalysis(480.0, 540.0, 5.0);
    }

}
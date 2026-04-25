/**
 * Enhanced interface for the OptionContract component.
 */
public interface OptionContract extends OptionContractKernel {

    /**
     * Returns whether this option contract is in the money.
     *
     * @param stockPrice the current stock price
     * @return true if in the money, false otherwise
     * @requires stockPrice > 0
     * @ensures isInTheMoney = true if contract has intrinsic value
     */
    boolean isInTheMoney(double stockPrice);

    /**
     * Returns the intrinsic value of this option contract.
     *
     * @param stockPrice the current stock price
     * @return the intrinsic value (>= 0)
     * @requires stockPrice > 0
     * @ensures intrinsicValue >= 0
     */
    double intrinsicValue(double stockPrice);

    /**
     * Returns the time value of this option contract.
     *
     * @param stockPrice the current stock price
     * @return the time value
     * @requires stockPrice > 0
     * @ensures timeValue = premium - intrinsicValue
     */
    double timeValue(double stockPrice);

    /**
     * Returns the delta of this option contract.
     *
     * @return the delta value
     * @ensures getDelta = the rate of change of premium per $1 move in stock
     */
    double getDelta();

    /**
     * Returns the gamma of this option contract.
     *
     * @return the gamma value
     * @ensures getGamma = the rate of change of delta per $1 move in stock
     */
    double getGamma();

    /**
     * Returns the vega of this option contract.
     *
     * @return the vega value
     * @ensures getVega = the rate of change of premium per 1% change in volatility
     */
    double getVega();

    /**
     * Returns the theta of this option contract.
     *
     * @return the theta value
     * @ensures getTheta = the daily time decay of the premium
     */
    double getTheta();

    /**
     * Returns a formatted summary of this option contract.
     *
     * @return a string summary of the contract
     * @ensures summary = a human-readable description of this contract
     */
    String summary();

}
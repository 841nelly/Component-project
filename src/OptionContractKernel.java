import components.standard.Standard;

/**
 * Kernel interface for the OptionContract component.
 *
 */
public interface OptionContractKernel extends Standard<OptionContract> {

    /**
     * Returns the strike price of option contract.
     *
     * @return the strike price
     * @ensures getStrikePrice = [the strike price of this contract]
     */
    double getStrikePrice();

    /**
     * Sets the strike price of this option contract.
     *
     * @param price the new strike price
     * @requires price > 0
     * @ensures this.strikePrice = price
     */
    void setStrikePrice(double price);

    /**
     * Returns the type of this option contract.
     *
     * @return "call" or "put"
     * @ensures getType = the type of this contract
     */
    String getType();

    /**
     * Returns the premium of this option contract.
     *
     * @return the premium
     * @ensures getPremium = the premium of this contract
     */
    double getPremium();

    /**
     * Sets the premium of this option contract.
     *
     * @param premium the new premium
     * @requires premium >= 0
     * @ensures this.premium = premium
     */
    void setPremium(double premium);

    /**
     * Returns whether this option contract has expired.
     *
     * @param currentDate the current date in YYYY-MM-DD format
     * @return true if expired, false otherwise
     * @requires currentDate is a valid date string
     * @ensures isExpired = true if expiration is before currentDate
     */
    boolean isExpired(String currentDate);

}
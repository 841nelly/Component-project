/**
 * Abstract class for the OptionContract component.
 */
public abstract class OptionContractSecondary implements OptionContractEnhanced {

    @Override
    public boolean isInTheMoney(double stockPrice) {
        assert stockPrice > 0 : "Violation of: stockPrice > 0";
        if (this.getType().equals("call")) {
            return stockPrice > this.getStrikePrice();
        } else {
            return stockPrice < this.getStrikePrice();
        }
    }

    @Override
    public double intrinsicValue(double stockPrice) {
        assert stockPrice > 0 : "Violation of: stockPrice > 0";
        if (this.getType().equals("call")) {
            return Math.max(0, stockPrice - this.getStrikePrice());
        } else {
            return Math.max(0, this.getStrikePrice() - stockPrice);
        }
    }

    @Override
    public double timeValue(double stockPrice) {
        assert stockPrice > 0 : "Violation of: stockPrice > 0";
        return this.getPremium() - this.intrinsicValue(stockPrice);
    }

    @Override
    public String summary() {
        return this.getType().toUpperCase()
                + " Strike: $" + this.getStrikePrice()
                + " Premium: $" + this.getPremium()
                + " Delta: " + this.getDelta()
                + " Gamma: " + this.getGamma()
                + " Vega: " + this.getVega()
                + " Theta: " + this.getTheta();
    }

    @Override
    public String toString() {
        return this.summary();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OptionContractSecondary)) {
            return false;
        }
        OptionContractSecondary other = (OptionContractSecondary) obj;
        return this.getStrikePrice() == other.getStrikePrice()
                && this.getType().equals(other.getType())
                && this.getPremium() == other.getPremium();
    }

    @Override
    public int hashCode() {
        return Double.hashCode(this.getStrikePrice())
                + this.getType().hashCode()
                + Double.hashCode(this.getPremium());
    }

}
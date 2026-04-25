/**
 * Kernel implementation of the OptionContract component.
 *
 * Convention: strikePrice > 0, premium >= 0, type is "call" or "put",
 * expiration is a valid date string in YYYY-MM-DD format.
 *
 * Correspondence: this = an option contract with the given ticker, type,
 * strikePrice, expiration, premium, delta, gamma, vega, and theta.
 */
public class OptionContract1L extends OptionContractSecondary {

   
    private String ticker;
    private String type;
    private double strikePrice;
    private String expiration;
    private double premium;
    private double delta;
    private double gamma;
    private double vega;
    private double theta;

    /**
     * Creates a new representation.
     */
    private void createNewRep() {
        this.ticker = "";
        this.type = "call";
        this.strikePrice = 1.0;
        this.expiration = "2026-01-01";
        this.premium = 0.0;
        this.delta = 0.0;
        this.gamma = 0.0;
        this.vega = 0.0;
        this.theta = 0.0;
    }

    /**
     * Default constructor.
     */
    public OptionContract1L() {
        this.createNewRep();
    }

    /**
     * Constructor with all fields.
     *
     * @param ticker the stock ticker symbol
     * @param type "call" or "put"
     * @param strikePrice the strike price
     * @param expiration the expiration date
     * @param premium the option premium
     * @param delta the delta greek
     * @param gamma the gamma greek
     * @param vega the vega greek
     * @param theta the theta greek
     */
    public OptionContract1L(String ticker, String type, double strikePrice,
            String expiration, double premium, double delta,
            double gamma, double vega, double theta) {
        this.ticker = ticker;
        this.type = type;
        this.strikePrice = strikePrice;
        this.expiration = expiration;
        this.premium = premium;
        this.delta = delta;
        this.gamma = gamma;
        this.vega = vega;
        this.theta = theta;
    }

    @Override
    public double getStrikePrice() {
        return this.strikePrice;
    }

    @Override
    public void setStrikePrice(double price) {
        assert price > 0 : "Violation of: price > 0";
        this.strikePrice = price;
    }

    @Override
    public String getType() {
        return this.type;
    }

    @Override
    public double getPremium() {
        return this.premium;
    }

    @Override
    public void setPremium(double premium) {
        assert premium >= 0 : "Violation of: premium >= 0";
        this.premium = premium;
    }

    @Override
    public boolean isExpired(String currentDate) {
        return this.expiration.compareTo(currentDate) < 0;
    }

    @Override
    public double getDelta() {
        return this.delta;
    }

    @Override
    public double getGamma() {
        return this.gamma;
    }

    @Override
    public double getVega() {
        return this.vega;
    }

    @Override
    public double getTheta() {
        return this.theta;
    }

    @Override
    public void clear() {
        this.createNewRep();
    }

    @Override
    public OptionContract1L newInstance() {
        return new OptionContract1L();
    }

    @Override
    public void transferFrom(Object source) {
        assert source instanceof OptionContract1L :
                "Violation of: source is of dynamic type OptionContract1L";
        OptionContract1L local = (OptionContract1L) source;
        this.ticker = local.ticker;
        this.type = local.type;
        this.strikePrice = local.strikePrice;
        this.expiration = local.expiration;
        this.premium = local.premium;
        this.delta = local.delta;
        this.gamma = local.gamma;
        this.vega = local.vega;
        this.theta = local.theta;
        local.createNewRep();
    }

}
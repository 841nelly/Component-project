public class OptionContract {


    private double delta;
    private double gamma;
    private double vega;
    private double theta;
    private String ticker;
    private String type;
    private double strikePrice;
    private String expiration;
    private double premium;


    public OptionContract(String ticker, String type, double strikePrice,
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

    public double getStrikePrice() {
        return this.strikePrice;
    }

    public String getType() {
        return this.type;
    }

    public double getPremium() {
        return this.premium;
    }

    public boolean isInTheMoney(double stockPrice) {
        if (this.type.equals("call")) {
            return stockPrice > this.strikePrice;
        } else {
            return stockPrice < this.strikePrice;
        }
    }

    public double intrinsicValue(double stockPrice) {
        if (this.type.equals("call")) {
            return Math.max(0, stockPrice - this.strikePrice);
        } else {
            return Math.max(0, this.strikePrice - stockPrice);
        }
    }

=    public String summary() {
        return this.ticker + " " + this.type.toUpperCase() + " $" + this.strikePrice
                + " exp:" + this.expiration + " premium:$" + this.premium
                + " delta:" + this.delta + " gamma:" + this.gamma;
    }

    public static void main(String[] args) {
        OptionContract call = new OptionContract(
                "AAPL", "call", 200.0, "2026-05-17",
                5.50, 0.45, 0.08, 0.12, -0.05);

        OptionContract put = new OptionContract(
                "AAPL", "put", 190.0, "2026-05-17",
                3.20, -0.35, 0.07, 0.10, -0.04);

        double currentPrice = 195.0;

        System.out.println("=== Option Contract Proof of Concept ===");
        System.out.println(call.summary());
        System.out.println("Call in the money: " + call.isInTheMoney(currentPrice));
        System.out.println("Call intrinsic value: $" + call.intrinsicValue(currentPrice));

        System.out.println(put.summary());
        System.out.println("Put in the money: " + put.isInTheMoney(currentPrice));
        System.out.println("Put intrinsic value: $" + put.intrinsicValue(currentPrice));
    }
}
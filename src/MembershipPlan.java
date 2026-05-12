public abstract class MembershipPlan implements Billable {
    private String planCode;
    private String clientName;
    private int months;
    protected double baseMonthlyFee;
    protected boolean autoRenew;

    private static final double VAT_RATE = 0.23;

    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    public abstract String getPlanType();


    public abstract double calculateMonthlyNetPrice();

    @Override
    public double calculateMonthlyGrossPrice() {
        return calculateMonthlyNetPrice() * (1 + VAT_RATE);
    }

    public double calculateTotalNetPrice() {
        return calculateMonthlyNetPrice() * months;
    }

    public final void printSummary() {
        System.out.println("--- Plan type: " + getPlanType() + " ---");
        System.out.println("Client: " + clientName + " (" + planCode + ")");
        System.out.printf("Monthly price (net): %.2f PLN\n", calculateMonthlyNetPrice());
        System.out.printf("Monthly price (gross): %.2f PLN\n", calculateMonthlyGrossPrice());
        System.out.printf("Total prise (net): %.2f PLN\n", calculateTotalNetPrice());
        System.out.println("-----------------------------------");
    }

    public String getPlanCode() { return planCode; }
    public String getClientName() { return clientName; }
    public int getMonths() { return months; }
    public double getBaseMonthlyFee() { return baseMonthlyFee; }
    public boolean isAutoRenew() { return autoRenew; }
    @Override
    public String toString() {
        return String.format("Тип: %s, Code: %s, Client: %s, Time: %d мес., Auto renew: %b",
                getPlanType(), planCode, clientName, months, autoRenew);
    }
}

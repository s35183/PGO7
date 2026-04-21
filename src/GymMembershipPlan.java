public class GymMembershipPlan extends MembershipPlan implements Freezable {
    private int entriesPerMonth;
    private boolean saunaAccess;

    public GymMembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee,
                             boolean autoRenew, int entriesPerMonth, boolean saunaAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.entriesPerMonth = entriesPerMonth;
        this.saunaAccess = saunaAccess;
    }

    @Override
    public String getPlanType() {
        return "Gym membership";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double price = baseMonthlyFee;
        price += (entriesPerMonth * 4);

        if (saunaAccess) {
            price += 25;
        }

        if (autoRenew) {
            price -= 10;
        }

        return price;
    }

    @Override
    public boolean canFreeze() {
        return getMonths() >= 3;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", Entries per month: %d, Sauna: %b, Can freeze: %b",
                entriesPerMonth, saunaAccess, canFreeze());
    }
}
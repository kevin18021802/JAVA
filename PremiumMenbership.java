package club.model;

public class PremiumMembership extends Membership
        implements Freezable {

    private int frozenDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        this(name, 1);
    }

    public String type() {
        return "PREMIUM";
    }

    protected double monthlyFee() {
        return 2500;
    }

    public double totalFee() {
        double fee = super.totalFee();

        if (months >= 6)
            fee = fee - fee * 0.10;

        return fee;
    }

    public void freeze(int days) throws FreezeLimitException {
        if (frozenDays + days > MAX_FREEZE_DAYS)
            throw new FreezeLimitException(MAX_FREEZE_DAYS - frozenDays);

        frozenDays += days;
    }

    public int getFrozenDays() {
        return frozenDays;
    }
}
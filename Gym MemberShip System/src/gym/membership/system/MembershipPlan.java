package gym.membership.system;

public class MembershipPlan {
    private String planName;
    private double price;
    private int durationDays;

    public MembershipPlan(String planName, double price, int durationDays) {
        this.planName = planName;
        this.price = price;
        this.durationDays = durationDays;
    }

    public String getPlanName() { return planName; }
    public double getPrice() { return price; }
    public int getDurationDays() { return durationDays; }

    public void displayPlan() {
        System.out.println(" Plan: " + planName +
                ", Price: PHP " + price +
                ", Duration: " + durationDays + " days");
    }
}
 
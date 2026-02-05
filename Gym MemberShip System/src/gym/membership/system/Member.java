package gym.membership.system;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Member {
    private String memberId;
    private String name;
    private MembershipPlan plan;
    private boolean active;
    private int checkIns;

    private LocalDateTime dateRegistered;
    private LocalDate expiryDate;

    private static final DateTimeFormatter DISPLAY_DTF = 
            DateTimeFormatter.ofPattern("yyyy-MM-dd h:mm a");

    public Member(String memberId, String name, MembershipPlan plan) {
        this.memberId = memberId;
        this.name = name;
        this.plan = plan;
        this.active = true;
        this.checkIns = 0;

        this.dateRegistered = LocalDateTime.now();
        this.expiryDate = dateRegistered.toLocalDate().plusDays(plan.getDurationDays());
    }

    public String getMemberId() { return memberId; }

    public boolean isActive() { 
        updateStatus();
        return active; 
    }

    public void updateStatus() {
        if (LocalDate.now().isAfter(expiryDate)) {
            active = false;
        }
    }

    public void checkIn() {
        updateStatus();
        if (!active) {
            System.out.println("Membership expired on: " + expiryDate);
            System.out.println("Please renew plan.");
        } else {
            checkIns++;
            System.out.println(name + " checked in. Total check-ins: " + checkIns);
            System.out.println("");
        }
    }

    public void displayInfo() {
        updateStatus();
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Plan: " + plan.getPlanName());
        System.out.println("Price: PHP " + plan.getPrice());
        System.out.println("Registered: " + DISPLAY_DTF.format(dateRegistered));
        System.out.println("Expires: " + expiryDate);
        System.out.println("Status: " + (active ? "Active" : "Expired"));
        System.out.println("Check-ins: " + checkIns);
    }

    public String getTableRow() {
        updateStatus();
        String registeredStr = DISPLAY_DTF.format(dateRegistered);

        return String.format("%-10s %-20s %-10s %-10.2f %-20s %-12s %-10s %-5d",
                memberId,
                truncate(name, 20),
                plan.getPlanName(),
                plan.getPrice(),
                registeredStr,
                expiryDate.toString(),
                (active ? "Active" : "Expired"),
                checkIns
        );
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        return s.substring(0, max - 3) + "...";
    }
}

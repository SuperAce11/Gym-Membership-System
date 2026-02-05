package gym.membership.system;

import java.util.Scanner;

public class GymMemberShipSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // LOGIN FIRST
        Login login = new Login();
        while (!login.authenticate()) {
            System.out.println("Try again...\n");
        }

        // MEMBERSHIP PLANS
        MembershipPlan[] plans = {
                new MembershipPlan("BASIC", 1000, 30),
                new MembershipPlan("STANDARD", 1800, 60),
                new MembershipPlan("PREMIUM", 2500, 90)
        };

        Member[] members = new Member[200];
        int memberCount = 0;

        double totalProfit = 0;

        System.out.println("\n================== MEMBERSHIP PLANS ===================");
        System.out.println("|         BASIC       -     PHP 1000 - 30 days        |");
        System.out.println("|         STANDARD    -     PHP 1800 - 60 days        |");
        System.out.println("|         PREMIUM     -     PHP 2500 - 90 days        |");
        System.out.println("=======================================================\n");

        int choice = 0;

        do {
            System.out.println("\t   ===== GYM MEMBERSHIP SYSTEM =====");
            System.out.println("\t   |   [1]. Register New Member    |");
            System.out.println("\t   |   [2]. Check In Member        |");
            System.out.println("\t   |   [3]. View All Members       |");
            System.out.println("\t   |   [4]. View Gym Summary       |");
            System.out.println("\t   |   [5]. Search Member          |");
            System.out.println("\t   |   [6]. Exit                   |");
            System.out.println("\t   =================================");

            // SAFE INPUT LOOP FOR MENU
            while (true) {
                System.out.print("\nChoose an option: ");
                try {
                    choice = Integer.parseInt(sc.next());
                    if (choice >= 1 && choice <= 6) break;
                    System.out.println("Invalid range. Choose 1-6 only.");
                } catch (Exception e) {
                    System.out.println("Invalid input. Numbers only!");
                }
            }

            // OPTION 1: REGISTER MEMBER
            if (choice == 1) {
                if (memberCount >= members.length) {
                    System.out.println("Member limit reached!");
                } else {
                    int memberIdInt = 0;
                    String name = "";
                    boolean idExists;

                    // UNIQUE MEMBER ID
                    do {
                        idExists = false;
                        System.out.print("\n\t   Enter Member ID : ");
                        try {
                            memberIdInt = Integer.parseInt(sc.next());
                            if (memberIdInt <= 0) {
                                System.out.println("ID must be greater than 0!");
                                continue;
                            }

                            String tempId = String.valueOf(memberIdInt);
                            for (int i = 0; i < memberCount; i++) {
                                if (members[i].getMemberId().equals(tempId)) {
                                    System.out.println("Member ID already exists! Enter a different ID.");
                                    idExists = true;
                                    break;
                                }
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input! Numbers only.");
                            idExists = true;
                        }
                    } while (idExists);

                    String memberId = String.valueOf(memberIdInt);
                    sc.nextLine(); // flush

                    // NON-EMPTY NAME
                    while (true) {
                        System.out.print("\t   Enter Member Name: ");
                        name = sc.nextLine();
                        if (!name.trim().isEmpty()) break;
                        System.out.println("Name cannot be empty!");
                    }

                    // PLAN SELECTION A/B/C
                    System.out.println("\n================== MEMBERSHIP PLANS ===================");
                    System.out.println("|       [A] BASIC       -     PHP 1000 - 30 days      |");
                    System.out.println("|       [B] STANDARD    -     PHP 1800 - 60 days      |");
                    System.out.println("|       [C] PREMIUM     -     PHP 2500 - 90 days      |");
                    System.out.println("=======================================================\n");

                    MembershipPlan selectedPlan = null;
                    while (selectedPlan == null) {
                        System.out.print("Enter Plan (A/B/C): ");
                        String planCode = sc.next().toUpperCase();

                        switch (planCode) {
                            case "A":
                                selectedPlan = plans[0];
                                break;
                            case "B":
                                selectedPlan = plans[1];
                                break;
                            case "C":
                                selectedPlan = plans[2];
                                break;
                            default:
                                System.out.println("Invalid choice! Enter A, B or C only.");
                        }
                    }

                    members[memberCount] = new Member(memberId, name, selectedPlan);
                    memberCount++;
                    totalProfit += selectedPlan.getPrice();

                    System.out.println("\n======================================================");
                    System.out.println("            MEMBER REGISTERED SUCCESSFULLY!       ");
                    System.out.println("                Welcome to the Gym, " + name + "!     ");
                    System.out.println("------------------------------------------------------");
                    members[memberCount - 1].displayInfo();
                    System.out.println("======================================================\n");
                }
            }

            // OPTION 2: CHECK-IN
            else if (choice == 2) {
                int checkInIdInt = 0;
                while (true) {
                    System.out.print("\nEnter Member ID to check in: ");
                    try {
                        checkInIdInt = Integer.parseInt(sc.next());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Numbers only.");
                    }
                }
                String checkInId = String.valueOf(checkInIdInt);

                boolean found = false;
                for (int i = 0; i < memberCount; i++) {
                    if (members[i].getMemberId().equalsIgnoreCase(checkInId)) {
                        members[i].checkIn();
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Member not found!\n");
            }

            // OPTION 3: VIEW ALL MEMBERS
            else if (choice == 3) {
                if (memberCount == 0) {
                    System.out.println("No members registered.");
                } else {
                    System.out.println("\n=============================================== MEMBER LIST ==========================================");
                    System.out.printf("%-10s %-20s %-10s %-10s %-20s %-12s %-10s %-5s\n",
                            "ID", "Name", "Plan", "Price",
                            "Registered", "Expires", "Status", "IN");
                    System.out.println("------------------------------------------------------------------------------------------------------");
                    for (int i = 0; i < memberCount; i++) {
                        System.out.println(members[i].getTableRow());
                    }
                    System.out.println("======================================================================================================\n");
                }
            }

            // OPTION 4: GYM SUMMARY
            else if (choice == 4) {
                System.out.println("\n=======================================================");
                System.out.println("|                     GYM SUMMARY                     |");
                System.out.println("=======================================================");
                System.out.printf(" Total Members       : %d\n", memberCount);
                int active = 0;
                for (int i = 0; i < memberCount; i++) {
                    members[i].updateStatus();
                    if (members[i].isActive()) active++;
                }
                System.out.printf(" Active Members      : %d\n", active);
                System.out.printf(" Inactive Members    : %d\n", (memberCount - active));
                System.out.printf(" Total Profit        : PHP %.2f\n", totalProfit);
                System.out.println("=======================================================\n");
            }

            // OPTION 5: SEARCH MEMBER
            else if (choice == 5) {
                System.out.print("\nEnter Member ID to search: ");
                String searchId = sc.next();
                boolean found = false;
                System.out.println("\n=============================================== MEMBER SEARCH ========================================");
                System.out.printf("%-10s %-20s %-10s %-10s %-20s %-12s %-10s %-5s\n",
                        "ID", "Name", "Plan", "Price",
                        "Registered", "Expires", "Status", "IN");
                System.out.println("------------------------------------------------------------------------------------------------------");
                for (int i = 0; i < memberCount; i++) {
                    if (members[i].getMemberId().equalsIgnoreCase(searchId)) {
                        System.out.println(members[i].getTableRow());
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("No member found with ID: " + searchId);
                System.out.println("======================================================================================================\n");
            }

        } while (choice != 6);

        System.out.println("Goodbye!");
        sc.close();
    }
}

package java_practice;

import java.util.*;

public class votingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        List<String> parties = new ArrayList<>();
        parties.add("Congress");
        parties.add("BJP");
        parties.add("AAP");
        parties.add("Other");

        
        HashMap<String, Integer> voteCount = new HashMap<>();
        for (String party : parties) {
            voteCount.put(party, 0);
        }

        boolean continueVoting = true;

        while (continueVoting) {

            System.out.println("\n---- New Voter ----");

            System.out.print("Enter your name: ");
            String name = sc.next();

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 18) {
                System.out.println(name + " is not eligible to vote.");
            } else {

                System.out.print("Enter your Aadhaar number: ");
                String adhaarNumber = sc.next();

                if (!adhaarNumber.matches("\\d{12}")) {
                    System.out.println("Invalid Aadhaar number.");
                } else {

                    System.out.println(name + " is eligible to vote.");
                    System.out.println("Choose a party to vote:");

                    for (int i = 0; i < parties.size(); i++) {
                        System.out.println((i + 1) + ". " + parties.get(i));
                    }

                    int choice = sc.nextInt();

                    if (choice >= 1 && choice <= parties.size()) {
                        String selectedParty = parties.get(choice - 1);
                        voteCount.put(selectedParty, voteCount.get(selectedParty) + 1);
                        System.out.println("Vote given to " + selectedParty);
                    } else {
                        System.out.println("Invalid choice!");
                    }
                }
            }

            System.out.print("\nIs there another voter? (yes/no): ");
            String response = sc.next();

            if (!response.equalsIgnoreCase("yes")) {
                continueVoting = false;
            }
        }

        System.out.println("\n---- Final Results ----");
        for (String party : parties) {
            System.out.println(party + " : " + voteCount.get(party) + " votes");
        }

        sc.close();
    }
}
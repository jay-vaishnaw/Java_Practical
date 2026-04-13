import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

// Step 1: Create Candidate Class [cite: 15, 16]
class Candidate {
    // Step 2: Store Vote Count with private variables (Encapsulation) [cite: 17, 18, 19, 61]
    private String candidateName;
    private int voteCount;

    public Candidate(String candidateName) {
        this.candidateName = candidateName;
        this.voteCount = 0;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public int getVoteCount() {
        return voteCount;
    }

    // Step 3: Implement vote() Method to increment vote count [cite: 20, 21, 23, 24]
    public void vote() {
        voteCount++;
    }
}

// Step 7: Main Method (Testing) [cite: 35, 36]
public class VotingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Step 4: Prevent Duplicate Voting by maintaining a collection for voter IDs [cite: 26, 27]
        HashSet<String> votedIds = new HashSet<>();
        
        // Collection to hold the candidates [cite: 62]
        ArrayList<Candidate> candidates = new ArrayList<>();

        // Adding candidates to the system [cite: 40, 50, 51]
        candidates.add(new Candidate("Alice"));
        candidates.add(new Candidate("Bob"));

        System.out.println("Welcome to Online Voting System"); // [cite: 45]

        while (true) {
            System.out.println("\n1. Vote"); // [cite: 46]
            System.out.println("2. View Results"); // [cite: 47]
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            // Input validation could be expanded here [cite: 34]
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Enter Voter ID: "); // [cite: 48, 53]
                String voterId = scanner.next();

                // Check if the voter ID already exists [cite: 28]
                if (votedIds.contains(voterId)) {
                    System.out.println("You have already voted"); // [cite: 29, 54]
                } else {
                    System.out.println("Choose Candidate:"); // [cite: 49]
                    for (int i = 0; i < candidates.size(); i++) {
                        System.out.println((i + 1) + ". " + candidates.get(i).getCandidateName()); // [cite: 50, 51]
                    }
                    
                    int candChoice = scanner.nextInt();
                    
                    // Allow voting and store the voter ID if valid [cite: 30]
                    if (candChoice > 0 && candChoice <= candidates.size()) {
                        candidates.get(candChoice - 1).vote();
                        votedIds.add(voterId);
                        System.out.println("Vote Cast Successfully"); // [cite: 52]
                    } else {
                        System.out.println("Invalid candidate choice. Please try again.");
                    }
                }
            } else if (choice == 2) {
                // Step 5: Display Results [cite: 31, 55]
                System.out.println("\nFinal Results");
                int maxVotes = -1;
                String winner = "";
                boolean tie = false;

                // Display total votes received by each candidate [cite: 32]
                for (Candidate c : candidates) {
                    System.out.println(c.getCandidateName() + ": " + c.getVoteCount() + " votes"); // [cite: 56, 57]
                    
                    // Determine the winner based on the highest number of votes [cite: 32]
                    if (c.getVoteCount() > maxVotes) {
                        maxVotes = c.getVoteCount();
                        winner = c.getCandidateName();
                        tie = false;
                    } else if (c.getVoteCount() == maxVotes && maxVotes > 0) {
                        winner += " and " + c.getCandidateName();
                        tie = true;
                    }
                }

                if (maxVotes == 0) {
                    System.out.println("Winner: No votes cast yet.");
                } else if (tie) {
                    System.out.println("Winner: It's a tie between " + winner);
                } else {
                    System.out.println("Winner: " + winner); // [cite: 58]
                }
            } else if (choice == 3) {
                System.out.println("Exiting the voting system. Goodbye!");
                break;
            } else {
                System.out.println("Invalid input. Please choose a valid option.");
            }
        }
        
        scanner.close();
    }
}
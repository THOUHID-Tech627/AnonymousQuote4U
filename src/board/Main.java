package board;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
        Board board = new Board();
        Scanner scanner = new Scanner(System.in);
        ScheduledExecutorService revealTimer =
                Executors.newSingleThreadScheduledExecutor();

        revealTimer.scheduleAtFixedRate(() -> {

            List<Comment> comments = board.getAllComments();

            if (comments.isEmpty()) {
                return;
            }

            int randomIndex = ThreadLocalRandom.current()
                    .nextInt(comments.size());

            Comment randomComment = comments.get(randomIndex);

            System.out.println();
            System.out.println("==================================");
            System.out.println("       🔔 RANDOM COMMENT");
            System.out.println("==================================");
            System.out.println(randomComment);
            System.out.println("==================================");

        }, 30, 30, TimeUnit.SECONDS);
        
        
        
        
        
        
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("                           === Anonymous Quote for U ===");
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        
        System.out.println("                             [[[INSTRUCTIONS:]]]");
        System.out.println();
        System.out.println();
        System.out.println("       1. Jekono student-er name select koro.");
        System.out.println("          2. funny type or confession type kichu lek oi student ar jonno.");
        System.out.println("             3. kew janbe nah keh lekse but ami janteh pari hehe😒.");
        System.out.println("                4. Search your name later to see comments for you.");
        System.out.println("                   5. Plzz mama, karo name ulta palta kichu lekis na. 🫡🫡");
        System.out.println();

        boolean running = true;

        while (running) {
        	
            System.out.println();
            System.out.println();
            System.out.println();
            System.out.println("           [ EKTAH OPTION SELECT KOROOO ]");
            System.out.println();
            System.out.println();
            System.out.println("         1. Write a comment");
            System.out.println();
           
            System.out.println("         2. Search your name");
            System.out.println();
            System.out.println("         3. Show student list");
            System.out.println();
            
            System.out.println("         0. BYE BYE jairam gi!!!!");
            System.out.println();
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    submitComment(board, scanner);
                    break;
                case "2":
                    searchComments(board, scanner);
                    break;
                case "3":
                    showStudents(board);
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Please choose 1, 2, 3, or 0.");
            }

            System.out.println();
        }
        

        revealTimer.shutdownNow();
        

        scanner.close();
    }

    private static void submitComment(Board board, Scanner scanner) {
        showStudents(board);
        System.out.println();
        System.out.print("hmm hmm karee Roast korben apni? ");
        System.out.println();
        String studentName = scanner.nextLine().trim();

        while (!board.containsStudent(studentName)) {
        	System.out.println();
            System.out.println("Aree name input kor!");
            System.out.println();
            System.out.println();
            System.out.println("1. Try entering the name again");
            System.out.println("2. Add this name to the student list");
            System.out.println("0. Cancel");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter the name again: ");
                studentName = scanner.nextLine().trim();
            } else if (choice.equals("2")) {
                try {
                    board.addStudent(new Student(studentName));
                    System.out.println("Name added to the student list.");
                } catch (IllegalArgumentException error) {
                    System.out.println(error.getMessage());
                    return;
                }
            } else {
                return;
            }
        }

        System.out.print("tar name a kii lekba leko:  ");
        String text = scanner.nextLine();

        try {
            Comment comment = board.addComment(studentName, text);
            System.out.println("Comment added.");
            System.out.println("Anonymous ID: " + comment.getAnonymousId());
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        }
    }

    private static void searchComments(Board board, Scanner scanner) {
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        List<Comment> comments = board.getCommentsFor(name);

        if (comments.isEmpty()) {
            System.out.println(
                    "Congratulation Apnar name a kew kichu leke nai, Roast hote giye beche giyesen");
        } else {
            for (Comment comment : comments) {
                System.out.println(comment);
            }
        }
    }

    private static void showStudents(Board board) {
        System.out.println("Students:");

        for (Student student : board.getStudents()) {
            System.out.println("- " + student.getName());
        }
    }
}
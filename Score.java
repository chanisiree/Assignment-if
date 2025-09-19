import java.util.Scanner;

public class Score {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        
        System.out.print("Enter score (0-100): ");
        int score = input.nextInt();
         
        char grade;
        if (score >= 80 && score <= 100) {
            grade = 'A';
        } else if (score >= 70 && score <= 79) {
            grade = 'B';
        } else if (score >= 60 && score <= 69) {
            grade = 'C';
        } else if (score >= 50 && score <= 59) {
            grade = 'D';
        } else {
            grade = 'E';
        }

        
        System.out.println("\n--- Result ---");
        System.out.println("Name :  " + name);
        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
    }
}

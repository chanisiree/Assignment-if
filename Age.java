import java.util.Scanner;

public class Age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter your age : ");
        int age = sc.nextInt();

        if (age > 10) {
            System.out.println("Take 2 teaspoons");
        } else if (age >= 3 && age <= 10) {
            System.out.println("Take 1 teaspoons");
        } else if (age >= 1 && age < 3) {
            System.out.println("Take 1/2 teaspoons");
        } else {
            System.out.println("Do not take medicine");
        }

        sc.close();
    }
}


import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter temperature in Celsius: ");
        double temperature = sc.nextDouble();

     
        System.out.printf("Temperature: %.1f°C\n", temperature);

       
        if (temperature < 20) {
            System.out.println("Status: Cold");
        } else if (temperature <= 35) {
            System.out.println("Status: Normal");
        } else {
            System.out.println("Status: Hot");
        }

        sc.close();
    }
}

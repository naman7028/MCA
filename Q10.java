import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        String result = (n % 3 == 0 && n % 5 == 0) ? "Divisible by 3 and 5" : "Not divisible by both";
        System.out.println(result);
    }
}

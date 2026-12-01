import java.util.Scanner;

class Product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int number = sc.nextInt();
        int product = 1;

        while (number != 0) {
            int rem = number % 10;      // take the last digit
            product = product * rem;    // multiply it in
            number = number / 10;       // remove the last digit
        }

        System.out.println("product = " + product);   // moved outside the loop
    }
}
import java.util.Scanner;

class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        int i = 2;
        boolean isPrime = true;

        if (n <= 1) {
            isPrime = false;
        } else {
            do {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
                i++;
            } while (i <= n / 2);
        }

        if (isPrime)
            System.out.println(n + " is a Prime Number.");
        else
            System.out.println(n + " is NOT a Prime Number.");

        sc.close();
    }
}

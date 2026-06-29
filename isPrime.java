import java.util.Scanner;

 class PrimeNumbersRecursive {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the upper limit to find prime numbers: ");
        int max = scanner.nextInt();

        System.out.println("Prime numbers between 1 and " + max + ":");
        printPrimes(2, max);
        scanner.close();
    }

    
    public static void printPrimes(int current, int max) {
        if (current > max) {
            return; 
        }
        if (isPrime(current, 2)) {
            System.out.print(current + " ");
        }
        printPrimes(current + 1, max);
    }

   
    public static boolean isPrime(int n, int d) {
        if (n < 2) return false;
        if (d * d > n) return true;
        if (n % d == 0) return false;
        return isPrime(n, d + 1);
    }
}


































































// import java.io.BufferedReader;
// import java.io.InputStreamReader;
// import java.io.IOException;

// class PrimeCheck {
//     public static void main(String[] args) throws IOException {
//         InputStreamReader isr = new InputStreamReader(System.in);
//         BufferedReader br = new BufferedReader(isr);

//         System.out.println("Enter a Number:");
//         int num = Integer.parseInt(br.readLine());

//         if (isPrime(num)) {
//             System.out.println(num + " is a prime number.");
//         } else {
//             System.out.println(num + " is not a prime number.");
//         }
//     }

//     public static boolean isPrime(int n) {
//         if (n <= 1) return false; // 0 and 1 are not prime
//         if (n <= 3) return true;  // 2 and 3 are prime numbers

//         if (n % 2 == 0 || n % 3 == 0) return false;

//         // Check for factors up to sqrt(n)
//         for (int i = 5; i * i <= n; i += 6) {
//             if (n % i == 0 || n % (i + 2) == 0)
//                 return false;
//         }
//         return true;
//     }
// }

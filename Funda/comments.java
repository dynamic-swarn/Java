// class Test{

// 	//This is a single line comment

// }
// class Test1{
// 	/* This is a multiple
// 	  line comment*/
// }
// class Test2{
// 	/**Documentation comment*/
// }


import java.util.Scanner;
class PrimeNum{
	public static void main(String args[]){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the upper limit to find prime numbers:");
		System.out.println("ddhihed");
		System.out.println("hii");
		System.out.println("Iam in LIT;");
		int max = sc.nextInt();
		System.out.println("Prime numbers between 1 and " + max + ":");
		printPrimes(2, max);
		sc.close();
		PrimeNumbersRecursive.printPrimes(2, max);	
		
	}
}
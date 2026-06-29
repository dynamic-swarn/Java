class PrimeCheck
{
	public static void main(String[] args)
	{
		java.util.Scanner sc = new java.util.Scanner(System.in);  
		System.out.print("Enter a number: ");
		int num = sc.nextInt();
		sc.close();

		int factor = 0;

		for (int i = 1; i <= num; i++) 
		{
			if (num % i == 0) 
				factor++;
		}

		if (factor == 2) {
			System.out.println("prime number");
		} else {
			System.out.println("not prime");
		}
	}
}

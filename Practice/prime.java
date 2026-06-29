class PrimeCheck

{	
	static int factor = 0;
	static int i;
	static int num1;
	void PrimeCheck()
	{	
		
		for (i=1;i<=num1 ;i++ ) 
		{
			if (num1 % i == 0) 
				factor++;
		}
		if (factor == 2) {
			System.out.println("prime number");
		}
		else
		{
			System.out.println("not prime");
		}
	}
	public static void main (String[] x)
	{
		num1 = Integer.parseInt(x[0]);
		PrimeCheck obj = new PrimeCheck();
		obj.PrimeCheck();
	}
}
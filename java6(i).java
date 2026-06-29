class Test
{
	public static void main(String[] args) throws java.io.IOException
	{
		java.io.BufferedReader obj = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
		System.out.println("Enter First Number :");
		int a = Integer.parseInt(obj.readLine());
		System.out.println("Enter Second Number :");
		int b = Integer.parseInt(obj.readLine());

		System.out.println("Before swapping num1 = "+a+"and num2="+b);
		int c = a;
			a=b;
			b=c;
			System.out.println("After swapping num1="+a+"and num2= "+b);
	}

}
class Test
{
	public static void main(String[] args) throws java.io.IOException
	{
		java.io.BufferedReader obj = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
		System.out.println("Enter First Number :");
		int num1 = Integer.parseInt(obj.readLine());
		System.out.println("Enter Second Number :");
		int num2 = Integer.parseInt(obj.readLine());
		System.out.println("Before swapping num1 = "+num1+"and num2="+num2);

			num1 = num1+num2;
			num2 = num1-num2;
			num1 = num1-num2;
			System.out.println("After swapping num1="+num1+"and num2= "+num2);
	}

}
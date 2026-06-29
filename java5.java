class Test
{
	public static void main(String[] args) throws java.io.IOException
	{
		java.io.BufferedReader obj = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
		System.out.println("Enter First Number :");
		int a = Integer.parseInt(obj.readLine());

		System.out.println("Enter Second Number :");
		int b = Integer.parseInt(obj.readLine());
		
		System.out.println("Add is :"+(a+b));
		System.out.println("Sub is :"+(a-b));
		System.out.println("Mult is :"+(a*b));
		System.out.println("Div is :"+(a/b));
		System.out.println("Mod is :"+(a%b));
	}
}
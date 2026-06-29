class Test{

	public static void main(String[] args) throws java.io.IOException
	{
		
java.io.BufferedReader obj = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
		System.out.println("Enter Number :");
		int num = Integer.parseInt(obj.readLine());
		
		if(num>=0){
			System.out.println("Number is positive");
		}else{
			System.out.println("Number is negative");
		}
	}
}
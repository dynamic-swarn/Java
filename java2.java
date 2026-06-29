class Arith{
	public static void main(String[] args) {
		java.util.Scanner obj = new java.util.Scanner(System.in);
		System.out.println("Enter value of 1st num :");
		int a = obj.nextInt();
		System.out.println("Enter value of 2nd num :");
		int b = obj.nextInt();
		
		System.out.println("Add is :"+(a+b));
		System.out.println("Sub is :"+(a-b));
		System.out.println("Mult is :"+(a*b));
		System.out.println("Div is :"+(a/b));
		System.out.println("Mod is :"+(a%b));
	}
}

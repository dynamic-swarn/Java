class Test {
	public static void main(String[] args) {
		java.util.Scanner sc = new java.util.Scanner(System.in);
		System.out.println("Enter first num :");
		int a = sc.nextInt();
		System.out.println("Enter sec. num :");
		int b = sc.nextInt();
		System.out.println("Enter third num :");
		int c = sc.nextInt();

		if(a>b & a>c){
			System.out.println("1st num is graeter");
		}else if(b>a & b>c){
			System.out.println("2nd num is greater");
		}else{
			System.out.println("3rd num is greater");
		}
	}
}
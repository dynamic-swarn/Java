class Test {
	public static void main(String[] args) {
		short num1 = Short.parseShort(args[0]);
		short num2 = Short.parseShort(args[1]);
		if(num1 % 2 == 0){
			System.out.println(num1 + " is even");
		}else{
			System.out.println(num1 + " is odd");
		}
		if(num2 % 2 == 0){
			System.out.println(num2 + " is even");
		}else{
			System.out.println(num2 + " is odd");
		}
	}
}
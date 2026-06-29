class Test{
	public static void main(String[] args) {
		int i = 10;

		System.out.println(i);
		Integer j = new Integer(i); //boxing (or) wrapping

		System.out.println(j);
		int k = Integer.valuOf(j); //unboxing (or) unwrapping
	
		System.out.println(k);
		Integer m = k; //auto-boxing (or) auto-wrapping
		System.out.println(m);

		int n = m; //auto-unboxing (or) auto-unwrapping
		System.out.println(n);
	}
}
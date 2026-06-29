class Test{
	static int a = 10;
	int b = 20;
	public static void main(String[] args) {
		/* directly*/
		System.out.println(a);
		// System.out.println(b); error

		/*by class name */
		System.out.println(Test.a);
		//System.out.println(Test.b); error

		/*by object name*/
		Test t = new Test();
		System.out.println(t.a);
		System.out.println(t.b);

	}
}
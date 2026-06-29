class Test{
	static int a = 10;
	int b = 20;
}
class Absent{
	public static void main(String[] args) {
		// System.out.println(a); error
		System.out.println(Test.a);
		Test t = new Test();
		System.out.println(t.a);
		System.out.println(t.b);
	}
}
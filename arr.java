class Student{
	public int sRoll;
	public String sName;

	Student(int sRoll,String sName){
		this.sRoll = sRoll;
		this.sName = sName;
	}
}
class Test{
	public static void main(String[] args) {
		Student[] arr;//declaration
		arr = new Student[5];
		arr[0] = new Student(1,"Dibya");
		arr[1] = new Student(2,"Satya");
		arr[2] = new Student(3,"Tanu");
		arr[3] = new Student(4,"Sai");
		arr[4] = new Student(5,"Chandra");

		System.out.println("Student array elements are:");
		System.out.println("------------------------------");
		for (int i=0;i<arr.length;i++ ) {
			System.out.println("Elements at "+i+":{"+arr[i].sRoll+","+arr[i].sName+"}");
		}
	}
}
import java.io.BufferedReader;

class Student{
	public static void main(String[] args) throws java.io.IOException
	{
		java.io.InputStreamReader isr = new java.io.InputStreamReader(System.in);
		BufferedReader br = new java.io.BufferedReader(isr);
		System.out.println("Enter Your Name:");
		String name = br.readLine();

		System.out.println("Enter Roll Number:");
		int roll = Integer.parseInt(br.readLine());

		System.out.println("Enter your Age:");
		int age = Integer.parseInt(br.readLine());

		System.out.println("Enter your Course:");
		String course = br.readLine();

		System.out.println("Enter Your Mark:");
		double mark = Double.parseDouble(br.readLine());

		System.out.println("Name is:"+name);
		System.out.println("Roll Number is:"+roll);
		System.out.println("Course is:"+course);
		System.out.println("Mark is:"+mark);

	}
}

// class Palindrome{
// 	public static void main(String[] args) {
// 		 if (n < 0){}
//         int original = n;
//         int rev = 0;
//         while (n != 0) {
//             rev = rev * 10 + n % 10;
//             n /= 10;
//         }
//         return original == rev;
//     }
// 	}
// }
import java.util.Scanner;
class Name{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

			System.out.println("Enter your Fathers Name:");
			String father = sc.nextLine();

			System.out.println("Enter your Mothers Name:");
			String mother = sc.nextLine();

			String chName = father.substring(0,3)+mother.substring(mother.length()-3);

			chName = chName.substring(0,1).toUpperCase()+chName.substring(1).toLowerCase();

			  System.out.println("\nSuggested child name: " + chName);

			  sc.close();

	}

}
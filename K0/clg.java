public class clg {
 String batch = "2024-27";
}
class ITM extends clg {
    String branch = "ITM";
    int semester = 2;
}

class BCA {
}

class CS {
}

class Student extends ITM {
    int id = 0;
    String name = "Swarna";
    int roll=79;
    int age =19;
    String bloodGroup = "AB+ve";
    String address = "123 Main Street";
    public static void main(String[] args) {
        Student std1 = new Student();
        System.out.println(std1.name);
        System.out.println(std1.roll);
        System.out.println(std1.id);
        System.out.println(std1.age);
        System.out.println(std1.bloodGroup);
        System.out.println(std1.address);
        
    }
}
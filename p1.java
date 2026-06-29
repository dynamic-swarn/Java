class Customer {
    String cName;
    long cNo;
    double balance;

    void cDetails() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter Customer Name:");
        String cName = sc.nextLine();
        System.out.println("Enter Customer A/C number :");
        long cNo = sc.nextLong();
        System.out.println("Enter Customer Balance :");
        double balance = sc.nextDouble();

        System.out.println("Customer Name :" + cName);
        System.out.println("Customer A/C number :" + cNo);
        System.out.println("Customer Balance :" + balance);
    }
}

class Deposite {
    void depositeAmount() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter Amount to Deposite:");
        long cDepo = sc.nextLong();
        System.out.println("Customer deposite balance :" + cDepo);
    }

}

class Withdraw {
    void withdrawAmount() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter Amount to Deposite:");
        long cWith = sc.nextLong();
        System.out.println("Customer deposite balance :" + cWith);
    }
}

class MyAccount {
    public static void main(String[] args) {
        Customer c = new Customer();
        c.cDetails();

        Deposite d = new Deposite();
        d.depositeAmount();

        Withdraw w = new Withdraw();
        w.withdrawAmount();
    }
}
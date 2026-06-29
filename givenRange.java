class Test {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter 1st a number");
        int num1 = sc.nextInt();

        System.out.println("Enter the last num");
        int num2 = sc.nextInt();

        System.out.println("Odd numbers between "+num1+" and "+num2 +" are ");
        for(int i=num1;i<=num2;i++){
            if(i % 2 != 0){
                System.out.println(i);
            }
        }
       
    }
}

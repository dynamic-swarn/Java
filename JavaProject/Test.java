class College {
    int fine = 10;
}
class HR extends College{
    int price_consesion = 500;
}
class Student extends HR{
    public static void main(String[] args) {
        System.out.println("I am inside the Test class.");
        int myFine = 4000;
        HR pratapSir = new HR();

        //print the ammout if i give direct fine. 
        System.out.println("Fine without consession :"+myFine);
        //print the after consulting HR.
        System.out.println(pratapSir.price_consesion);
        myFine = myFine-pratapSir.price_consesion;
        System.out.println("Fine after consulting HR :"+myFine);
        //print the price amount after HR consulting
        int percentageRelax = (myFine/100)*pratapSir.fine;

        System.out.println(myFine-percentageRelax);
    }
}


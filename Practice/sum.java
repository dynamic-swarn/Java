// class Test {
//     public static void main(String[] args) {
//         int n = 123, sum = 0;
//         while (n > 0) {
//             int digit = n % 10;   
//             sum += digit;         
//             n = n / 10;           
//         }
//         System.out.println(sum);
//     }
// }

class Test {
    public static void main(String[] args) {
        int sumEven = 0; 
         int sumOdd = 0;
        int num = 1234563;

        while (num != 0) {
            int rem = num % 10;
            if (rem % 2 == 0) {
                sumEven += rem;  
            }else if(rem % 2 == 1){
                sumOdd+=rem;
            }
            num = num / 10;  
        }
        System.out.println(sumEven);
        System.out.println(sumOdd);
    }
}


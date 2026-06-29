import java.util.Vector;
class Test 
{
    public static void main(String[] args) 
   {
        Vector<Integer> v= new Vector<>();

        v.add(10);
        v.add(20);
        v.add(30);
        System.out.println(v); // [10, 20, 30]
        v.remove(1);           // remove element at index 1
        System.out.println(v); // [10, 30]
    }
}
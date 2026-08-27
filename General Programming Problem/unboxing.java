public class unboxing {
    public int add(int a, int b)
    {
        return a+b;
    }
    public static void main(String[] args) {
        unboxing example= new unboxing();
        Integer a=5;
        Integer b=7;
        Integer resutl= example.add(a, b);
        System.out.println(resutl);
        /*reference to primitive type*/
    }
}

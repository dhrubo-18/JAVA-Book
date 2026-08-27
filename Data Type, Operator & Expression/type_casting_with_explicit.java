public class type_casting_with_explicit {
    public static void main(String[] args) {
        double aDouble= 97.04;
        long aLong= (long)aDouble;
        int anInt= (int) aLong;

        System.out.println("Double value: "+ aDouble);
        System.out.println("Long value: "+ aLong);
        System.out.println("Int value: "+ anInt);
    }
}

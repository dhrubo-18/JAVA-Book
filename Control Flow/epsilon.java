public class epsilon {
    public static void main(String[] args) {
        double a= 0.3;
        double b= 0.1+0.1+0.1;

        double epsilon= 0.0000000000001;

        if(Math.abs(a-b) < epsilon)
            System.out.println("Both are equal");
        else
            System.out.println("They are not equal");
    }
}

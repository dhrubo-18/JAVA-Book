public class HarmonicSum {
    public static void main(String[] args) {
        int n=5000;
        double count=1.0;

        for(int i=2;i<=n;i++)
        {
            count= count + (1.0/i);
        }
        System.out.println("Sum = "+count);
    }
}

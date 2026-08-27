public class TenPerLine {
    public static void main(String[] args) {
        int start= 0;
        int end= 500;

        int per_line=10;
        int counter=start;
        while(counter<=end)
        {
            System.out.print(counter + " ");
            if((counter+1)% per_line==0)
            {
                System.out.println();
            }
            counter++;
        }
    }
}

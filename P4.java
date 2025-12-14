public class P4 {
    public static void main(String[] args) {
        long a=0;
        long b=1;
        int k=2;
        long c=0;
        while(k<=50){
            c=a+b;
            a=b;
            b=c;
            k++;
            System.out.println(c);
        }
    }
}

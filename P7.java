import java.util.Scanner;

public class P7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int c=0;
        for(int x=1;x<=100;x++){
            int s=0;
            int n=input.nextInt();
            int m=n;
            while(n>0){
                s=s*10+n%10;
                n=n/10;
            }
            if(m==s)
                c++;
        }
        System.out.print(c);
}
}

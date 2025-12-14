public class P8 {
    public static void main(String[] args) {
        int r=0;
        for(int x=1;x<=7;x++){
            for(int y=1;y<=7;y++){
                r=x*y;
                int s=0;
                int p=1;
                while(r>0) {
                    s = s + p * (r % 8);
                    r = r / 8;
                    p = p * 10;
                }
                System.out.println(s);
            }
        }
    }
}

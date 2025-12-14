public class P2 {
    public static void main(String[] args) {
        int s=0;
        for (int x = 1; x <= 100; x++)
        {
            if (x % 2 == 0)
                s=s+x;
        }
        System.out.print(s);
    }
}

public class LCM {
    public static void main(String[] args) {
        int a = 12, b = 18, x = a, y = b;
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        int lcm = (x * y) / a;
        System.out.println(lcm);
    }
}
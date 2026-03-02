public class GCD{
    public static void main(String[] args){
        int a=36;
        int b=60;
        while(b!=0){
            int r=a%b;
            a=b;
            b=r;
        }
        System.out.println(a);
    }
}
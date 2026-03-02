public class Boolean{
    public static void main(String[] args) {
        int n=15;
        String res="";
        int i=0;
        while(i<=n+2)
        {
            int rem=n%2;
            res=rem+res;
            n=n/2;
            i++;
        }
        System.out.println(res);
}
}
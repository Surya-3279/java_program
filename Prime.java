public class Prime{
    public static void main(String[] args) {
    int n=3;
    boolean isPrime=true;
    if(n<=1)
    isPrime=false;
    for(int i=2;i<=n/2;i++)
        {
            if(n%i==0)
            {
            isPrime=false;
            break;
            }
        }
        if(isPrime)
        System.out.println("It is prime");
        else
        System.out.println("It is not a prime");
}
}
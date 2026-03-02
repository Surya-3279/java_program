public class Fibonacci{
    static int fib(int a)
   {
    if(a==0||a==1){
        return 1;
    }
    return fib(a-2)+fib(a-1);
   }
public static void main(String[] args) {
    int n=7;
    int fibb=fib(n);
    System.err.println(fibb);
}
    }
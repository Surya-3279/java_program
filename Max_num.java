class Max_num{
    static int max_min(int x)
    {
        int max=0;
        int min=9;
        while(x>0){
            int d=x%10;
            if(d>max)
            max=max+d;
            x=x/10;
        }
        System.err.println("Maximum number:"+max);
    }
    public static void main(String[] args) {
        int n=89654;
        int rev=max_min(n);
        System.err.println(rev);
    }
}
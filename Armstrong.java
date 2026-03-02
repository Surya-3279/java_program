public class Armstrong{
    public static void main(String[] args) {
    int num=153;
    int sum=0;
    int temp;
    int digit;
    temp=num;
    while(temp>0)
    {
        digit=temp%10;
        sum=sum+digit*digit*digit;
        temp=temp/10;
    }
    if(num==sum)
    System.out.println("it is a armstrong number");
    else
    System.out.println("it is not a armstrong number");
}
}

public class Perfect{
    public static void main(String[] args){
        int num=28;
        int val=0;
        for(int i=1;i<num;i++){
            if(num%i==0){
                val=val+i;
            }
        }
        if(num==val)
            System.out.println("perfect number");
        else
            System.out.println("not perfect number");
    }
}
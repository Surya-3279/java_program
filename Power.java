public class Power{
    public static void main(String[] args){
        int t=2;
        int[][] input ={{0,2,10},{5,3,5}};
        for(int i=0;i<t;i++){
            int a=input[i][0];
            int b=input[i][1];
            int n=input[i][2];
            int sum=a;
            for(int j=0;j<n;j++){
                sum=sum+(1<<j)*b;
                System.out.print(sum + " ");
            }System.out.println();
    }
        }
}
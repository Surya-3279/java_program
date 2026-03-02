public class Anagram{
public static void main(String[] args){
    String one="listen";
    String two="silent";
    int count=0;
    for(int i=0;i<one.length();i++){
        for(int j=0;j<two.length();j++){
            if(one.charAt(i)==two.charAt(j)){
                count++;
                break;
            }
        }
    }
    if(count==one.length())
        System.out.println("Anagram");
        else
        System.out.println("Not Anagram");
}
}
import java.util.Scanner;
public class findfreq{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string: ");
        String input=sc.nextLine();
        System.out.println("enter substring: ");
        String sub=sc.nextLine();
        findfreq o=new findfreq();
        o.findfreq(input, sub);
    }
    void findfreq(String input, String sub){
        int m=input.length();
        int n=sub.length();
        int[] lps=new int[n];
        int j=0;
        int i=0;
        computelps(sub, n, lps);
        while(i<m){
            if(sub.charAt(j)==input.charAt(i)){
                i++;
                j++;
            }
            if(j==n){
                System.out.println("found at "+(i-j));
                j=lps[j-1];
            }
            else if(i<m && sub.charAt(j)!=input.charAt(i)){
                if(j!=0){
                    j=lps[j-1];
                }
                else{
                    i++;
                }
            }
        }
    }
    void computelps(String sub, int n, int[] lps){
        int len=0;
        int i=1;
        lps[0]=0;
        while(i<len){
            if(sub.charAt(i)==sub.charAt(len)){
                len++;
                lps[i]=len;
                i++;
            }
            else{
                if(len!=0){
                    lps[i]=len;
                }
                else{
                    i++;
                }
            }
        }
    }
}
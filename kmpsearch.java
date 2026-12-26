import java.util.Scanner;
public class kmpsearch{
    void kmp(String pat, String txt){
        int M=pat.length();
        int N=txt.length();
        int[] lps=new int[M];
        int j=0;
        computelpsarray(pat, M, lps);
        int i=0;
        while(i<N){
            if(pat.charAt(j)==txt.charAt(i)){
                i++;
                j++;
            }
            if(j==M){
                System.out.println("found at "+(i-j));
                j=lps[j-1];
            }
            else if(i<N && pat.charAt(j)==txt.charAt(i)){
                if(j!=0){
                    j=lps[i-1];
                }
                else{
                    i++;
                }
            }
        }
    }
    void computelpsarray(String pat, int M, int[] lps){
        int len=0;
        int i=1;
        lps[0]=0;
        while(i<len){
            if(pat.charAt(i)==pat.charAt(len)){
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
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a string: ");
        String input=sc.nextLine();
        System.out.println("enter a substring to check the index: ");
        String sub=sc.nextLine();
        kmpsearch o=new kmpsearch();
        o.kmp(sub, input);
    }
}
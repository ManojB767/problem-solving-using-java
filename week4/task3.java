import java.util.*;
public class Solution {
    public static  void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int []a = new int[3];
        int []b = new int [3];
        int []result = new int[2];
        for ( int i=0; i < 3;i++){
            a[i]= sc.nextInt();
        }
        for ( int i=0; i < 3;i++){
            b[i]= sc.nextInt();
        }
        int scoreA=0;
        int scoreB=0;

        for( int i=0;i<3;i++){
            if(a[i]>b[i]&&a[i]!=b[i]){
                scoreA++;
            }
            if(b[i]>a[i]){
                scoreB++;
            }}
            result[0]=scoreA;
            result[1]=scoreB;
            
        System.out.print(result[0]+" ");
           System.out.println(result[1]);
        }
}
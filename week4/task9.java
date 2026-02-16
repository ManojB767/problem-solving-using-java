class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m= mat.length;
        int n=mat[0].length;
        int [][] result= new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                int tempImax=0;
                int tempImin=0;
                int tempJmax=0;
                int tempJmin=0;
                int counter=0;
                if(i>=k){
                    tempImin=i-k;
                }else{
                tempImin =0;
                }
                if(i+k>=m){
                    tempImax=m-1;
                }else{
                    tempImax=i+k;
                }
                if(j>=k){
                    tempJmin =j-k;
                   
                }else{
                     tempJmin =0;
                    
                }
                if(j+k>=n){
                    tempJmax=n-1;
                }else{
                    tempJmax=j+k;
                }
                for(int a=tempImin;a<=tempImax;a++){
                    for(int b=tempJmin;b<=tempJmax;b++){
                        counter += mat[a][b];
                    }
                }
                result[i][j]=counter;
                
            }
        }
        
    return result;
    }
}
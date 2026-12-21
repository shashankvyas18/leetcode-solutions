// Last updated: 21/12/2026, 14:11:37
class Solution {
    public void merge(int[] n1, int m, int[] n2, int n) {
        
        if(m==0) {System.arraycopy(n2,0,n1,0,n);  return;}
        
        int cnt = 0;
        for(int i=0;i<n;i++){ //2
            for(int j=m-1;j>=cnt;j--){// 7 4 3 2 1   j=2
                n1[j+1]=n2[i];
              if(n1[j]>n2[i]){ //7>2   //3>2 //7>4
                 n1[j+1]=n1[j]; // 1 2 3 4 7
                 n1[j]=n2[i];
              }
              else{   //n1[j]<=n2[i] //3<4
                  cnt=j+1;
              }
            }
            m++;
        }
        
    }
}
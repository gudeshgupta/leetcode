class Solution {
    public int countValidStrings(int n, int k) {
       long total=1;
       long mod=1000000007;
       for(int i=0;i<k;i++){
        total=(total*26)%mod;
       }
       for(int i=0;i<n-k;i++){
        total=(total*25)%mod;
       }
       return (int)total;
    }
}
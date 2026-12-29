class Solution {
    public int countTriplets(int[] arr) {
        int n=arr.length;
        int prefix[]=new int[n+1];
        for(int i=0;i<n;i++){
            prefix[i+1]=arr[i] ^ prefix[i];
        }
        int ctn=0;
        for(int i=0;i<n;i++){
            for(int k=i+1;k<n;k++){
                if(prefix[i] == prefix[k+1]) ctn+= k - i;
            }
        }
        return ctn;
    }
}
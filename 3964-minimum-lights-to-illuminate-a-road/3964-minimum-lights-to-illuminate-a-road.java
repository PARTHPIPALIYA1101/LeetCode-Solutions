class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int li[]=new int[n+1];

        for(int i=0;i<n;i++){
            int ll=lights[i];
            if(ll > 0){
                int l=Math.max(0,i-ll);
                int r=Math.min(n-1,i+ll);
                li[l]++;
                li[r+1]--;
            }
        }
        boolean lighted[] = new boolean[n];
        int curr=0;
        for(int i=0;i<n;i++){
            curr+=li[i];
            lighted[i]=curr > 0;
        }
        int ans=0;
        int i=0;
        while(i < n){
            if(lighted[i]==true){
                i++;
                continue;
            }
            ans++;
            int cpos=i+2;
            i++;
            while(i<n && (i<=cpos || lighted[i])) i++;
        }
        return ans;
    }
}
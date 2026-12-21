class Solution {
    public int minFlips(int a, int b, int c) {
        int ctn=0;
        while(a > 0 || b > 0 || c > 0){
            int ba=a&1;
            int bb=b&1;
            int bc=c&1;
            if(bc == 0) ctn+=ba+bb;
            else{
                if(ba==0 && bb==0) ctn+=1;
            }
            a>>=1;
            b>>=1;
            c>>=1;
        }
        return ctn;
    }
}
class Solution {
    public int integerBreak(int n) {
        if(n == 2) return 1;
        if(n == 3) return 2;
        int three=n/3;
        int re=n%3;
        if(re == 1){
            three-=1;
            re=4;
        }else if(re == 0){
            re=1;
        }
        return (int)(Math.pow(3,three) * re);
    }
}
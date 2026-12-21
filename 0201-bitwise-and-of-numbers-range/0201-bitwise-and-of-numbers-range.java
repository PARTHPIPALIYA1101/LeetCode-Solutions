class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int ctn=0;
        while(left != right){
            left >>=1;
            right >>=1;
            ctn++;
        }
        return left << ctn;
    }
}
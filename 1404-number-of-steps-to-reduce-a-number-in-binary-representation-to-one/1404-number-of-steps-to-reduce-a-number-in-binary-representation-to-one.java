class Solution {
    public int numSteps(String s) {
        int st=0;
        int cry=0;
        for(int i=s.length()-1;i>0;i--){
            int bit=s.charAt(i) & 1;
            st+= 1 + (bit ^ cry);
            cry |= bit;
        }
        return cry+st;
    }
}
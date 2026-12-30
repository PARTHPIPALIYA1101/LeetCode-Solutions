class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> fq=new HashMap<>();
        for(String s:arr){
            fq.put(s,fq.getOrDefault(s,0)+1);
        }
        for(String s:arr){
            if(fq.get(s) == 1){
                k--;
                if(k == 0){
                    return s;
                }
            }
        }
        return "";
    }
}
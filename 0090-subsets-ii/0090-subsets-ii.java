class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        int n=nums.length;
        HashSet<ArrayList<Integer>> hash =new HashSet<>();
        for(int i=0;i<(1<<nums.length);i++){
            ArrayList<Integer> arr=new ArrayList<>();
            for(int j=0;j<nums.length;j++){
                int b=nums.length-1-j;
                if((i&(1<<b)) != 0){
                    arr.add(nums[j]);
                }
                Collections.sort(arr);
                hash.add(arr);
            }
        }
        List<List<Integer>>result=new ArrayList<>();
        result.addAll(hash);
        return result;
    }
}
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n=nums1.length;
        int m=nums2.length;
        Set<Integer> ls=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(nums1[i] == nums2[j]){
                    ls.add(nums1[i]);
                }
            }
        }
        int []arr=new int[ls.size()];
        int k=0;
        for(int i:ls){
            arr[k++]=i;
        }
        return arr;
    }
}
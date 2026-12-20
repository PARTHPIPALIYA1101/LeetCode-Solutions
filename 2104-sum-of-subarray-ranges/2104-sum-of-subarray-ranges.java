class Solution {
    public long subArrayRanges(int[] nums) {
        return (max(nums)-min(nums));
    }
    public long min(int []arr){
        int[] ngea= nge(arr);
        int[] pgea= pge(arr);
        long total=0;
        int n=arr.length;
        // int mod = 1000000007;
        for(int i=0;i<n;i++){
            int left=i - pgea[i];
            int right=ngea[i]-i;
            total = (total + (long)left * right * arr[i]);
        }
        return total;
    }
    public int[] nge(int[] arr){
        int n= arr.length;
        Stack<Integer> st = new Stack<>();
        int[] res=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.empty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            res[i] = st.empty() ? n : st.peek();
            st.push(i);
        }
        return res;
    }
    public int[] pge(int[] arr){
        int n= arr.length;
        Stack<Integer> st = new Stack<>();
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            res[i] = st.empty() ? -1 : st.peek();
            st.push(i);
        }
        return res;
    }
    public int[] nge1(int[] arr){
        int n= arr.length;
        Stack<Integer> st = new Stack<>();
        int[] res=new int[n];
        for(int i=n-1;i>=0;i--){
            while(!st.empty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }
            res[i] = st.empty() ? n : st.peek();
            st.push(i);
        }
        return res;
    }
    public int[] pge1(int[] arr){
        int n= arr.length;
        Stack<Integer> st = new Stack<>();
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()] < arr[i]){
                st.pop();
            }
            res[i] = st.empty() ? -1 : st.peek();
            st.push(i);
        }
        return res;
    }
    public long max(int[] arr){
        int[] ngea = nge1(arr);
        int[] pgea = pge1(arr);
        long total = 0;
        int n = arr.length;

        for(int i = 0; i < n; i++){
            long left = i - pgea[i];
            long right = ngea[i] - i;
            total += left * right * arr[i];
        }
        return total;
    }
}
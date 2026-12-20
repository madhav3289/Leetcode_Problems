class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        int [] ngi=nge(nums,n);
        int [] pgi=pge(nums,n);
        int [] nsi=nse(nums,n);
        int [] psi=pse(nums,n);

        long mini=0;
        long maxi=0;
        for(int i=0;i<n;i++){
            mini=mini+((long)nums[i]*(long)(i-psi[i])*(long)(nsi[i]-i));
            maxi=maxi+((long)nums[i]*(long)(i-pgi[i])*(long)(ngi[i]-i));
        }
        return maxi-mini;
    }
    // nge
    public static int [] nge(int [] arr,int n){
        int [] ngi=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ngi[i]=n;
            }
            else if(arr[st.peek()]>arr[i]){
                ngi[i]=st.peek();
            }
            st.push(i);
        }
        return ngi;
    }
    // pge
    public static int [] pge(int [] arr,int n){
        int [] pgi=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                pgi[i]=-1;
            }
            else if(arr[st.peek()]>=arr[i]){
                pgi[i]=st.peek();
            }
            st.push(i);
        }
        return pgi;
    }
    // nse
    public static int [] nse(int [] arr,int n){
        int [] nsi=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nsi[i]=n;
            }
            else if(arr[st.peek()]<arr[i]){
                nsi[i]=st.peek();
            }
            st.push(i);
        }
        return nsi;
    }
    // pse
    public static int [] pse(int [] arr,int n){
        int [] psi=new int[n];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                psi[i]=-1;
            }
            else if(arr[st.peek()]<=arr[i]){
                psi[i]=st.peek();
            }
            st.push(i);
        }
        return psi;
    }
}
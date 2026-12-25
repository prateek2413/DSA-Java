class Solution {
    public int[] sortArray(int[] nums) {
        int r=nums.length-1;
        int l=0;
        helper(nums,l,r);
        return nums;
    }
    public void helper(int[] nums,int l,int r){
        if(l>=r){
            return ;
        }
        int m=l+(r-l)/2;
        helper(nums,l,m);
        helper(nums,m+1,r);
        merge(nums,l,m,r);
    }
    public void merge(int[] nums, int l, int m, int r){
        int n1=m-l+1;
        int n2=r-m;
        int k=l;
        int[] L=new int[n1];
        int[] R=new int[n2];
        for(int i=0;i<n1;i++){
            L[i]=nums[k];
            k++;
        }
        for(int i=0;i<n2;i++){
            R[i]=nums[k];
            k++;
        }
        int i=0;
        int j=0;
        k=l;
        while(i<n1&&j<n2){
            if(L[i]<R[j]){
                nums[k]=L[i];
                i++;
            }else{
                nums[k]=R[j];
                j++;
            }
            k++;
        }
        while(i<n1){
            nums[k]=L[i];
            i++;
            k++;
        }
        while(j<n2){
            nums[k]=R[j];
            j++;
            k++; 
        }
    }
}

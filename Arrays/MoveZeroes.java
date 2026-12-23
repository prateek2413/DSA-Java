class Solution {
    public void moveZeroes(int[] nums) {
        int point1=0;
        int point2=1;
        while(point1<nums.length && point2<nums.length){
            if(nums[point1]==0 && nums[point2]!=0){
                nums[point1]=nums[point2];
                nums[point2]=0;
                point2++;
                point1++;
            }else if(nums[point1]==0&&nums[point2]==0){
                point2++;
            }else{
                point1++;
                point2++;
            }
        }
    }
}

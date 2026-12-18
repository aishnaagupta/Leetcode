class Solution {
    public int[] searchRange(int[] nums, int target) {
        int firstPos = first(nums, target);
        if (firstPos == -1) {
            return new int[] { -1, -1 };
        }

        int lastPos = last(nums, target);
        if (lastPos == -1) {
            return new int[] { -1, -1 };
        }

        return new int[] { firstPos, lastPos };
    }

    private int first(int[] nums, int target){
        int start=0;
        int end=nums.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==nums[mid]){
                ans=mid;
                end=mid-1;
            }
            else if(nums[mid] < target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;
    }

    private int last(int[] nums, int target){
        int start=0;
        int end=nums.length-1;
        int ans=-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==nums[mid]){
                ans=mid;
                start=mid+1;
            }
            else if(nums[mid] < target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return ans;
    }
}
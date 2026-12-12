class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int n = nums.length;

        int first = first_occur(nums,n,target);

        if(first==-1) return new int[]{-1,-1};
        int second = second_occur(nums,n,target);

        return new int[]{first,second};
    }

    public int first_occur(int nums[],int n,int target){
        int low=0;
        int high=n-1;
        int ans = -1;
        while(low<=high){
            int mid = (low+high)/2;

            if(nums[mid]==target){
                ans = mid;
                high = mid-1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return ans;
    }

    public int second_occur(int nums[],int n,int target){
        int low=0;
        int high=n-1;
        int ans = -1;

        while(low<=high){
            int mid = (low+high)/2;

            if(nums[mid]==target){
                ans = mid;
                low=mid+1;
            }else if(nums[mid]>target){
                high = mid-1;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}
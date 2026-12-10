class Solution {
    // flag se karunga jisse ek function me upper or lower bound likh dunga
    public int[] searchRange(int[] nums, int target) {
        return new int[]{
            binarySearch(nums,target,true),
            binarySearch(nums,target,false)
        };
    }

    private int binarySearch(int[] nums,int target,boolean firstOccurence){
        int start=0,end=nums.length-1;
        int ans=-1;

        while(start<=end){
            int mid=start+(end-start)/2;

            if(nums[mid]==target){
                ans=mid;

                if(firstOccurence) end=mid-1;
                else start=mid+1;
            }
            else if(nums[mid]<target) start=mid+1;
            else end=mid-1;
        }
        return ans;
    }
}
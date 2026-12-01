class Solution {
    public void rotate(int[] nums, int k) {
        int n =  nums.length;
        k=k%n;
        reverse(nums, 0 , n-k-1); // reverse from 0 to kth index (4,3,2,1)
        reverse(nums,n-k,n-1); // reverse from K+1 to last element(7,6,5)
        reverse(nums,0,n-1); // reversing entire array (5,6,7,1,2,3,4)
    }

    private void reverse(int[] nums, int start , int end){
        while(start <= end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end]=temp;
            
            start++;
            end--;
        }
    }
}
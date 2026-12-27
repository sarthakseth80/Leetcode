class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
      int ans=0;
      int max_ans =0;

    for(int i : nums){
        if(i == 1){
            ans +=1;
            max_ans = Math.max(ans, max_ans); //2
        }
        else{
            ans= 0;
        }
    }
    return max_ans;
    }
}
class Solution {
    public int findDuplicate(int[] nums) {
        int slow = nums[0];
        int fast = nums[0];
        
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        
        return slow;
        // int n=nums.length;
        // int[] map=new int [n+1];
        // for(int i=0;i<n;i++){
        //     map[nums[i]]= map[nums[i]]+1;
        // }
        // for(int j=0;j<n;j++){
        //     if(map[j]>1){
        //         return j;

        //     }
        // }
        // return -1;
    }
}
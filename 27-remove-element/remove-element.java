class Solution {
    public int removeElement(int[] nums, int val) {
        int w=0;
        int r=0;
        boolean mark=false;
        while(r<nums.length){
            if(nums[r]==val && mark==false){
                mark=true;
                w=r;
            }
            else if(nums[r]!=val ){
                nums[w]=nums[r];
                w++;
                r++;
            }
            else{r++;}
           
        }
    return w;
        // int k=0;
        // int n=nums.length;
        // int l=0;
        // int r=n-1;
        // while(l<=r){
        //     // while(nums[l]!=val){l++;}
        //     if(nums[l]==val){
        //         // int tep=nums[r];
        //         nums[l]=nums[r];
        //         // nums[l]=tep;
        //         r--;
        //         k++;
        //     }
        //     else{l++;}
        // }
        // return l;
    }
}
class Solution {
    public int[] getConcatenation(int[] nums) {
        int []ans=new int[2*nums.length];
        int i=0;
        for(int j=0;j<nums.length;j++){
             ans[j]=nums[i];
             i++;
            
        }
        i=0;
         for(int j=nums.length;j<ans.length;j++){
             ans[j]=nums[i];
             i++;
             
            
        }
        return ans;
    }

}
class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>hmap=new HashMap<>();
      for(int i=0;i<n;i++){
         if(hmap.containsKey(nums[i])){
            return true;
         }
         else{
            hmap.put(nums[i],1);
         }
      }
      return false;  
    }
}
class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n= nums.length;
        
        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i=0;i<n;i++){
            int n1=nums[i];

            int n2=target-n1;
            if(map.containsKey(n2)){
                return new int[]{map.get(n2),i};
            }
            map.put(n1,i);
        }
        return new int[]{};
  
    }
}
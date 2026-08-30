class Solution {
    public boolean containsDuplicate(int[] nums) {
        //brute force
        // for(int i =0 ; i<nums.length ; i++){
        //     for(int j = i+1 ; j<nums.length ; j++){
        //         if(nums[i]==nums[j]){
        //             return true;
        //         }

        //     }
        //}

        //Sorting
        // Arrays.sort(nums);
        // for(int i = 0 ; i< nums.length-1 ; i++){
        //     if(nums[i]==nums[i+1]){
        //         return true;
        //     }
        // }

        //HashSet Appraoch
        // Set <Integer> seen = new HashSet<>();
        // for(int i = 0 ; i<nums.length ; i++){
        //     if(!seen.contains(nums[i])){
        //         seen.add(nums[i]);
        //     }else{
        //         return true;
        //     }
        // }

        //HashSet length comparison approach

        Set <Integer> seen = new HashSet<>();
        for(int i = 0 ; i<nums.length ; i++){
                seen.add(nums[i]);
        }
        if(nums.length!=seen.size()){
            return true;
        }
        return false;
    }
}

class Solution {
    public boolean hasDuplicate(int[] nums) {
        // int l = 0;
        // int r = nums.length-1;

        // List<Integer> numberAppearances = new ArrayList<>();

        // while (r > l){
        //     // System.out.println(nums[l]+"-"+nums[r]);
        //     if (numberAppearances.contains(nums[l]) || numberAppearances.contains(nums[r])){
        //         return true;
        //     }            
        //     if (!numberAppearances.contains(nums[l])){
        //         numberAppearances.add(nums[l]);
        //     }
        //     else if (!numberAppearances.contains(nums[r])){
        //         numberAppearances.add(nums[r]);
        //     }
        //     else{
        //         return true;
        //     }
        //     r --;
        //     l ++;
        // }
        // return false;

        HashMap<Integer, Integer> numApp = new HashMap<>();

        for (int i = 0; i < nums.length; i ++){
            if (numApp.containsKey(nums[i])){
                numApp.put(nums[i], numApp.get(nums[i]) + 1);
            }
            else { 
                numApp.putIfAbsent(nums[i], 1);
            }

        }

        System.out.println(numApp.toString());
        for (Integer number: numApp.values()){
            if (number > 1){
                return true;
            }
        }

        return false;
        
    }
}
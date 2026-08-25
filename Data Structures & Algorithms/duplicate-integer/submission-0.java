class Solution {
    public boolean hasDuplicate(int[] nums) {

        HashSet<Integer> ad=new HashSet<>();
        for (int num: nums){
            if (ad.contains(num)){
                return true;

            }
            ad.add(num);
        }
        return false;
        
    }
}
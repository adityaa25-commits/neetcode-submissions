class Solution {
    public int[] getConcatenation(int[] nums) {
        int a=nums.length;
        int n= a*2;
        int [] ad=new int[n];
        for (int i=0; i<n; i++){
             

            ad[i]=nums[i%a];
           
        }
        return ad;
        
    }
}
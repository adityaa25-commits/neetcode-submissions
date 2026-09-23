class Solution {
 
    public String encode(List<String> strs) {
        String a="";
        for (int i=0; i< strs.size(); i ++)
        {
            char[] arr=strs.get(i).toCharArray();
            for (int j=0; j<arr.length; j++){
           a=a+arr[j];
           }
           a=a+"x!";
        }
        
        return a;
    }

    public List<String> decode(String str) {
    List<String> adi=new ArrayList<>();
    String b="";

    char[] arr=str.toCharArray();
   for (int i=0; i<arr.length; i++){
    if (arr[i]=='x!'){
        adi.add(b);
        b="";
        continue;
     }
     b=b+arr[i];
    
   }
   return adi;
    }
}

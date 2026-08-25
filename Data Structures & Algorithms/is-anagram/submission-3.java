class Solution {
    public boolean isAnagram(String s, String t) {
HashMap<Character,Integer> a=new HashMap<>();
HashMap<Character,Integer> b=new HashMap<>();
if (s.length()!=t.length()){
    return false;}
    for (int i=0; i<s.length(); i++){
       a.put(s.charAt(i),a.getOrDefault(s.charAt(i),0)+1);
    }

    for (int j=0; j<s.length(); j++){
      b.put(t.charAt(j),b.getOrDefault(t.charAt(j),0)+1);
    }
    

return a.equals(b);
    }
}

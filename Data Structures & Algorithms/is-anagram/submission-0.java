class Solution {
    public boolean isAnagram(String s, String t) {
if (s.length()==t.length()){
    int sum=0;
    int sum1=0;
    for (int i=0; i<s.length(); i++){
        sum+=(int)(s.charAt(i)-'a');
    }

    for (int j=0; j<s.length(); j++){
        sum1+=(int)(t.charAt(j)-'a');
    }
    if (sum1==sum){
        return true;
    }
}
return false;
    }
}

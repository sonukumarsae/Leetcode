class Solution {
    public boolean isPalin(String str){
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public String longestPalindrome(String s) {
      int len=0;
      String res="";
    //   if(s.length()==1){
    //     return s;
    //   }
      for(int i=0;i<s.length();i++){
        for(int j=i+1;j<=s.length();j++){
            String sub=s.substring(i,j);
            if(isPalin(sub)){
                if(sub.length()>len){
                    len=sub.length();
                    res=sub;
                }
            }
        }
      }
      return res;
    }
}
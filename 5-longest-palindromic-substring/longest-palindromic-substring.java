class Solution {
    // public boolean isPalin(String str){
    //     int i=0;
    //     int j=str.length()-1;
    //     while(i<j){
    //         if(str.charAt(i)!=str.charAt(j)){
    //             return false;
    //         }
    //         i++;
    //         j--;
    //     }
    //     return true;
    // }
    public String longestPalindrome(String s) {
      int len=0;
      String res="";
  
    //   for(int i=0;i<s.length();i++){
    //     for(int j=i+1+len;j<=s.length();j++){
    //         String sub=s.substring(i,j);
    //         if(isPalin(sub)){
    //             if(sub.length()>len){
    //                 len=sub.length();
    //                 res=sub;
    //             }
    //         }
    //     }
    //   }
    //   return res;

    for(int i=0;i<s.length();i++){
        
        int left=i;
        int right=i;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;

            
        }
        if((right-left-1)>len){
            len=right-left-1;
            res=s.substring(left+1,right);
        }
        
        
             left=i;
         right=i+1;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;

            
        }
        if((right-left-1)>len){
            len=right-left-1;
            res=s.substring(left+1,right);
        }
        

    }
    return res;
    }
}
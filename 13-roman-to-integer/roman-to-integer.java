class Solution {
 
    public int romanToInt(String s) {
    HashMap<Character,Integer> map=new HashMap<>();
    map.put('I',1);
    map.put('V',5);
    map.put('X',10);
    map.put('L',50);
    map.put('C',100);
    map.put('D',500);
    map.put('M',1000);
    int num=0;
        for(int i=s.length()-1;i>=0;i--){
          char curr=s.charAt(i);
          if(i>=1 && map.get(curr)>map.get(s.charAt(i-1))){
            num+=map.get(curr)-map.get(s.charAt(i-1));
            i--;
          } 
          else{
           num+=map.get(curr);
          } 
        }
        return num;
    }
}
class Solution {
    public int minDeletion(String s, int k) {
       //y-->3
       //z-->2

       HashMap<Character,Integer> map=new HashMap<>();
       for(int i=0;i<s.length();i++){
        map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0) +1);
       } 
       PriorityQueue<Integer> pq=new PriorityQueue<>();
       pq.addAll(map.values());

       if(map.size()==k){
        return 0;
       }
       int minimumdel=0;
       if(map.size()>k){
        while(pq.size()!=k){
            minimumdel+=pq.poll();
        }
       }
       return minimumdel;
    }
}
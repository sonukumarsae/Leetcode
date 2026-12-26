class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        //
        List<Integer> list=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int curr=bulbs.get(i);
            map.put(curr,map.getOrDefault(curr,0)+1);

        }
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
           if(entry.getValue()%2!=0){
            list.add(entry.getKey());
           }

        }
        if(list.size()==0){
            return list;
        }
        Collections.sort(list);
        return list;
    }
}
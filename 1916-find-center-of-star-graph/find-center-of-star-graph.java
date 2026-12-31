class Solution {
    public int findCenter(int[][] edges) {
        int center1=-1;
        int center2=-1;
        for(int edge[]:edges){
            int u=edge[0];
            int v=edge[1];
            if(center1==-1){
                center1=u;
                center2=v;
            }
            else if(center1==u){
                return center1;
            }
           else if(center1==v){
            return center1;
           }
          else{
        return center2;
          }
        }
        return -1;
    }
}
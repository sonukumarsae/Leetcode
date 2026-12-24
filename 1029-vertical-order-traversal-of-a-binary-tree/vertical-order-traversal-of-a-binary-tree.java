/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */


class Solution {
     static class Info implements Comparable<Info>{
    int val;
    int row;
    int col;
    int level;
    public Info(int val , int row,int col,int level){
        this.val=val;
        this.col=col;
        this.row=row;
        this.level=level;
    }
    @Override
    public int compareTo(Info I2){
        if(this.col==I2.col){
            if(this.level==I2.level){
                return this.val-I2.val;
            }
            else{
                return this.level-I2.level;
            }
        }
        return this.col-I2.col;
    }
 }
  public void storeVal(TreeNode root, PriorityQueue<Info> pq,int row,int col,int level){
    if(root==null){
        return;
    }
    pq.add(new Info(root.val,row,col,level));
    storeVal(root.left,pq,row+1,col-1,level+1);
    storeVal(root.right,pq,row+1,col+1,level+1);
 }
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        PriorityQueue<Info> pq=new PriorityQueue<>();
        storeVal(root,pq,0,0,0);
        List<List<Integer>> list=new ArrayList<>();
        int i=0;
        while(!pq.isEmpty()){
            Info curr=pq.poll();
            list.add(new ArrayList<>());
             list.get(i).add(curr.val);
            while(!pq.isEmpty() && curr.col==pq.peek().col){
               list.get(i).add(pq.poll().val);
            }
            i++;
        }
        return list;
    }
    
}
class Solution {
    // public void helper(int nums[],int target, int i,long currSum,List<List<Integer>> list,List<Integer> currList){
      
    //     if(currSum==target && currList.size()==4){
    //         list.add(new ArrayList<>(currList));
    //         return;
    //     }
    //         if(i==nums.length){
    //         return;
    //     }
    //     if(currList.size()==4){
    //         return;
    //     }
    //     currList.add(nums[i]);
        
    //     helper(nums,target,i+1,currSum+nums[i],list,currList);
    //     currList.remove(currList.size()-1);
    //     while(i+1<nums.length && nums[i]==nums[i+1]){
    //        i++;
    //     }
        
    //     helper(nums,target,i+1,currSum,list,currList);
        
    // }
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
       List<List<Integer>> list=new ArrayList<>();
       List<Integer> currList=new ArrayList<>();
    //    helper(nums,target,0,0,list,currList);

    for(int i=0;i<nums.length;i++){
        if(i>0 && nums[i]==nums[i-1]){
            continue;
        }
        for(int j=i+1;j<nums.length;j++){
           if(j>i+1 && nums[j]==nums[j-1]){
            continue;
           }
            int left=j+1;
            int right=nums.length-1;
          while(left<right){
            long currSum=(long)nums[i]+nums[j]+nums[left]+nums[right];
            if(currSum==target){
              
                currList.add(nums[i]);
                currList.add(nums[j]);
                currList.add(nums[left]);
                currList.add(nums[right]);
                list.add(new ArrayList<>(currList));
                currList=new ArrayList<>();
                 left++;
                  right--;
                while(left<right && nums[left]==nums[left-1]){
                    left++;
                }
                while(right>left && nums[right]==nums[right+1]){
                    right--;
                }
                 
                
            }
            else if(currSum<target){
                left++;
            }
            else{
                right--;
            }
          }
        }
    }
       return list;
    }
}
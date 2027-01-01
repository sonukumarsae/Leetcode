class Solution {
    public void sortColors(int[] nums) {
      //2,0,2,1,1,0
      //0,2,2,1,1,0
    //   for(int i=0;i<nums.length;i++){
    //     for(int j=i+1;j<nums.length;j++){
    //         if(nums[i]>nums[j]){
    //             int temp=nums[i];
    //             nums[i]=nums[j];
    //             nums[j]=temp;
    //         }
    //     }
    //   }  

    int low=0;
    int mid=0;
    int high=nums.length-1;
    while(mid<=high){
        if(nums[mid]==2){
            int temp=nums[mid];
            nums[mid]=nums[high];
            nums[high]=temp;
            high--;
        }
        else if(nums[mid]==1){
            mid++;
        }
        else{
            int temp=nums[mid];
            nums[mid]=nums[low];
            nums[low]=temp;
            mid++;
            low++;
        }
    }
    
      
    }
}
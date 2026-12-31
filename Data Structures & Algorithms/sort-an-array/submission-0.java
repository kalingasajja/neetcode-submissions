class Solution {
    public int[] sortArray(int[] nums) {

        mergeSort(nums,0,nums.length-1);
        return nums;
        
    }

    public void mergeSort(int nums[], int left, int right){
        if(left<right){
            int mid = left + (right-left)/2;

            mergeSort(nums,left, mid);
            mergeSort(nums,mid+1,right);
            merge(nums, left, mid, right);
        }
    }

    public void merge(int nums[],int left, int mid, int right){

        int temp[] = new int[right-left+1];
        for(int i=left;i<=right;i++){
            temp[i-left] = nums[i];

        }

        int i=left , j= mid+1, k = left;

        while(i<=mid && j<=right){
            if(temp[i-left]<=temp[j-left]){
                nums[k++] = temp[i-left];
                i++;
            }
            else {
                nums[k++] = temp[j-left];
                j++;

            }
        }

        while(i<=mid){
            nums[k++] = temp[i-left];
            i++;
        }
        while(j<=right){
            nums[k++] = temp[j-left];
            j++;
        }
    }
}
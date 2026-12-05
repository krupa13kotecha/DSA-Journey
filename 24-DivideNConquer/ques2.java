//Given an array nums of size n, return the majority element. (MEDIUM)
//The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
/*Divide & Conquer
Idea : If we know the majority element in the left and right halves of an array, we can
determine which is the global majority element in linear tim */
//Time Complexity : O(nlogn)  Space Complexity : O(logn)

public class ques2 {
    private static int countInRange(int[] nums , int num , int low , int high){
        int count = 0;
        for(int i=low; i<=high; i++){
            if(nums[i]==num){
                count++;
            }
        }
        return count;
    }
    private static int majorityElementRec(int[] nums, int low , int high ){
        
        //base case : the only element in an array of size 1 is the majority element.
        if(low==high){
            return nums[low];
        }

        //recurse on left and right halves of this slice.
        int mid = low + (high-low)/2;
        int left = majorityElementRec(nums, low, mid);
        int right = majorityElementRec(nums, mid+1, high);

        //if the two halves agree on the majority element, return it.
        if(left==right){
            return left;
        }

        //otherwise, count each element and return the "winner"
        int leftCount = countInRange(nums, left, low, high);
        int rightCount = countInRange(nums, right, low, high);

        return leftCount>rightCount ? left : right;
    }

    public static int majorityElement(int[] nums) {
        return majorityElementRec(nums, 0, nums.length-1);
    }

    public static void main(String args[]){
        int arr[] = {2,2,1,1,1,2,2};
        System.out.println(majorityElement(arr));
    }

    
}

/*For a given integer array of size N. You have to find all the occurrences
(indices) of a given element (Key) and print them. Use a recursive function to solve this
problem. */
public class ques1 {
    public static void main(String args[]){
        int arr[] = {1,2,3,3,5,6,7,8,9,3};
        int key = 3;
        allIndices(arr,key,0);
    }
public static void allIndices(int arr[], int key, int idx){
    if(idx==arr.length){
        return;
    }
    if(arr[idx]==key){
        System.out.print(idx + " ");
    }
    allIndices(arr, key, idx+1);
}
}
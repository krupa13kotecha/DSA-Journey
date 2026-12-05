/*Apply Merge sort to sort an array of Strings. (Assume that all the characters in
all the Strings are in lowercase)*/
import java.util.*;
public class ques1 {
    public static void mergesort(String arr[], int si , int ei ){
        //base case 
        if (si>=ei){
            return;
        }

        int mid = si+(ei-si)/2;

        //sort left half
        mergesort(arr, si, mid);
        //sort right half   
        mergesort(arr, mid+1, ei);
        //merge
        merge(arr, si, mid, ei);
    }

    public static void merge(String[] arr, int si, int mid, int ei){
        String temp[] = new String[ei-si+1];
        int i = si; //iterator for left part
        int j = mid+1; //iterator for right part
        int k = 0; //iterator for temp array

        while(i<=mid && j<=ei){
            if(arr[i].compareTo(arr[j])<0){
                temp[k] = arr[i];
                i++;
            }else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        //left part
        while(i<=mid){
            temp[k++] = arr[i++];
        }

        //right part
        while(j<=ei){
            temp[k++] = arr[j++];
        }

        //copy temp array to original array
        for(k=0, i=si; k<temp.length; k++, i++){
            arr[i] = temp[k];
        }
    }

    public static void main(String args[]){
        String arr[] = {"sun", "earth", "mars", "mercury", "venus"};
        mergesort(arr, 0, arr.length-1);
        
        System.out.println(Arrays.toString(arr));
    }
    
}

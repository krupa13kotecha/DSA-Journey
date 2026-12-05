//Find the Inversion Count in the array. (HARD)
/*inversion count indicates how far (or close) the array is from
being sorted */
public class ques3 {
    public static int merge(int arr[] , int left, int mid, int right){
        int i = left , j = mid , k = 0;
        int invCount=0;
        int temp[] = new int[right-left+1];
        while ((i<mid) && (j<=right)){
            if(arr[i]<=arr[j]){
                temp[k] = arr[i];
                i++;
                k++;
            }else{
                temp[k] = arr[j];
                invCount+=(mid - i);
                j++;
                k++;

            }
        }

        while(i<mid){
            temp[k] = arr[i];
            i++;
            k++;
        }   
        while(j<=right){
            temp[k] = arr[j];
            j++;
            k++;
        }
        for (i = left, k=0;i<right; i++,k++){
            arr[i] = temp[k];
        }
        return invCount;

    }
    private static int mergeSort(int arr[], int left, int right){
        int invCount = 0;
        if (right>left){
            int mid = (left+right)/2;
            invCount+=mergeSort(arr, left, mid);
            invCount+=mergeSort(arr, mid+1, right);
            invCount+=merge(arr, left, mid+1, right);
        }
        return invCount;
    }

    public static int getInversions (int arr[]) {
        int n = arr.length;
        return mergeSort(arr, 0, n-1);
    }

    public static void main(String args[]){
        int arr[]= {11, 3, 2, 1};
        System.out.println(getInversions(arr));
    }
    
}

class Solution {

    public static void Merge(int[] arr,int low,int mid,int high){

        int i= low;
        int j = mid+1;
        int k=0;
        int[] temp = new int[high - low + 1];

        while( i<=mid && j<=high){

            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];
            }
            else{
                temp[k++] = arr[j++];
            }
        }

        while(i <= mid){
            temp[k++] = arr[i++];
        }
        while(j <= high){
            temp[k++] = arr[j++];
        }

        for(int r=0; r<temp.length; r++){
            arr[r+low] = temp[r];
        }

    }

    public static void solveMergeSort(int[] arr, int low, int high){

        if(low >= high){
            return;
        }

        int mid = low + (high - low)/2;

        solveMergeSort(arr,low,mid);
        solveMergeSort(arr,mid+1,high);
        Merge(arr,low,mid,high);
    }

    public int[] sortArray(int[] arr) {
        
        int n = arr.length;

        // for(int i=0 ;i<n-1; i++){
        //     for(int j=0; j<n-i-1; j++){
        //         if(arr[j] > arr[j+1]){
        //             int temp = arr[j];
        //             arr[j] = arr[j+1];
        //             arr[j+1] = temp;
        //         }
        //     }
        // }

        // for(int i=0; i<n-1; i++){
        //     int minIndex = i;
        //     for(int j=i+1; j<n; j++){
        //         if(arr[j] < arr[minIndex]){
        //             minIndex = j;
        //         }
        //     }
        //     int temp = arr[i];
        //     arr[i] = arr[minIndex];
        //     arr[minIndex] = temp;
        // }

        // for(int i=1; i<n; i++){
        //     int key = arr[i];
        //     int j = i-1;

        //     while(j>=0 && arr[j]>key){
        //         arr[j+1] = arr[j];
        //         j--;
        //     }

        //     arr[j+1] = key;
        // }

        int low = 0;
        int high = n - 1;
        solveMergeSort(arr,low,high);
        return arr;
    }
}
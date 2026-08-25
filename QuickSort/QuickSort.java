class QuickSort{
    static void quickSort(int[] arr, int low, int high){
        if(low<high){
            int partitionIndex = partition(arr, low, high);
            quickSort(arr,low,partitionIndex-1);
            quickSort(arr,partitionIndex+1,high);
        }
    }
    static int partition(int[] arr,int low, int high){
        int i = low;
        int j = high;
        int pivotElement = arr[low];
        while(i<j){
            while(arr[i]<=pivotElement && i<=high-1)
                i++;
            while(arr[j]>pivotElement && j>=low+1)
                j--;
            if(i<j)
                swap(arr,i,j);
        }
        swap(arr,low,j);
        return j;
    }
    static void swap(int[]arr,int a,int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {12,33,24,12,5,6};
        quickSort(arr,0,arr.length-1);
        for (int i : arr)
            System.out.print(i+" ");
    }
}
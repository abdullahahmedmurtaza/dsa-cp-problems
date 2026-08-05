class QuickSort{
    static void qs(int[] arr, int low, int high){
        if(low<=high){
            int partition = quickSort(arr, low, high);
            qs(arr, low, partition-1);
            qs(arr, partition+1, high);
        }
    }
    static int quickSort(int[] arr, int low, int high){
        int pivotElement = arr[low];
        int i = low;
        int j = high;
        while(low<high){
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
    
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    
    public static void main(String[] args){
        int[] arr = {12,22,31,5,89,0};
        qs(arr,0,arr.length-1);
        for(int i:arr)
            System.out.print(i+" ");
    } 
}

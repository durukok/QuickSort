public class QuickSort {
    private static void swap(int[] array,int firstIndex,int secondIndex) {
        int temp = array[firstIndex];
        array[firstIndex] = array[secondIndex];
        array[secondIndex] = temp;
    }
    public static int partition(int[] array,int pivotIndex,int endIndex){
        int swapIndex=pivotIndex;
        for(int i=pivotIndex+1;i<=endIndex;i++){
            if(array[i]<array[swapIndex]){
                swapIndex++;
                swap(array,swapIndex,i);
            }
        }
        swap(array,pivotIndex,swapIndex);
        return swapIndex;
    }
    public static void quickSort(int[] array,int left,int right){
        if(left>=right) return;
        int pivotIndex=partition(array,left,right);
        quickSort(array,left,pivotIndex-1);
        quickSort(array,pivotIndex+1,right);

    }
}

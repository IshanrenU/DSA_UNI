import java.util.Random;
public class Sorts{
    public void bubbleSort(int[] A)
{
    boolean swapped;

    for(int i = 0; i < A.length - 1; i++)
    {
        swapped = false;

        for(int j = 0; j < A.length - 1 - i; j++)
        {
            if(A[j] > A[j + 1])
            {
                int temp = A[j];
                A[j] = A[j + 1];
                A[j + 1] = temp;

                swapped = true;
            }
        }

        // If no swaps happened, array is already sorted
        if(!swapped)
        {
            break;
        }
    }
}
        // selection sort
    public void selectionSort(int[] A)
    {
      for (int i=0;i<=A.length-1;i++){
        int minIdx=i;
        for(int j=i+1;j<=A.length-1;j++){
          if(A[j]<A[minIdx]){
            minIdx=j;
          
        }
      }
        int temp=A[minIdx];
        A[minIdx]=A[i];
        A[i]=temp;
    }}



    // insertion sort
    public void insertionSort(int[] A)
    {
      for (int i=1;i<A.length;i++){
        int j=i;
        while((j>0)&&(A[j-1]>=A[j])){
          int temp=A[j];
          A[j]=A[j-1];
          A[j-1]=temp;
          j--;
        }
        
      }
    }
    public void MergeSort(int[] arr){
        int len=arr.length;
        int left=0;
        int right=len-1;

        MergeSortRec(arr,left,right);

    }
    private void MergeSortRec(int[] arr,int leftIdx,int rightIdx){
        if(leftIdx<rightIdx){
            int midIdx=(leftIdx+rightIdx)/2;
            MergeSortRec(arr, leftIdx, midIdx);
            MergeSortRec(arr,midIdx+1,rightIdx);
            Merge(arr,leftIdx,midIdx,rightIdx);
        
        }
        
    }
    private void Merge(int[] arr,int leftIdx,int midIdx,int rightIdx){
        int[] tempArr=new int[rightIdx-leftIdx+1];
        int ii=leftIdx;
        int jj=midIdx+1;
        int kk=0;
        while((ii<=midIdx)&&(jj<=rightIdx)){
            if(arr[ii]<=arr[jj]){
                tempArr[kk]=arr[ii];
                ii=ii+1;
                
            }
            else{
                tempArr[kk]=arr[jj];
                jj=jj+1;
            }
            kk=kk+1;
        }
        for(;ii<=midIdx;ii++){
            tempArr[kk]=arr[ii];
            kk++;

        }
        for(;jj<=rightIdx;jj++){
            tempArr[kk]=arr[jj];
            kk++;
        }
        for(kk=leftIdx;kk<=rightIdx;kk++){
            arr[kk]=tempArr[kk-leftIdx];
        }

    }
    public void QuickSort(int[] arr){
        int lIdx=0;
        int rIdx=arr.length-1;
        QuickSortRec(arr,lIdx,rIdx);
    }
    private void QuickSortRec(int[] arr,int flIdx,int frIdx){
        if(flIdx<frIdx){
            int pivotIdx=Partition(arr,flIdx,frIdx);
            QuickSortRec(arr,flIdx,pivotIdx-1);
            QuickSortRec(arr,pivotIdx+1, frIdx);

        }

    }
    private int Partition(int[] arr,int leftIndex,int rightIndex){
        int pivotVal=arr[leftIndex];
        int ii=leftIndex+1;
        int jj=rightIndex;
        while(ii<=jj){
            while((ii<=rightIndex)&&(arr[ii]<=pivotVal)){
                ii=ii+1;

            }
            while(arr[jj]>pivotVal){
                jj=jj-1;

            }
            if(ii<jj){
                Swap(arr,ii,jj);
            }
        }
        Swap(arr,leftIndex,jj);
        return jj;
    }
    private void Swap(int[] arr,int i,int j ){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    public void QuickSortMedian3(int[] arr){
    QuickSortMedian3Rec(arr, 0, arr.length - 1);
}
    private void QuickSortMedian3Rec(int[] arr, int left, int right){
    if(left < right){
        int pivotIdx = PartitionMedian3(arr, left, right);
        QuickSortMedian3Rec(arr, left, pivotIdx - 1);
        QuickSortMedian3Rec(arr, pivotIdx + 1, right);
    }
}  
    private int MedianOfThree(int[] arr, int left, int right){
    int mid = (left + right) / 2;

    int a = arr[left];
    int b = arr[mid];
    int c = arr[right];

    if((a > b) != (a > c)) return left;
    else if((b > a) != (b > c)) return mid;
    else return right;
}
     private int PartitionMedian3(int[] arr, int left, int right){

    int medianIndex = MedianOfThree(arr, left, right);

    Swap(arr, left, medianIndex); // move pivot to front

    int pivotVal = arr[left];
    int ii = left + 1;
    int jj = right;

    while(ii <= jj){

        while(ii <= right && arr[ii] <= pivotVal){
            ii++;
        }

        while(arr[jj] > pivotVal){
            jj--;
        }

        if(ii < jj){
            Swap(arr, ii, jj);
        }
    }

    Swap(arr, left, jj);
    return jj;
}
    public void QuickSortRandom(int[] arr){
        int lIdx=0;
        int rIdx=arr.length-1;
        QuickSortRandomRec(arr,lIdx,rIdx);
    }   
    private void QuickSortRandomRec(int[] arr,int flIdx,int frIdx){
        if(flIdx<frIdx){
            int pivotIdx=Randomfunc(arr,flIdx,frIdx);
            QuickSortRandomRec(arr,flIdx,pivotIdx-1);
            QuickSortRandomRec(arr,pivotIdx+1, frIdx);

        }

    }
    private int Randomfunc(int[] arr,int left,int right){
        Random rand =new Random();
        int randomIndex=left+rand.nextInt(right-left+1);
        Swap(arr,randomIndex,left);
        return PartitionRandom(arr,left,right);
    
    
    
    }
    private int PartitionRandom(int[] arr,int leftIndex,int rightIndex){
        int pivotVal=arr[leftIndex];
        int ii=leftIndex+1;
        int jj=rightIndex;
        while(ii<=jj){
            while((ii<=rightIndex)&&(arr[ii]<=pivotVal)){
                ii=ii+1;

            }
            while(arr[jj]>pivotVal){
                jj=jj-1;

            }
            if(ii<jj){
                Swap(arr,ii,jj);
            }
        }
        Swap(arr,leftIndex,jj);
        return jj;
    }
    



}
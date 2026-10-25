//Find the peak index in a mountain Arrays: this is a second soluctions 
import java.util.*;
public class peakIndex{
    static int peak(int[] arr){
        int low=0; 
        int high=arr.length-1;

        while(low<high){
            int mid=(low+high)/2;
            if(arr[mid]>arr[mid+1])
                high=mid;
            else
            low=mid+1;
        }
         return low;
    }
    public static void main(String [] args){
         int arr[]={0,1,2,5,12,6};
        int result= peak(arr);
        System.out.print(result);
    }
}
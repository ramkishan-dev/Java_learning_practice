//Search in decending sorted arrays: 
import java.util.*;
public class decendingSorted{
    static int decending(int arr [], int tar){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid= (low+high)/2;
            if(arr[mid]==tar){
                return mid;
            }
            else if(arr[mid]>tar){
                low=mid-1;
            }
            else
            high=mid+1;
        }
        return -1;
    }
    public static void main(String[] args){
        int arr[]={100,85,78,54,24,12,9,8,7,3,1};
        int tar=78;
       int result = decending(arr, tar);
        System.out.print(result);
    }

}
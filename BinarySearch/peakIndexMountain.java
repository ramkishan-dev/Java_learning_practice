//Peak index ina a Mountain Array...
import java.util.*;
public class peakIndexMountain{
    static int peakIndex(int arr[]){
        int low=1, high=arr.length-2;

        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]>arr[mid-1]&&arr[mid]>arr[mid+1]){
                return mid;
            }
            else if(arr[mid]>arr[mid-1] && arr[mid]<arr[mid+1]){
                low=mid+1;
            }
            else{
            high=mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int arr[]={0,1,2,5,12,6};
        int result= peakIndex(arr);
        System.out.print(result);
    }
}
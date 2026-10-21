//Binary Search
/*1. It works on a sorted Array.
  2. it eliminate half of the remaining search space in each iteraton..
  3. It uses the middle element to decide which half to search next..
  */
import java.util.*;
public class binarySearch{
    static int BinaryS(int[] arr, int target){
        int low=0;
        int high=arr.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        } 
        return -1;
    }
    public static void main(String[] args){
        int arr[]={20,30,45,52,65,80,85,98,122};
        int target=80;
        int index=BinaryS(arr,target);
        if(index!=-1){
            System.out.println("Elements is found at index: "+ index);
        }else{
            System.out.print("Elements is not found.");
        }
    }
} 
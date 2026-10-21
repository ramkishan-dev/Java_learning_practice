import java.util.*;
class sortedDecending{
    static void decending(int [] arr){
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]<arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            } 
        }
        for(int a=0; a<arr.length; a++){
            System.out.print(arr[a]+" ");
        }
    }
    public static void main(String[] args){
        int arr[]={53,43,1,2,5};
        decending(arr);
    }
}
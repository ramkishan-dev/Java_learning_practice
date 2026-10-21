//Given an array nums sorted in non-decreasing order. Every number in the array except one appears twice.
//  Find the single number in the array.
//= [1, 1, 3, 5, 5], output: 3

class findSingle{
    static void find(int[] arr){
       int i=0;
       while(i+1<arr.length){
        if(arr[i]!=arr[i+1]){
            System.out.print(arr[i]);
            return;
        }
        i+=2;
       }
          System.out.println(arr[arr.length - 1]);
    }
    public static void main(String[] args){
        // int arr[]={1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
        int arr[]={1, 1,5, 5, 3};
        find(arr);
      
    }
}  

//return 
/*
class findSingle{
    static int find(int[] arr){
       int i=0;
       while(1+i<arr.length){
        if(arr[i]!=arr[i+1]){
            return arr[i];
        }
        i+=2;
       }
       return arr[arr.length - 1];
    }
    public static void main(String[] args){
        // int arr[]={1, 1, 2, 2, 3, 3, 4, 5, 5, 6, 6};
        int arr[]={1, 1, 3, 5, 5};
        // find(arr);
        System.out.print(find(arr));
      
    }
}  */

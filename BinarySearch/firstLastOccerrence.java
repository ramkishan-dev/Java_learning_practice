class firstLastOccerrence{
    ArrayList<Integer> find(int arr[], int tar){
       ArrayList<Integer> ans= new ArrayList<>(); 
        //first occurence.
        int low=0, high=arr.length-1, index=-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]<tar){
                low=mid+1;
            }
            else if(arr[mid]>tar){
                high=mid-1;
            }
            else{
                index=mid;
                high=mid-1;
            }
        }
         ans.add(index);

         //last occurence

         low=0, high=arr.length-1;
         index=-1;
         while(low<=high){
            if(arr[mid]==tar){
                index=mid;
                low=mid+1;
            }
            else if(arr[mid]<tar){
                low=mid+1;
            }
            else
            high=mid-1;
         }
         ans.add(index);
         return and ;

    }
    public static void main(String[] args){
        int arr[]= {4,5,5,9,12,12,12,79,82,87,87,91};
        int tar=12,
        find(arr, tar);
        System.out.print(ans);
    }
}
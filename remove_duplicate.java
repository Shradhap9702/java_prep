
public class remove_duplicate{
    public static void removeDuplicate(int arr[]){
        int i = 0;
        for(int j = 1; j < arr.length; j++){
            if(arr[i] != arr[j]){
               arr[i+1] = arr[j];
               i++;   
            }
        }
    }
    public static void main(String []args){
       int arr[]  = {1,1,2,2,3,4,5};
         removeDuplicate(arr);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
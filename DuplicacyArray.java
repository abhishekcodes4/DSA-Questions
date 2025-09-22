
public class DuplicacyArray {
    /*
    Given an integer array nums, return true if any value appears at least twice in the array,
    and return false if every element is distinct
     */

    public static boolean checkDuplicacy(int[] arr){

        for (int i=0; i<arr.length; i++){
            for (int j=i+1; j<arr.length; j++){

                if (arr[i] == arr[j]){
                    return true;

                }
            }
        }
        return false;
    }


    public static void main(String args[]){
        int[] array = {1, 1, 2, 3, 2};
        System.out.println(checkDuplicacy(array));

    }
}

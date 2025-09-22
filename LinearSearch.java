import java.util.*;
public class LinearSearch {

    public static int  linearSearch(int[] arr, int key){
        for (int i=0; i<arr.length; i++){
            if (arr[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = {10,20,30,50,40,22};
        int key = 10;

        int index = linearSearch(array,key);
        if (index == -1) {
            System.out.println("Not found "+index);
        }else
            System.out.println("Index found at "+index);





    }
}







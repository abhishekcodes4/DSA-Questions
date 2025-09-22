public class ReverseArray {

    public static void reverseArray(int[] arr){
        int first = 0;
        int last = arr.length-1;

        while (first < last){
            int temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;

            first++;
            last--;
        }

    }
    public static void main(String[] args){

        int[] array = {1,2,3,4,5,6,7};
        reverseArray(array);
        for (int i: array){
            System.out.print(i+" ");
        }



    }
}

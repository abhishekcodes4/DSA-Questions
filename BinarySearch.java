public class BinarySearch {
    public static int binarySearch(int[] arr, int key){
        int start = 0;
        int end = arr.length - 1;

        while ( start <= end){
            int mid = (start + end)/2;

            if (arr[mid] == key){
                return mid;
            }
            if (arr[mid] < key){
                start = mid + 1;
            }
            else {
                end = mid-1;
            }

        }
        return -1;
    }




    public static void main(String args[]){
        int[] array = {10,20,30,40,50,60};
        int key = 30;
        int index = binarySearch(array,key);
        if (index == -1){
            System.out.println("Not found");
        }
        else {
            System.out.println(key+" found at index "+index);
        }
    }
}



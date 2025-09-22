public class SubArrays {

    public static void printSubArrays(int[] arr){
        int ts = 0;

        for (int i=0; i<arr.length; i++){
//            int start = i;
            for (int j=i; j<arr.length; j++){
//                int end = j;
                for (int k=i; k<=j; k++){

                    System.out.print(arr[k] + " ");
                    ts++;
                }

                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total SubArray is "+ts);
    }
    public static void main(String[] args){
        int[] array = {2,4,6,8,10};

        printSubArrays(array);
    }
}

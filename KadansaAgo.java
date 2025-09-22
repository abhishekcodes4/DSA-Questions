public class KadansaAgo {

    public static void maxSubArraySum(int[] arr){
        int sum = 0;
        int max = Integer.MIN_VALUE;

        for (int i=0; i<arr.length; i++) {

            sum = sum + arr[i];
            if (sum < 0) {
                sum = 0;
            }
            max = Math.max(sum, max);


        }
        System.out.println("Max of SubArray Sum is: "+max);
    }

    public static void main(String[] args){
        int[] array = {-2,-3,-4,-1};

       maxSubArraySum(array);
    }
}

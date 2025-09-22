public class MaxSubArraySum {

    /*
    Brute Force
     */

    public static void maxSubArraySum(int[] arr){
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for (int i =0; i<arr.length; i++){
            for (int j=i; j<arr.length; j++){
                sum = 0;
                for (int k=i; k<=j; k++){
                    sum = sum + arr[k];
                }
                System.out.println(sum);
                if (sum > max){
                    max = sum;
                }

            }

        }
        System.out.println("Max sum of array is "+max);
    }
    public static void main(String[] args){

        int[] array = {1,-2,6,-1,3};
        maxSubArraySum(array);
    }

}

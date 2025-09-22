public class MaxSubArraySumPrifixMethod {

    public static void subArraySum(int[] arr){
        int sum = 0;
        int max = Integer.MIN_VALUE;

        int[] prefix = new int[arr.length];

         prefix[0] = arr[0];
         for (int i=1; i<arr.length; i++){
              prefix[i]  = prefix[i -1] + arr[i];
         }

         for (int i=0; i<arr.length; i++){
             for (int j=i+1; j<arr.length; j++){

                 sum = i == 0 ? prefix[j] : prefix[j] - prefix[i -1];
                 if (sum > max){
                     max = sum;
                 }

             }
         }
        System.out.println("Max sum of subArray is "+max);
    }

    public static void main(String[] args){
        int[] array = {1,-2,6,-1,3};
        subArraySum(array);
    }

}

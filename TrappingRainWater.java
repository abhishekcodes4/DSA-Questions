public class TrappingRainWater {

    public static int trapedRainWater(int[] barheight){

        int n = barheight.length;

        //Left Max boundary height
        int[] leftheight = new int[n];
        leftheight[0] = barheight[0];
        for (int i=1; i<n; i++){
            leftheight[i] = Math.max(barheight[i], leftheight[i-1]);
        }

        //Right Max boundary

        int[] rightheight = new int[n];
        rightheight[n-1] = barheight[n-1];
        for (int i=n-2; i>=0; i--){
            rightheight[i] = Math.max(barheight[i],rightheight[i+1]);
        }

        int trapedwater = 0;
        for (int i=0; i<n; i++){
            int waterlevel = Math.min(leftheight[i],rightheight[i]);

            trapedwater += waterlevel - barheight[i];

        }

        return trapedwater;
    }

    public static void main(String args[]){

        int[] array = {4,2,0,6,3,2,5};

        System.out.println(trapedRainWater(array ));

    }
}

package day11;

public class SingleNumber3 {
	 public int[] singleNumber(int[] nums) {
	        int xoreResult=0;
	        int firstrightSetbit=0;
	        int oneSet=0;
	        int twoSet=0;
	        for(int i=0;i<nums.length;i++){
	            xoreResult=xoreResult^nums[i];
	        }
	        while (xoreResult != 0) {
	            if ((xoreResult & 1) == 1) {
	                break;
	            }
	            firstrightSetbit++;
	            xoreResult = xoreResult >>> 1;
	        }
	        for(int i=0;i<nums.length;i++){
	            if(((nums[i]>>firstrightSetbit)&1)==1){
	                oneSet=oneSet^nums[i];
	            }
	            else
	            twoSet=twoSet^nums[i];

	        }
			return  new int[]{oneSet, twoSet};    
	    }
	 public static void main(String[] args) {
		 SingleNumber3 solution = new SingleNumber3();

		    int[] nums = {1, 2, 1, 3, 2, 5};

		    int[] result = solution.singleNumber(nums);

		    System.out.println("Single numbers: "
		            + result[0] + ", " + result[1]);
		}

}



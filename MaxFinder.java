public class MaxFinder {

    public static void main(String[] args) {
        int[] numbers = {45, 12, 89, 6, 23, 99, 34};
        int max = Integer.MIN_VALUE;

        System.out.println("Finding the maximum number with a loop...");

        // --- START OF BLOCK TO REPLACE ---
//        for (int number : numbers) {
//            if (number > max) {
//                max = number;
//            }
//        }
        // --- END OF BLOCK TO REPLACE ---
        max=findMaxRecursive(numbers,0);
        System.out.println("The maximum number is: " + max);
    }
    // TODO: Create a public static int findMaxRecursive(int[] nums, int index) function here.
    public static int findMaxRecursive(int[] nums, int index){
        if (index == nums.length - 1) {
            return nums[nums.length - 1];
        }
        int restMax =findMaxRecursive(nums, index + 1);
        return Math.max(nums[index],restMax);
    }
}

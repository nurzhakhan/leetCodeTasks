class Task {
    public static void main(String[] args) {
        int[] nums = new int[7];

        nums = new int[] { 3, 2, 2, 3 };

        int val = 3;

        int k = 0;

        int index = 0;

        for (int num : nums) {
            if (num != val) {
                nums[index++] = num;

                k++;
            }
        }

        while (index < nums.length) {
            nums[index++] = val;
        }

        System.out.printf("k: %d, nums: %s", k, java.util.Arrays.toString(nums));

    }
}
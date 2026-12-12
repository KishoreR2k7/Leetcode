class Solution {
    public long maxProduct(int[] nums) {
        long a = (long) Math.pow(10, 5), max = Long.MIN_VALUE, product = 1;
        int count = 0;
        int m1 = 0, m2 = 0, m3 = 0;
        for (int num : nums) {
            if (Math.abs(num) >= Math.abs(m1)) {
                m3 = m2; m2 = m1; m1 = num;
            } else if (Math.abs(num) >= Math.abs(m2)) {
                m3 = m2; m2 = num;
            } else if (Math.abs(num) >= Math.abs(m3)) {
                m3 = num;
            }
        }
        int[] top3 = {m1, m2, m3};

        // Your exact code running on those 3 numbers
        for (int num : top3) {
            if (num == 0) {
                count++;
            } else {
                product *= (long) num;
            }
            if (count > 1) {
                return 0;
            }
        }
        for (int num : top3) {
            long curr = 0;
            if (num != 0) {
                if (count == 1) {
                    curr = 0;
                } else {
                    curr = product / (long) num;
                }
            } else {
                curr = product;
            }
            if (curr > 0) {
                max = Math.max(max, (curr * a));
            } else {
                max = Math.max(max, -(curr * a));
            }
        }
        return max;
    }
}
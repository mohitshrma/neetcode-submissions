class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if(nums1.length > nums2.length)
        {
            return findMedianSortedArrays(nums2,nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;

        while(low <= high)
        {
            int partitionA = low + (high - low)/2;
            int partitionB = (m+n+1)/2 - partitionA;

            int l1 = (partitionA == 0)? Integer.MIN_VALUE : nums1[partitionA - 1];
            int r1 = (partitionA == m)? Integer.MAX_VALUE : nums1[partitionA];
            int l2 = (partitionB == 0)? Integer.MIN_VALUE : nums2[partitionB - 1];
            int r2 = (partitionB == n)? Integer.MAX_VALUE : nums2[partitionB];

            if(l1 <= r2 && l2 <= r1)
            {
                if((m+n) % 2 == 0)
                {
                    int leftMax = Math.max(l1,l2);
                    int rightMin = Math.min(r1,r2);

                    return (leftMax+rightMin)/2.0;
                }
                return Math.max(l1,l2);
            }
            else if(l1 > r2)
            {
                high = partitionA - 1;
            }
            else
            {
                low = partitionA + 1;
            }
        }
        return 0;
    }
}

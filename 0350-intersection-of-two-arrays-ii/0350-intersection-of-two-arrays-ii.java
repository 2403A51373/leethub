class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> ab = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        if (nums1.length > nums2.length) {
            for (int num : nums1) {    ab.add(num);    }
            for (int num : nums2) {
                if (ab.contains(num)) {
                    ans.add(num);
                    ab.remove(Integer.valueOf(num));
                }
            }
        }
        else {
            for (int num : nums2) {    ab.add(num);    }
            for (int num : nums1) {
                if (ab.contains(num)) {
                    ans.add(num);
                    ab.remove(Integer.valueOf(num));
                }
            }
        }
        int[] result = new int[ans.size()];
        for (int i = 0; i < ans.size(); i++) {    result[i] = ans.get(i);    }
        return result;
    }
}

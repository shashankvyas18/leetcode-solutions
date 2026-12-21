// Last updated: 21/12/2026, 14:09:44
class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> result = new ArrayList<>();

        Set<Integer> set1 = Arrays.stream(nums1).boxed().collect(Collectors.toSet());
        Set<Integer> set2 = Arrays.stream(nums2).boxed().collect(Collectors.toSet());

        set1.removeIf(e -> set2.contains(e));

        Set<Integer> set3 = Arrays.stream(nums1).boxed().collect(Collectors.toSet());
        set2.removeIf(e -> set3.contains(e));
        
        List<Integer> list = new ArrayList<>();

        list.addAll(set1);
        result.add(list);
        list = new ArrayList<>();
        list.addAll(set2);
        result.add(list);

        return result;
    }

    private boolean contains(int[] array, int key){
        return Arrays.stream(array).anyMatch(p -> p==key);
    }
}
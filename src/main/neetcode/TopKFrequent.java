package neetcode;

public class TopKFrequent {

    public static void main(String[] args) {
        TopKFrequent topKFrequent = new TopKFrequent();
        int[] nums = {1,1,1,2,2,3};
        int k = 2;
        int[] result = topKFrequent.topKFrequent(nums, k);
        System.out.println(java.util.Arrays.toString(result)); // Output: [1, 2]
    }

    int[] topKFrequent(int[] nums, int k) {
        java.util.Map<Integer, Integer> countMap = new java.util.HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        java.util.PriorityQueue<java.util.Map.Entry<Integer, Integer>> minHeap =
                new java.util.PriorityQueue<>(
                        (a, b) -> Integer.compare(a.getValue(), b.getValue())
                );

        for (java.util.Map.Entry<Integer, Integer> entry : countMap.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        System.out.println(" MinHeap "+minHeap);
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll().getKey();
        }
        return result;
    }
}

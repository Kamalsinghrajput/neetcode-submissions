class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap();
        List<Integer>[] freq = new List[nums.length + 1];

        for (int i = 0; i < freq.length; i++) {
            freq[i] = new ArrayList<>();
        }

        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        for (int key : count.keySet()) {
            int frequency = count.get(key);
            freq[frequency].add(key);
        }

        int[] res = new int[k];
        int index=0;
        for(int i = freq.length-1; i>0; i--){
            for(int n : freq[i]){
                res[index] = n;
                index++;
                if(index ==k){
                    return res;
                }
            }
        }
        return  res;
    }
}

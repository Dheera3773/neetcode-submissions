class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer, Integer> freq = new HashMap<Integer, Integer>();
       List<Integer> list = new ArrayList<Integer>();
       for(int i: nums){
            if(!freq.containsKey(i)){
                freq.put(i,1);
            } else{
                freq.put(i,freq.get(i)+1);
            }
       }
        for (Map.Entry<Integer, Integer> f : freq.entrySet()) {
            list.add(f.getKey());
        }

        Collections.sort(list, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                return freq.get(b) - freq.get(a);
            }
        });

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}

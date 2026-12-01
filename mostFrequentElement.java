class Solution {
    public int mostFrequentElement(int[] nums) {
        Map<Integer, Integer> map = new TreeMap<>();
        for(int val : nums){
            map.put(val, map.getOrDefault(val, 0) +1);
        }
        int highestKey = -1;
        int element = -1;
        for(var entry : map.entrySet()){
            if(entry.getValue() > highestKey){
                highestKey = entry.getValue();
                element = entry.getKey();
            }
        }
        // System.out.println(map.get(highestKey));
        return element;
    }
}


//https://takeuforward.org/practice/dsa/highest-occurring-element-in-an-array

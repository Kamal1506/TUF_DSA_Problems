class Solution {
    public ArrayList<ArrayList<Integer>> countFreq(int[] arr) {
        // code here
        ArrayList<ArrayList<Integer>> resList = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        
            for(int num : arr){
                    map.put(num, map.getOrDefault(num, 0)+1);
                }

            for(var entry : map.entrySet()){
                ArrayList<Integer> tempList = new ArrayList<>();
                tempList.add(entry.getKey());
                tempList.add(entry.getValue());
                resList.add(tempList);
            }
            return resList;
    }
}
// https://takeuforward.org/practice/dsa/counting-frequencies-of-array-elements

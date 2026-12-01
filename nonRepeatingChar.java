class Solution {
    public String findNonRepeatingCharacters(String s) {
        // Your code goes here
        HashMap<Character, Integer> map = new LinkedHashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) +1);
        }

        StringBuilder sb = new StringBuilder();
        for(var entry : map.entrySet()){
            if(entry.getValue() == 1){
                sb.append(entry.getKey()+",");
            }
        }
        return sb.length() == 0 ? "" : sb.substring(0, sb.length()-1);
    }
}

// https://takeuforward.org/practice/dsa/find-non-repeating-characters-in-a-string?sidebar=0

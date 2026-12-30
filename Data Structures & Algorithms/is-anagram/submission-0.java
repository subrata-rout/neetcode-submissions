class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> map = new HashMap<>();

        //for string s, increment count
        for(char c :s.toCharArray()){
            map.put(c, map.getOrDefault(c,0)+1);
        }
        //for string t, decrement count
        for(char c:t.toCharArray()){
            map.put(c,map.getOrDefault(c,0)-1);
        }

        for(int val :map.values()){
            if(val !=0) return false;
        }
        return true;

    }
}

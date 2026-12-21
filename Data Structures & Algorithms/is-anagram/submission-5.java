class Solution {
    public boolean isAnagram(String s, String t) {
        // If length is different then its not
        if (s.length() != t.length()){
            return false;
        }

        // What we can do is we can store a map of each letter to occurences first
        Map<Character, Integer> letterMap = new HashMap<>();

        for (var c : s.toCharArray()){
            if (letterMap.containsKey(c)){
                letterMap.put(c, letterMap.get(c)+1);
            } else {
                letterMap.put(c, 1);
            }
        }

        // then we loop on the other string and see if the map gets to -1 anywhere or if there anything that is not contained
        for (var c: t.toCharArray()){
            if (!letterMap.containsKey(c)){
                return false;
            }

            Integer newValue = letterMap.get(c) - 1;
            if (newValue < 0){
                return false;
            }

            letterMap.put(c, newValue);
        }



        return true;
    }
}

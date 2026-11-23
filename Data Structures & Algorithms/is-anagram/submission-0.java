class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        Map<Character,Integer> map = new HashMap<>();

        for(int i =0; i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)-1);
        }

        for(Character i:map.keySet()){
            System.out.println(i+" "+map.get(i));
            if(map.get(i)!=0){
                return false;
            }
        }
        return true;
    }
}

class Solution {

    public String sort(String s){

        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList();
        Map<String,List<String>>map = new HashMap();

        for(int i=0; i<strs.length;i++){
            String sorted = sort(strs[i]);
            
            if(map.containsKey(sorted)){
                map.get(sorted).add(strs[i]);
            }
            else{
                List<String> sub =new ArrayList<>();
                sub.add(strs[i]);
                map.put(sorted,sub);
            }
        }

        for(String s:map.keySet()){
            ans.add(map.get(s));
        }

        return ans;
    }
}

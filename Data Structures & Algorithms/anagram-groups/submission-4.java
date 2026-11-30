class Solution {

    public String sort(String s){

        // char[] c = s.toCharArray();
        int  integer[] = new int[26];
        
        for(int i=0;i<s.length();i++){
            int normalized = (int)(s.charAt(i))%26;
            integer[normalized]+=1;
        }
        return new String(Arrays.toString(integer));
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

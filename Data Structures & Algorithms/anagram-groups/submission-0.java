class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map= new HashMap<>();
        for(String s : strs){
            char[] chars=s.toCharArray();
            Arrays.sort(chars);
            String key=new String(chars);
            ArrayList<String> list = new ArrayList<>();
            if(!map.containsKey(key)){
                map.put(key,list);
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
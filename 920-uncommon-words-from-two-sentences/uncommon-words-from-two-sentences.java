class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String,Integer> map=new HashMap<>();
        String[] str1=s1.split(" ");
        String[] str2=s2.split(" ");
        for(String s:str1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:str2){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        List<String> list=new ArrayList<>();
        for(String key:map.keySet()){
            if(map.get(key)==1) list.add(key);
        }
        String[] res=new String[list.size()];
        list.toArray(res);
        return res;
    }
}
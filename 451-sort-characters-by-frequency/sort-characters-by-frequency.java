class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        List<Character>[] buckets=new List[s.length()+1];
        for(char ch:map.keySet()){
            int val=map.get(ch);
            if(buckets[val]==null){
                buckets[val]=new ArrayList<>();
            }
            buckets[val].add(ch);
        }
        StringBuilder sb=new StringBuilder();
        for(int i=buckets.length-1;i>=1;i--){
            if(buckets[i]!=null){
                for(char ch:buckets[i]){
                    for(int j=0;j<i;j++){
                        sb.append(ch);
                    }
                }
            }
        }
        return sb.toString();
    }
}
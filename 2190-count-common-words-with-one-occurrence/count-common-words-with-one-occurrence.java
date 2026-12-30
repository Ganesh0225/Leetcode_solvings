class Solution {
    public int countWords(String[] words1, String[] words2) {
        // Map<String,Integer> map1=new HashMap<>();
        // Map<String,Integer> map2=new HashMap<>();
        // for(String s:words1){
        //     map1.put(s,map1.getOrDefault(s,0)+1);
        // }
        // for(String s:words2){
        //     map2.put(s,map2.getOrDefault(s,0)+1);
        // }
        // int count=0;
        // for(String s:words1){
        //     if(map1.containsKey(s) && map2.containsKey(s)){
        //         if(map1.get(s)==1 && map2.get(s)==1) count++;
        //     }
        // }
        // return count;

        Map<String,Integer> map=new HashMap<>();
        for(String s:words1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:words2){
            if(map.containsKey(s) && map.get(s)<=1){
                map.put(s,map.get(s)-1);
            }
        }
        int count=0;
        for(int value:map.values()){
            if(value==0) count++;
        }
        return count;
    }
}
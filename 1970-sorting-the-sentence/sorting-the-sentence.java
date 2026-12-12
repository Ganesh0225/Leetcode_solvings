class Solution {
    public String sortSentence(String s) {
        String[] sentence=s.split(" ");
        String[] arr=new String[sentence.length];
        for(String str:sentence){
            int place=str.charAt(str.length()-1)-'0';
            arr[place-1]=str.substring(0,str.length()-1);
        }
        return String.join(" ",arr);
        // StringBuilder sb=new StringBuilder();
        // for(String str:arr){
        //     sb.append(str);
        //     sb.append(" ");
        // }
        // return sb.toString().trim();
    }
}
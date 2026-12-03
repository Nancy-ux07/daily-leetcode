class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb= new StringBuilder();
        sb.append(strs[0]);
        for(int i=1;i<strs.length;i++){
            while(!strs[i].startsWith(sb.toString())){
                sb.deleteCharAt(sb.length()-1);
            }
        }
        return sb.toString();




    }
}
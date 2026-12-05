class Solution {
    public String resultingString(String s) {
        int i = 0;
        StringBuilder sb = new StringBuilder(s);


        while(i<sb.length() - 1){
            int diff = Math.abs(sb.charAt(i) - sb.charAt(i+1));
            if(diff == 1 || diff == 25){
                sb.delete(i, i+2);
                i = Math.max(0, i-1);
                continue;
            }
            i++;
        }

        return sb.toString();
    }
}
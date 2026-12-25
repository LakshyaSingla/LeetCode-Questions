class Solution {
    public String minWindow(String s, String t) {
        int s1 = s.length(), s2 = t.length();
        int[] hash = new int[256];
        for(char c : t.toCharArray()){
            hash[c]++;
        }
        int l = 0, r= 0, sIndex = -1, min = Integer.MAX_VALUE, count = 0;
        while(r < s1){
            
            if(hash[s.charAt(r)] > 0){
                count++;
            }
            hash[s.charAt(r)]--;
            while(count == s2){
                if(r - l + 1 < min){
                    min = r- l + 1;
                    sIndex = l;
                }
                hash[s.charAt(l)]++;
                if(hash[s.charAt(l)] > 0){
                    count--;
                }
                l++;
            }
            r++;

        }
        return (sIndex == -1) ? "" : s.substring(sIndex, sIndex + min);
    }
}
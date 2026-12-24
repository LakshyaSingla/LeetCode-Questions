class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int g1 = g.length;
        int s1 = s.length;
        int l = 0, r = 0;
        while(l < g1 && r < s1){
            if(g[l] <= s[r]){
                l++;
            }

            r++;
        }
        return l ;
    }
}
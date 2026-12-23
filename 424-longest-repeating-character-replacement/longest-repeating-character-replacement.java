class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character,Integer>map = new HashMap<>();
        int n = s.length();
        int low = 0;
        int max_freq = 0;
        int res = -1;

        for(int high=0; high<n; high++){
            char ch = s.charAt(high);
            map.put(ch,map.getOrDefault(ch,0)+1);
            max_freq = Math.max(max_freq,map.get(ch));

            while(((high-low+1) - max_freq) > k){
                char lc = s.charAt(low);
                map.put(lc,map.get(lc)-1);
                low++;
                max_freq = Math.max(max_freq,map.get(lc));
            }

            res = Math.max(res,high-low+1);
        }

        return res;
        
    }
}
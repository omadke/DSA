class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> list = new ArrayList<>();
        HashMap<Character,Integer>map = new HashMap<>();
        int count = 0;


        for(int i=0; i<p.length(); i++){
            char ch = p.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
            count++;
        }

        if (s.length() < p.length()){
            return list;
        }

        for(int j=0; j<p.length(); j++){
            char c = s.charAt(j);
            if(map.containsKey(c)){
                map.put(c,map.get(c)-1);
                if(map.get(c)>=0){
                    count--;
                }
            }
        }

        int low = 0;
        int high = p.length()-1;
        int n = s.length();

        while(high<n){
            if(count==0){
                list.add(low);
            }

            if(high==n-1){
                break;
            }

            high++;
            low++;

            char hc = s.charAt(high);
            if(map.containsKey(hc)){
                map.put(hc,map.get(hc)-1);
                if(map.get(hc)>=0){
                    count--;
                }
                
            }

            char lc = s.charAt(low-1);
            if(map.containsKey(lc)){
                map.put(lc, map.getOrDefault(lc,0)+1);
                if(map.get(lc)>0){
                    count++;
                }
            }
        }

        return list;
        
    }
}
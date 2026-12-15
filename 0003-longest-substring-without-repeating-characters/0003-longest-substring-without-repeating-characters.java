class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int maxLen = 0;
        int start=0;
        for(int i=0;i<s.length();i++){
            if(!hm.containsKey(s.charAt(i))){
                hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
                maxLen=Math.max(maxLen,i-start+1);
            }
            else{
                while(hm.containsKey(s.charAt(i))){
                    if(hm.containsKey(s.charAt(start))) hm.put(s.charAt(start),hm.get(s.charAt(start))-1);
                    if(hm.containsKey(s.charAt(start)) && hm.get(s.charAt(start))==0){
                        hm.remove(s.charAt(start));
                    }
                    start++;
                }
                hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
            }

        }
        // for(int i=0;i<s.length();i++){
        //     HashSet<Character> hs = new HashSet<>();
        //     for(int j=i;j<s.length();j++){
        //         if(!hs.contains(s.charAt(j))){
        //             hs.add(s.charAt(j));
        //         }
        //         else{
        //             maxLen = Math.max(maxLen , hs.size());
        //             break;
        //         }
        //     }
        
        return maxLen;
    }
}
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n1 = p.length(),n2 = s.length();
        if(n1 > n2) return res;

        int[] count1 = new int[26];
        int[] count2 = new int[26];

        for(int i = 0; i < n1;i++){
            count1[p.charAt(i) - 'a']++;
            count2[s.charAt(i) - 'a']++;
        }

        if(Arrays.equals(count1, count2)) 
            res.add(0);

        for(int i = n1;i < n2;i++){
            count2[s.charAt(i) - 'a']++;
            count2[s.charAt(i - n1) - 'a']--;
            if(Arrays.equals(count1, count2)){
                res.add(i - n1 + 1);
            }
        }

        return res;
    }
}

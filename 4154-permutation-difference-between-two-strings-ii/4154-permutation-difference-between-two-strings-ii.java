class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer>[] x=new ArrayList[26];
        List<Integer>[] y=new ArrayList[26];
        long ans=0;

        for(int i=0;i<26;i++){
            x[i]=new ArrayList<>();
            y[i]=new ArrayList<>();
        }

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            x[ch-'a'].add(i);
        }
        for(int i=0;i<t.length();i++){
            char ch=t.charAt(i);
            y[ch-'a'].add(i);
        }
        
        int[] count=new int[26];
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'a';
            ans+=Math.abs(i-y[ch].get(count[ch]));
            count[ch]++;
        }
        
    return ans; 
    }
}
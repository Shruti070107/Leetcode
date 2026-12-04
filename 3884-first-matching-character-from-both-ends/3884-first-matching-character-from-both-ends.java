class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
      for(int i=0;i<n;i++){
        char ch=s.charAt(i);
        char nch=s.charAt(n-i-1);
        if(ch== nch){
            return i;
        }
      }  
    return -1;
    }
}
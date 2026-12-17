class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        int first=-1,second=-1;
        int c=0;

        for(int i = 0;i <s1.length();i++){
            if(s1.charAt(i) != s2.charAt(i)){
                c++;

                if(c== 1) {
                    first = i;
                }
                else if(c==2){
                    second = i;
                } 
                else{
                    return false;
                }
            }
        }

        if(c== 0){
            return true;
        }

        return c==2 && s1.charAt(first) == s2.charAt(second) &&
               s1.charAt(second) == s2.charAt(first);
    }
}
class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int rem=x;
        while(t >0 && rem <100){
            if(rem<70){
                if(t <fastRate){
                    break;
                }
                t=t-fastRate;
            }else {
                 if(t <slowRate){
                     break;
                 } 
                t=t-slowRate;
            }
            rem++;
        }
        return rem;
    }
}
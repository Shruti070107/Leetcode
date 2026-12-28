class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
           int v=lights[i];
           if(v!=0){
            int l=Math.max(0,i-v);
            int r=Math.min(n-1,i+v);
            arr[l]++;
            if(r+1<n){
                arr[r+1]--;
            }
        }
    }

        int sum=0;
        int ans=0;
        int cnt=0;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==0){
                cnt++;
            }else{
                ans+=(cnt+2)/3;
                cnt=0;
            }
        }

        ans+=(cnt+2)/3;
        return ans;
    }
}
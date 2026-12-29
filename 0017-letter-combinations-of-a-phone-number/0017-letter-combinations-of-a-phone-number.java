class Solution {

    List<String> ans=new ArrayList<>();
    String arr[]={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    
    public List<String> letterCombinations(String digits) {  
        if(digits.length()==0){
            return ans;
        }
        
        comb(digits,0,"");
        return ans;
    }

    public void comb(String digits,int ind,String s){
       if(ind==digits.length()){
            ans.add(s);
            return;
        }

        String letters=arr[digits.charAt(ind)-'0'];
        for(int i=0;i<letters.length();i++){
            char ch=letters.charAt(i);
            comb(digits,ind+1,s+ch);
        }
    }
}
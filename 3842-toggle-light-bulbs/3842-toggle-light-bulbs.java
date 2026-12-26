class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        if(bulbs.size()==0 || bulbs.size()==1){
            return bulbs;
        }
        
        int i=0;
        int j=1;
        while(j<bulbs.size()){
            if(bulbs.get(i)==bulbs.get(j)){
                bulbs.remove(i);
                bulbs.remove(i);
            }
            else{
                i++;
                j++;
            }
        }
        return bulbs;
    }
}


// List <Integer> list=new ArrayList<>();

        // for(int i=0;i<bulbs.size();i++){
        //     int c=bulbs.get(i);
        //     if(list.contains(c)){
        //         list.remove(Integer.valueOf(c));   
        //     }
        //     else{
        //         list.add(c);
        //     }
        // }

        // Collections.sort(list);
        // return list;

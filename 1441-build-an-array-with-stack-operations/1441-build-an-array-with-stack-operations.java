

class Solution {
    public List<String> buildArray(int[] target, int n) {
        int j=0;
        List<String>l=new ArrayList<>();
        
        int k=target[target.length-1];
        for(int i=1;i<=k;i++){
            if(target[j]==i){
                l.add("Push");j++;
            }else{
                l.add("Push");
                l.add("Pop");
            }
            
        }
        return l;
    }
}
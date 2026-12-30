class Solution {
    public ArrayList<String> binstr(int n) {
        ArrayList<String> res=new ArrayList<>();
        
        bt(n,"",res);
        return res;
        
    }
    void bt(int n,String str,ArrayList<String> res){
        if(str.length()==n){
            res.add(str);
            return;
        }
        bt(n,str+"0",res);
        
        bt(n,str+"1",res);
    }
}

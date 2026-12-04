class Solution {
    public int calPoints(String[] op) {
        Stack<Integer> st=new Stack<>();
        int totals=0;
        for(int i=0;i<op.length;i++){
            String s=op[i];
            if(s.equals("+")){
        int v1=st.pop();
        int v2=st.pop();
        int newk=v1+v2;
        st.push(v2);
        st.push(v1);
        st.push(newk);
            }
            else if(s.equals("D")){
                int pre=st.pop();
                st.push(pre);
                st.push(2*pre);
            }
            else if(s.equals("C")){
                st.pop();

            }else{
                st.push(Integer.parseInt(s));
            }
        }
        while(st.size()>0){
            totals+=st.pop();
        }
        return totals;
    }
}
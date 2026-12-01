class Solution {
    public String predictPartyVictory(String senate) {
        int n=senate.length();

        Queue<Integer> r=new LinkedList<>();
        Queue<Integer> d=new LinkedList<>();

        for(int i=0;i<senate.length();i++){
            if(senate.charAt(i)=='R')r.add(i);
            else d.add(i);
        }
        while(!r.isEmpty() && !d.isEmpty()){
            int r1=r.poll();
            int d1=d.poll();

            if(r1<d1)r.add(r1+n);
            else d.add(d1+n);
        }
        return r.isEmpty()?"Dire":"Radiant";
    }
}
class RecentCounter {
    Queue<Integer> st;
    public RecentCounter() {
        st=new LinkedList<>();
    }
    
    public int ping(int t) {
        while(!st.isEmpty() && st.peek()<t-3000){
            st.poll();
        }
        st.add(t);
        return st.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
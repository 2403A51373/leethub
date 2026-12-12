class Solution {
    void nse( int arr [] , int  a []){
        Stack<Integer> st = new Stack<>();
        int id = arr.length - 1;
        for(int i = arr.length - 1; i >= 0 ; i--){
            while(!st.isEmpty() && (arr[i] <= arr[st.peek()]) ){
                st.pop();
            }
            if(st.isEmpty()){ a[id] = arr.length;}
            else{ a[id] = st.peek(); }
            id--;
            st.push(i);
        }
    }
    void pse( int arr [] , int  a []){
        Stack<Integer> st = new Stack<>();
        int id = 0 ;
        for(int i = 0; i< arr.length ; i++){
            while(!st.isEmpty() && (arr[i] <= arr[st.peek()]) ){
                st.pop();
            }
            if(st.isEmpty()){ a[id] = -1 ;}
            else{ a[id] = st.peek(); }
            id++;
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] arr) {
        int l = arr.length;
        int nse [] = new int [l];
        int pse [] = new int [l];
        nse(arr , nse);
        pse(arr , pse);
        int max = 0;
        for(int i = 0 ; i < l ; i++){
            int f = nse[i] - pse[i] - 1;
            max = Math.max( (arr[i]*f) , max);
        }
        return max;
    }
}
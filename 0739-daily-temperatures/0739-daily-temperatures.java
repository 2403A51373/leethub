class Solution {
    public int[] dailyTemperatures(int[] arr) {
        int [] a = new int[arr.length];
        Stack<Integer> st = new Stack<>();
        int id = arr.length-1;
        for(int i = arr.length-1 ; i >= 0 ; i--){
            while(!st.isEmpty() &&  (arr[i] >= arr[st.peek()]) ){
                st.pop();
            }
            if(st.isEmpty()){ a[id] = 0;}
            else{
                a[id] = st.peek() - i;
            }
            id--;
            st.push(i);
        }
        return a;
    }
}
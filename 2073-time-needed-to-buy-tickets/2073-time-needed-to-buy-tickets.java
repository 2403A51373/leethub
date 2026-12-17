class Solution {
    public int timeRequiredToBuy(int[] arr, int k) {
        Queue<Integer> q = new LinkedList<>();
        int t = 0;
        for(int i = 0 ; i < arr.length ; i ++){ q.add(i); }
        while(!q.isEmpty()){
            int id = q.poll();
            arr[id] = arr[id] - 1;
            if(arr[id] > 0){    q.add(id);  }
            t++;
            if(id == k && arr[id] == 0){return t;}
        }
        return t;
    }
}
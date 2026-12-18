class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        int i = 0;
        int j = 0; 
        int ans = passengers[0];
        int t = 0;
        while(i < buses.length){
            t = capacity;
            while(j < passengers.length && passengers[j]<= buses[i] && t > 0){
                t--;   
                j++;
            }
            i++;
        }
        if(t > 0){    ans = buses[buses.length-1];    }
        else{    ans = passengers[j-1]-1;    }
        HashSet<Integer> hs = new HashSet<>();
        for(int v : passengers){hs.add(v);}
        while(hs.contains(ans)){ans--;}
        return ans;
    }
}
class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);
        int s = 0;
        for(int i = 0 ; i < boxTypes.length ; i++){
            if(boxTypes[i][0] <= truckSize){
                s = s + boxTypes[i][1]*boxTypes[i][0];
                truckSize -= boxTypes[i][0];
            }
            else{
                s = s + truckSize * boxTypes[i][1];
                return s;
            }
        }
        return s;
    }
}
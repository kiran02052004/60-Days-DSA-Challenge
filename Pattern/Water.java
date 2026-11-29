package Pattern;

public class Water {
    public static int canCompleteCircuit(int[] water, int[] cost) {
        int totalWater = 0;
        int totalCost = 0;
        int currentWater = 0;
        int startIndex = 0;

        for (int i = 0; i < water.length; i++) {
            totalWater += water[i];
            totalCost += cost[i];
            currentWater += water[i] - cost[i];

            if (currentWater < 0) {
                startIndex = i + 1;
                currentWater = 0;
            }
        }

        if (totalWater < totalCost){
            return -1;
        }
        return startIndex;
    }
    public static void main(String[] args) {
        int[] water = {1,2,3,4,5};
        int[] cost = {3,4,5,1,2};
        System.out.println(canCompleteCircuit(water,cost));
    }
}
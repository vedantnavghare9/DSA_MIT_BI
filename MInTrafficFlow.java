import java.util.HashMap;

public class MInTrafficFlow {
    public static void main(String[] args) {
        int[] arr = {-2,1,-3,4,-1,2,1,-5,4};
        int k = 6;

        HashMap<Integer,Integer> map = new HashMap<>();

        int sum = 0;
        int minLen = Integer.MAX_VALUE;

        map.put(0,-1);

        for(int i=0;i<arr.length;i++){

            sum += arr[i];

            if(map.containsKey(sum-k)){
                minLen = Math.min(minLen,
                                  i-map.get(sum-k));
            }

            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        System.out.println(minLen);
    }
}

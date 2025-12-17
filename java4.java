import java.util.HashMap;
import java.util.Map;

public class java4 {
    public static void main(String[] args) {
        int[] arr = {1,2,8,9,12,46,76,82,15,20,30};
        countMultiples(arr);
        System.out.println(countMultiples(arr));
    }

    static Map countMultiples(int[] arr){
        Map <Integer,Integer> dict = new HashMap<>();
        for(int i=1;i<=9 ;i++){
            dict.put(i,0);
            for(int j=0;j< arr.length;j++){
                if(arr[j] % i == 0){
                    dict.replace(i,dict.get(i)+1);
                }
            }
        }

        return dict;
    }
}

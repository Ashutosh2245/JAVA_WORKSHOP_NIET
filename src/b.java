import java.util.*;
public class b {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        ArrayList<Integer> ans = new ArrayList<>();
        for(int num: arr){
            ans.add(num);
        }
        Collections.reverse(ans);
        System.out.println(ans);
        System.out.println(Arrays.toString(arr));
    }
}

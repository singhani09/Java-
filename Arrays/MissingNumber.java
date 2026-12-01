
import java.util.Set;
import java.util.TreeSet;

public class MissingNumber {

    public static void main(String[] args) {
        int [] arr = {1,5,11,14,25,28,35};
        Set<Integer> set = new TreeSet<>();
        for(int no : arr){
            set.add(no);
        }
        for (int i = arr[0]; i < arr[arr.length-1]; i++) {
            if(!set.contains(i)){
                System.out.print(i+ " ");
            }
            
        }
    }
}

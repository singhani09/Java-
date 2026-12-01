// class Maximum3{
//     public static void main(String[] args) {
//         int [] a = {3,2,4,7,9,11};
//         int fmax = Integer.MIN_VALUE,
//         smax = Integer.MIN_VALUE,
//         tmax = Integer.MIN_VALUE;
//         for(int x : a){
//             if(x > fmax){
//                 tmax = smax;
//                 smax = fmax;
//                 fmax = x;
//             }
//             else if(x> smax){
//                 tmax = smax;
//                 smax = x;
//             }
//             else if(x > tmax){
//                 tmax = x;
//             }

//         }
//         System.out.println("First max is " + " " + fmax);
//         System.out.println("Second  max is " + " " + smax);
//         System.out.println("Third max is " + " " + tmax);
//     }
// }

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Maximum3{
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList(Arrays.asList(1,4,6,8,9,9,5,11,1));
        int fmax = Integer.MIN_VALUE; int smax = Integer.MIN_VALUE;int tmax = Integer.MIN_VALUE;
        
        for(int num : l1){
            if(num > fmax){
                tmax = smax ;
                smax = fmax ;
                fmax = num;
            }
            else if(num>smax && fmax != num){
                tmax = smax ;
                smax = num;
            }
            else if(num>tmax && smax != num){
                tmax = num;
            }
        }
        System.out.print("fmax-->"+ fmax +" "+ "smax-->"+smax+" "+ "tmax-->"+ tmax);
        
        
    }
}
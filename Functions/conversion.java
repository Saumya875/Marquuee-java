//package Functions;

public class conversion {

    //DECIMAL TO BINARY
// public static int conversion1(int num){
//     int ans =0;
//     int update =1;
//     while(num>0){
//         int rem = num%2;
//         ans=ans+rem*update;
//         update*=10;
//         num/=2;
//     }
//     return ans;
// }
       
// public static void main(String[] args){
//     System.out.println("binarytodecimal");
//     System.out.println(conversion1(100));
// }
// }
public static int decimal(int num){
        int ans=0;
        int place = 1;
        while(num>0){
            int digit =num%10;
            ans=ans+digit*place;
            place=place*2;
            num/=10;
            
        }
        return ans;
}
public static void main(String[] args){
    System.out.println(decimal(1010)); 
}
}
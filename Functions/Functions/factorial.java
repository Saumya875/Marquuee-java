//static method and final method does not override
package Functions;
// import java.util.*;
public class factorial {
    public static int fact(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact *= i;
        }
        return fact;
    }
    public static int npr(int n1,int r){
        int fact_n = fact(n1);
        int fact_n_r = fact(n1 - r);
        return fact_n / fact_n_r;
    }
    public static int ncr(int n2,int r2){
        int fact_n = fact(n2);
        int fact_r = fact(r2);
        int fact_n_r = fact(n2 - r2);
        return fact_n / (fact_r * fact_n_r);
    }
    public static void main(String[] args){
        System.out.println(1);
        System.out.println(2);
    }
}

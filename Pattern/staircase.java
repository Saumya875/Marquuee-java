package Pattern;
import java.util.*;
public class staircase{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int staircase = 2;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=staircase ;j++){
                System.out.print( "* ");
            }
            System.out.println();

        if( i % 2==0){
           staircase +=2;

        }
    }
}
}
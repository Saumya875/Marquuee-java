// access modifier return type function_name(list of parameters){
// body}
// return type;
//function is a block of code..reusable,modularity,easy to debug
//return type is data type of value which is returned by the function
//parameters are the values which are passed to the function when it is called
//non static uses object
//multiply is non static and uses object
//block level scope is var defined within a block of code(eg.if,for,while)is accessible within that block
//instance var defined non static 
import java.util.*;
public class main {
    public static void main(String[] args) {
        // for(int i=1;i<=1000;i++){
        //     if(i*i*i >= 20 && i*i*i <= 2000){
        //         System.out.println(i*i*i);  // Print the cube if it is between 20 and 2000
        //     }       }
        // System.out.println("Enter terms: ");
        // int terms = sc.nextInt();
        // int first = 0;
        // int second = 1;
        // for(int i=1;i<=terms;i++){
        //     System.out.println(first + "");
        //     int sum = first + second;
        //     first = second;
        //     second = sum;
        // }
        // 
        // int max=60;
        // int min=0;

        // }
        // for(int i =0;i<3;i++){
        // for(int j=0;j<3;j++){
        //     System.out.print(i+""+j+" ");
        //     }
        //     System.out.println();
        // }
        // for(int i=1;i<=4;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println(" ");
        // }
    //     for(int i=0;i<=5;i++){
    //         for(int j=0;j<=i;j++){
    
    //         System.out.print("*");
    //     }
    //     System.out.print(" ");
    // }
//     for(int i=0;i<=3;i++){
//         for(int j=0;j<=2;j++){
//             System.out.print("*");
//     }
//     System.out.println("*");
// }
// for(int i=1;i<=4;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print("*"+"");
//     }
//     System.out.println(" ");
// }
// for(int i=4;i>=1;i--){
//     for(int j=1;j<=i;j++){
//         System.out.print("*"+" ");
//     }
//     System.out.println("");
// }
// for(int i=0;i<=3;i++){
//     for(int j=0;j<=i;j++){
//         if((i+j)%2==0){
//             System.out.print(0);
//         }else{
//             System.out.print(1);
//         }
//     }
//     System.out.println();
// for(int i=1;i<=5;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print(i);
//     }
//     System.out.println();
// }
// class Binary{
//     public static boolean checknumber(int number){
//         if(number>=18){
//             return true;
//         }else{
//             return false;
        
//           }
// for(int i=5;i>=1;i--){
//     for(int j=1;j<=i;j++){
// System.out.print("*"+" ");
//          }
//          System.out.println();
// for(int i=1;i<=5;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print("* ");
//     }
//     System.out.println();
// }
// for(int i=5;i>=1;i--){
//     for(int j=1;j<=i;j++){
//         System.out.print("* ");
//     }
//     System.out.println();
// }
// int n=4;
// for(int i=0;i<n;i++){
//     for(int j=1;j<n-i;j++){
//         System.out.print(" ");
    
// }
// for(int j=1;j<=i;j++){
//     System.out.print("* ");
// }
// System.out.println();
//     }
// incorrect
// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=n-i;j++){
//         System.out.print("");
//     }
//     for(int j=1;j<=2*i;j++){
//         System.out.print("* ");
//     }
//     System.out.println();
// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i-1;j++){
//         System.out.print(" ");
//     }
//     for(int j=1;j<=2*(n-i)+1;j++){
//         System.out.print("$");
//     }
//     System.out.println();
// }
// int n=4;
// for(int i=1;i<=n;i++){
//     for(int j=0;j<=n-i;j++){
//         System.out.print((char)('A'+j));

//         }
//         System.out.println();
// }
 
//         System.out.println("Hollow Square:");
// int n = 5;

//         hollowSquare(n);
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n; j++) {

//                 if (i == 1 || i == n || j == 1 || j == n) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     int n=4;
//         for (int i = 1; i <= n; i++) {

//             // Spaces
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print(" ");
//             }

//             // Stars
//             for (int j = 1; j <= (2 * i - 1); j++) {

//                 if (j == 1 || j == (2 * i - 1) || i == n) {
//                     System.out.print("*");
//                 } else {
//                     System.out.print(" ");

//     }
// }
//         }
//     }
// }
// public class PatternPrograms {

//     // Hollow Square Pattern
//     static void hollowSquare(int n) {
//         System.out.println("Hollow Square:");

//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n; j++) {

//                 if (i == 1 || i == n || j == 1 || j == n) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }

//     // Hollow Pyramid Pattern
//     static void hollowPyramid(int n) {
//         System.out.println("\nHollow Pyramid:");

//         for (int i = 1; i <= n; i++) {

//             // Spaces
//             for (int j = 1; j <= n - i; j++) {
//                 System.out.print(" ");
//             }

//             // Stars
//             for (int j = 1; j <= (2 * i - 1); j++) {

//                 if (j == 1 || j == (2 * i - 1) || i == n) {
//                     System.out.print("*");
//                 } else {
//                     System.out.print(" ");
//                 }
//             }

//             System.out.println();
//         }
//     }

//     // Reverse Hollow Triangle Pattern
//     static void reverseHollowTriangle(int n) {
//         System.out.println("\nReverse Hollow Triangle:");

//         for (int i = n; i >= 1; i--) {

//             for (int j = 1; j <= i; j++) {

//                 if (i == n || j == 1 || j == i) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }
//     }

//     // Staircase Pattern
//     static void staircasePattern(int n) {
//         System.out.println("\nStaircase Pattern:");

//         for (int i = 1; i <= n; i++) {

//             for (int j = 1; j <= i; j++) {
//                 System.out.print("* ");
//             }

//             System.out.println();
//         }
//     }

//     public static void main(String[] args) {

//         int n = 5;

//         hollowSquare(n);
//         hollowPyramid(n);
//         reverseHollowTriangle(n);
//         staircasePattern(n);
//     }
// }
// int n=5;
// for(int i=0;i<n;i++){
//     for(int j=1;j<n-i;j++){
//         System.out.print(" ");
    
// }
// for(int j=1;j<=i;j++){
//     System.out.print("* ");
// }
// System.out.println();
//     }
// }
    // int n=5;
// for(int i=1;i<=n;i++){
//     for(int j=1;j<=i;j++){
//         System.out.print(" ");
    
// }
// for(int j=1;j<=n-i;j++){
//     System.out.print("* ");
// }
// System.out.println();
// int n=5;
// for(int i= 1;i<=n;i++){
//     for(int j=1;j<=n;j++){
//          if (i == 1 || i == n || j == 1 || j == n) {
//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//             }
//     }
// }
int n=5;
// for (int i= 1; i<=n; i++) {
//     for(int j=1;j<=n-i;j++){
//         System.out.print(" ");
//     }
//     for (int j= 1; j<= i; j++) {
//       if (i == n || j == 1 || j == i) {
//         System.out.print("* ");
//             } else {
//                 System.out.print("  ");
//                 }
//             }

//             System.out.println();
//         }
for (int i = 1; i <= n; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            for(int j=1;j<=n-i;j++){
                if(j==1 || j==n || i%2==0){
                    System.out.print("* ");
                }else{
                 System.out.print(" ");
                }    
}
System.out.println();
    }
    }
}


        
    

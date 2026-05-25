package Functions;

public class countdigit{
public static int count(int num){
        int count = 0;
    
        while(num > 0){
            int digit = num % 10;
            num /= 10;
            count++;
        }
        return count;
    } 
    public static void main(String[] args){
        System.out.println("Count Digit: ");
        System.out.println(12);
    }

}

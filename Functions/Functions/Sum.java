package Functions;

public class Sum {
        public static int add(int start,int end){
            int sum =0;
            for (int i=start;i<=end;i++){
                if(i%2==0){
                    sum+=i;
                }

            }
    
        return sum;
    }
    public static void main(String[] args){
        System.out.println("Sum of Even number: ");
        System.out.println(add(1,10));
        
    }


}


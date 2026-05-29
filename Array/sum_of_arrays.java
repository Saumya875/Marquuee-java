
    import java.util.*;

public class sum_of_arrays {
  static int[] calSum(int a[], int b[], int n, int m) {

      int size = Math.max(n, m);
      
      
      int[] temp = new int[size + 1];
      
      
      int i = n - 1;
      int j = m - 1;
      int k = size; 
      
      int carry = 0;
     
      while (i >= 0 || j >= 0 || carry > 0){
          
          int x = (i >= 0) ? a[i] : 0; 
          int y = (j >= 0) ? b[j] : 0; 
          
         
          int sum = x + y + carry;
          
    
          temp[k] = sum % 10;
          
        
          carry = sum / 10;
          
          i--;
          j--;
          k--;
      }
      
      
      if(temp[0] == 0){
          
          int[] ans = new int[size];
          for(int p = 0; p < size; p++){
              ans[p] = temp[p + 1];
          }
          return ans;
      }
      
      
      return temp;
  }

  
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    
    int n1 = sc.nextInt();
    int[] arr1 = new int[n1];
    for (int i = 0; i < n1; i++) arr1[i] = sc.nextInt();


    int n2 = sc.nextInt();
    int[] arr2 = new int[n2];
    for (int i = 0; i < n2; i++) arr2[i] = sc.nextInt();
    sc.close();

    
    int[] res = calSum(arr1, arr2, n1, n2);
    for (int i : res) System.out.println(i);
  }
}


import java.util.*;
public class pattern17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the no of rows : ");
        n = scanner.nextInt();
        int start = 1;
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print("  ");
            }
            //number
            for(int j=0;j<2*i+1;j++){
                if(j%2 == 0){
                start = 1;
            }else{
                start = 0;
            }
                System.out.print(start+" ");
                start = 1-start;
            }
            //space
             for(int j=0;j<n-i-1;j++){
                System.out.print("  ");
            }
            System.out.println();
        }
        scanner.close();
    }
    
}
/* OUTPUT

Enter the no of rows : 
5
        1         
      1 0 1       
    1 0 1 0 1     
  1 0 1 0 1 0 1   
1 0 1 0 1 0 1 0 1 




*/
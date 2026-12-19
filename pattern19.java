import java.util.*;
public class pattern19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int n = scanner.nextInt();
        System.out.println("Diamond Shape Pattern:-");
        	      //top half
        for(int i=0;i<n;i++){
            //space
            for(int j=n-i;j>0;j--){
                System.out.print(" ");
            }
            //star
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            //space
            for(int j=n-i;j>0;j--){
                System.out.print(" ");
            }
            System.out.println();
        }
        //bottom half
        
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<=i;j++){
                System.out.print(" ");
            }
            //star
            for(int j=n-i;j>0;j--){
                System.out.print("* ");
            }
            //space
              for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
        scanner.close();
    }
}
/*  OUTPUT

Enter the number of rows : 
5
Diamond Shape Pattern:-
     *      
    * *     
   * * *    
  * * * *   
 * * * * *  
 * * * * * 
  * * * *  
   * * *   
    * *    
     *     
 




*/
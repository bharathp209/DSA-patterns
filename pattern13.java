import java.util.*;
public class pattern13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n ;
        System.out.println("Enter the row size: ");
        n = scanner.nextInt();
        System.out.println("Dimond Pattern:-");
        //top half
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            //space
             for(int j=n-i-1;j>1;j--){
                System.out.print(" ");
            }
            System.out.println();
        }
        // bottom half
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            //star
            for(int j=0;j<n-i;j++){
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

/* OUTPUT

Enter the row size: 
5
Dimond Pattern:-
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

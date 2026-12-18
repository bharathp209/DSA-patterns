import java.util.*;
public class pattern24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int n = scanner.nextInt();
        System.out.println("Hollow Diamond pattern :-");
        //top
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<=i;j++){
                if(j==0||i==0||j==i){
                System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            //space
            for(int j=n-i-1;j>0;j--){
                System.out.print("  ");
            }
            System.out.println();
        }
        //bottom
        for(int i=1;i<n;i++){
            //space
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<n-i;j++){
                if(j==0||j==n-i-1){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            //space
            for(int j=i;j>0;j--){
                System.out.print(" ");
            }
            System.out.println();
        }
        scanner.close();
    }
    
}

/*OUTPUT


Enter the number of rows : 
5
Hollow Diamond pattern :-
    *         
   * *       
  *   *     
 *     *   
*       * 
 *     *  
  *   *   
   * *    
    *     

*/

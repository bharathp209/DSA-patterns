import java.util.*;
public class pattern21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int n = scanner.nextInt();
        System.out.println("Program to print solid and hollow rhombus patterns :-");
        for(int i=0;i<n;i++){
	        //space 
	        for(int j=n-i;j>0;j--){
	            System.out.print(" ");
	        }
	        for(int j=0;j<n;j++){
	            System.out.print("* ");
	        }
	        System.out.println();
	    }

        System.out.println("Pattern - 2 :-");

        for(int i=1;i<=n;i++){
	        //space 
	        for(int j=n-i;j>=1;j--){
	            System.out.print(" ");
	        }
	        for(int j=1;j<=n;j++){
                if(i==1 || i==n || j==1||j==n){
	            System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
	        }
	        System.out.println();
	    }

        scanner.close();
    }
}

/*OUTPUT

Enter the number of rows : 
5
Program to print solid and hollow rhombus patterns :-
     * * * * * 
    * * * * * 
   * * * * * 
  * * * * * 
 * * * * * 
Pattern - 2 :-
    * * * * * 
   *       * 
  *       * 
 *       * 
* * * * * 


*/
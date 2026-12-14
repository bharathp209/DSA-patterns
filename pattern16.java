import java.util.*;
public class pattern16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Enter the no of rows :");
        n = sc.nextInt();

        System.out.println("Hollow prymind :-");

        int starsCount = 1;
        int spaceCount = n-1;
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<spaceCount;j++){
                System.out.print(" ");
            }
            //star
            for(int j=0;j<starsCount;j++){
                if(i==0 || i==n-1 || j==0 || j==starsCount-1){
                     System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            //space
            //  for(int j=0;j<spaceCount;j++){
            //     System.out.print("  ");
            // }
            System.out.println();
            starsCount++;
            spaceCount--;
        }
        sc.close();
    }
    
}

/* OUTPUT


Enter the no of rows :
5
Hollow prymind :-
    * 
   * * 
  *   * 
 *     * 
* * * * * 

*/
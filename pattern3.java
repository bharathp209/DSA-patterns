import java.util.*;
public class pattern3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int n = scanner.nextInt();
        System.out.println("Pattern1 :-");
        for(int i=0;i<n;i++){
         for(int j=0;j<n-i;j++){
            System.out.print("* ");
        }
        System.out.println();
       }

       System.out.println("Pattern2 :-");
       for(int i=0;i<n;i++){
        /* space */
        for(int j=0;j<n-i-1;j++){
            System.out.print(" ");
        }
        /* star  */
        for(int j=0;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
       }

       System.out.println("Pattern3 :-");
       for(int i=1;i<=n;i++){
        for(int j=1;j<=n-i;j++){
            System.out.print(j+" ");
        }
        System.out.println();
       }
        scanner.close();
    }
}

/* OUTPUT 

Enter the no of rows : 
5
Pattern1 :-
* * * * * 
* * * * 
* * * 
* * 
* 
Pattern2 :-
    *
   **
  ***
 ****
*****
Pattern3 :-
1 2 3 4 
1 2 3 
1 2 
1 

*/
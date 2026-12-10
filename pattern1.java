import java.util.Scanner;
public class pattern1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n ;
        System.out.println("Enter the no of rows : ");
        n = scanner.nextInt();
        System.out.println("Pattern1 :-");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Pattern2 :-");
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i==1 ||i==n ||j==1 ||j==n){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
            scanner.close();

    }
}

//  OUTPUT  //
/* 


Enter the no of rows : 
5
Pattern1 :-
* * * * * 
* * * * * 
* * * * * 
* * * * * 
* * * * * 
Pattern2 :-
* * * * * 
*       * 
*       * 
*       * 
* * * * * 


*/
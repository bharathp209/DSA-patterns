import java.util.Scanner;
public class pattern11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the no of rows: ");
        n = scanner.nextInt();
        System.out.println("Pattern1:-");
        //first half
        int initialspace = 0;
        for(int i=0;i<n;i++){
            //star
            for(int j=0;j<n-i;j++){
                System.out.print("* ");
            }
            //space
            for(int j=0;j<initialspace;j++){
                System.out.print("  ");
            }

            //star
             for(int j=0;j<n-i;j++){
                System.out.print("* ");
            }
            System.out.println();
            initialspace+=2;
        }
        //secondhalf
        int is = 2*n-2;
        for(int i=1;i<=n;i++){
            //stars
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            //space
            for(int j=1;j<=is;j++){
                System.out.print("  ");
            }
            //star
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
            is -=2;
        }
        scanner.close();
    }
    
}

/* OUTPUT

Enter the no of rows: 
5
Pattern1:-
* * * * * * * * * * 
* * * *     * * * * 
* * *         * * * 
* *             * * 
*                 * 
*                 * 
* *             * * 
* * *         * * * 
* * * *     * * * * 
* * * * * * * * * * 


*/
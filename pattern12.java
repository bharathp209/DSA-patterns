import java.util.*;
public class pattern12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n ;
        System.out.println("Enter the no of rows : ");
        n = scanner.nextInt();
        System.out.println("Pattern1:-");
        int space = 2*n - 2;
        for(int i=1;i<=2*n-1;i++){
            //stars
            int stars = i;
            if(i>=n){
                stars = 2*n-i;
            }
            for(int j=1;j<=stars;j++){
                System.out.print("* ");
            }
            //space
            for(int j=1;j<=space;j++){
                System.out.print("  ");
            }
            //stars
             for(int j=1;j<=stars;j++){
                System.out.print("* ");
            }
            System.out.println();
            if(i<n){
                space = space - 2;
            }else{
                space = space + 2;
            }
        }
        scanner.close();
    }
    
}

/* OUTPUT


Enter the no of rows : 
5
Pattern1:-
*                 * 
* *             * * 
* * *         * * * 
* * * *     * * * * 
* * * * * * * * * * 
* * * *     * * * * 
* * *         * * * 
* *             * * 
*                 * 



*/
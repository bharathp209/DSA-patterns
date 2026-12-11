import java.util.*;
public class pattern7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int n = scanner.nextInt();
        System.out.println("Pattern1 :-");
        int space = 2 * (n-1);
        for(int i=0;i<n;i++){
            //numbers
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            //space 
            for(int j=0;j<space;j++){
                System.out.print("  ");
            }
            //numbers
            for(int j=i;j>=1;j--){
                System.out.print(j+" ");
            }
            System.out.println();
            space = space - 2;

        }


        System.out.println("Pattern2 :-");
        int space1 = 2 * (n-1);
        for(int i=0;i<n;i++){
            //stars
            for(int j=0;j<i;j++){
                System.out.print("* ");
            }
            //space
            for(int j=0;j<space1;j++){
                System.out.print("  ");
            }
            //stars
            for(int j=i;j>=1;j--){
                System.out.print("* ");
            }
            System.out.println();
            space1 = space1 - 2;
        }
        scanner.close();
    }
}

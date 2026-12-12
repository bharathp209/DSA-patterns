import java.util.*;
public class pattern15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the number of rows : ");
        n = scanner.nextInt();
        System.out.println("Hollow Diamond Pattern :-");
        int initialSpace = 2*n-2;
        for(int i=0;i<2*n-1;i++){
            //space
            if(i>=n){

            }
            for(int j=0;j<=initialSpace;j++){
                System.out.print(" ");
            }
            //star
            //space
            //star
            //space
        }
        scanner.close();
    }
    
}

import java.util.*;
public class pattern22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int n = scanner.nextInt();
        System.out.println("Hollow diamond pattern :-");
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print(" ");
            }
            //stars
            for(int j=0;j<=i;j++){
                if(j==0||j==i||i==n-1){
                System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            //space
            for(int j=n-i-1;j>0;j--){
                System.out.print(" ");
            }
            System.out.println();
        }
        scanner.close();
    }
    
}

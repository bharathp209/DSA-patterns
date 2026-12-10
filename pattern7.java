import java.util.*;
public class pattern7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int n = scanner.nextInt();
        System.out.println("Pattern1 :-");
        int spaces = 2*(n-1);
        for(int i=1;i<=n;i++){
            //numbers
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            //spaces
            for(int j=1;j<=spaces;j++){
                System.out.print("  ");
                
            }
            //numbers
            for(int j=i;j>=1;j--){
                System.out.print(j+" ");;
            }
            System.out.println();
            spaces-=2;
        }
        scanner.close();
    }
    
}

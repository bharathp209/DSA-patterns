import java.util.*;
public class pattern18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows: ");
        int n = scanner.nextInt();
        System.out.println("StairCase Pattern :-");
        int stars = 2;
        for(int i=0;i<n;i++){
            for(int j=0;j<stars;j++){
                System.out.print("* ");
            }
             if(i%2 != 0){
                stars+=2;
            }
            System.out.println();
        }
        scanner.close();
    }
    
}

/*OUTPUT

Enter the no of rows: 
6
StairCase Pattern :-
* * 
* * 
* * * * 
* * * * 
* * * * * * 
* * * * * * 


*/
import java.util.*;
public class pattern10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the no of rows: ");
        n = scanner.nextInt();
        System.out.println("Pattern:-");
        for(int i=0;i<n;i++){
            //char ch = (char)('E' - i);
            for(char ch =(char)('E'-i);ch <='E';ch++){
                System.out.print(ch+" ");
            }
            System.out.println();
        }
        scanner.close();
    }
    
}

/* OUTPUT

Enter the no of rows: 
5
Pattern:-
E 
D E 
C D E 
B C D E 
A B C D E 

*/

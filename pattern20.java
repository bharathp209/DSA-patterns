import java.util.*;
public class pattern20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int n = scanner.nextInt();
        System.out.println("The Alphabet Pattern 1 :-");
        for(int i=1;i<=n;i++){
            //alpha
            int ch = 65;
            for(int j=i;j<=n;j++){
                System.out.print((char)(ch-1+j) + " ");
            }
            System.out.println();
        }

        System.out.println("The Alphabet Pattern 2 :-"); 
        int ch = 65+n-1;
        for(int i=1;i<=n;i++){
            for(int j=n-i;j>=0;j--){
                System.out.print((char)(ch)+" ");
            }
            ch = ch-1;
            System.out.println();
        }

        System.out.println("The Alphabet Pattern 3 :-");
        int ch1 = 65;
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((char)(ch1+j)+" ");
            }
            System.out.println();
        } 

         System.out.println("The Alphabet Pattern 4 :-");
         int ch2 = 64+n;
         for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print((char)(ch2-i+j)+" ");
            }
            System.out.println();
         }

        scanner.close();
    }
    
}
/* OUTPUT

Enter the number of rows : 
5
The Alphabet Pattern 1 :-
A B C D E 
B C D E 
C D E 
D E 
E 
The Alphabet Pattern 2 :-
E E E E E 
D D D D 
C C C 
B B 
A 
The Alphabet Pattern 3 :-
A 
A B 
A B C 
A B C D 
A B C D E 
The Alphabet Pattern 4 :-
E 
D E 
C D E 
B C D E 
A B C D E 

*/
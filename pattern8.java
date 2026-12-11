import java.util.*;
public class pattern8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int n = scanner.nextInt();
        System.out.println("Pattern1 :-");
        for(int i=0;i<n;i++){
            for(char ch = 'A';ch<='A'+i;ch++){
                System.out.print(ch +" ");
            }
            System.out.println();
        }

        System.out.println("Pattern2:-");
        for(int i=0;i<n;i++){
            for(char ch='A';ch<'A'+n-i;ch++){
                System.out.print(ch+" ");
            }
            System.out.println();
        }

        System.out.println("PAttern3:-");
        for(int i=0;i<n;i++){
            for(int j=65;j<=65+i;j++){
                System.out.print((char)j+" ");
            }
            System.out.println();
        }

        System.out.println("Pattern4:-");
        for(int i=0;i<n;i++){
            int c = 65+i;
            for(int j=0;j<=i;j++){
                System.out.print((char)c+" ");
            }
            System.out.println();
        }

        System.out.println("Pattern5:-");
        for(int i=0;i<n;i++){
            char c = (char)('A'+i);
            for(int j =0;j<=i;j++){
                System.out.print(c+" ");
            }
            System.out.println();
        }
       scanner.close();
    }
}

/* OUTPUT

Enter the no of rows : 
5
Pattern1 :-
A 
A B 
A B C 
A B C D 
A B C D E 
Pattern2:-
A B C D E 
A B C D 
A B C 
A B 
A 
PAttern3:-
A 
A B 
A B C 
A B C D 
A B C D E 
Pattern4:-
A 
B B 
C C C 
D D D D 
E E E E E 
Pattern5:-
A 
B B 
C C C 
D D D D 
E E E E E 

*/
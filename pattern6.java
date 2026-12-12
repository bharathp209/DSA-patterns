import java.util.*;
public class pattern6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no of rows : ");
        int n = scanner.nextInt();
        System.out.println("Pattern1 :-");
        int start = 1;
        for(int i=0;i<n;i++){
            if(i%2 == 0){
                start=1;
            }else{
                start=0;
            }
            for(int j=0;j<=i;j++){
                System.out.print(start+" ");
                start=1-start;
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
1 
0 1 
1 0 1 
0 1 0 1 
1 0 1 0 1 

*/
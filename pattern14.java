import java.util.*;
public class pattern14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the no of rows : ");
        n = scanner.nextInt();
        System.out.println("Hard Pattern:-");
        for(int i=0;i<2*n-1;i++){
            for(int j = 0;j<2*n-1;j++){
                int top = i;
                int left = j;
                int right = ((2*n-1)-1)- j;
                int bottom = 2*n-2 - i;

                System.out.print(n-Math.min(Math.min(top,bottom),Math.min(right,left))+" ");

            }
            System.out.println();
        }
        scanner.close();
    }
    
}

/* OUTPUT

Enter the no of rows : 
4
Hard Pattern:-
4 4 4 4 4 4 4 
4 3 3 3 3 3 4 
4 3 2 2 2 3 4 
4 3 2 1 2 3 4 
4 3 2 2 2 3 4 
4 3 3 3 3 3 4 
4 4 4 4 4 4 4 



*/

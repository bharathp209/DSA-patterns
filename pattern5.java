import java.util.Scanner;
public class pattern5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n ;
        System.out.println("Enter the no of rows : ");
        n = scanner.nextInt();
        System.out.println("Pattern1 :-");

        for(int i=1;i<=(2*n-1);i++){
            int noOfstars = i;
            if(i>n){
                noOfstars = 2*n-i;
            }
            for(int j=1;j<=noOfstars;j++){
                System.out.print("* ");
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
* 
* * 
* * * 
* * * * 
* * * * * 
* * * * 
* * * 
* * 
* 





*/
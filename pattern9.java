import java.util.Scanner;
public class pattern9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.println("Enter the no of rows: ");
        n = scanner.nextInt();
        System.out.println("Pattern1:-");
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print("  ");
            }
            //alpha
            char ch = 'A';
            int breakpoint = (2*i+1)/2;
            for(int j=1;j<=(2*i+1);j++){
                System.out.print(ch+" ");
                if(j<=breakpoint){
                ch++;
                }else{
                ch--;
                }
            }
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print("  ");
            }
            System.out.println();
        }
        scanner.close();
    }
    
}
/* OUTPUT

Enter the no of rows: 
5
Pattern1:-
        A         
      A B A       
    A B C B A     
  A B C D C B A   
A B C D E D C B A 

 */
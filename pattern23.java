import java.util.*;
public class pattern23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows : ");
        int n = scanner.nextInt();
        for(int i=0;i<n;i++){
            //space
            for(int j=0;j<n-i-1;j++){
                System.out.print("  ");
            }
            //character
            char ch = 'A';
            int breakPoint = (2*i+1)/2;
            for(int j=1;j<=2*i+1;j++){
                System.out.print(ch+" ");
                if(j<=breakPoint){
                    ch++;
                }else{
                    ch--;
                }
            }
            //space
             for(int j=n-i-1;j>0;j--){
                System.out.print("  ");
            }
            System.out.println();
        }
        scanner.close();
    }
    
}
/* OUTPUT

Enter the number of rows : 
5
        A         
      A B A       
    A B C B A     
  A B C D C B A   
A B C D E D C B A 


*/
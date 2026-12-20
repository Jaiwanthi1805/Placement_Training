import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter no.of.rows : ");
        int r=sc.nextInt();

        System.out.println("enter no.of.cols : ");
        int c=sc.nextInt();

        int arr[][] = new int[r][c];

        System.out.println("enter matrix elements : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        System.out.println("Original matrix : ");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        int sum=0;
        for(int i=0;i<r && i<c;i++){
            sum=sum+arr[i][i];
        }
        
        System.out.println("Diagonal sum : " + sum);
    }
}
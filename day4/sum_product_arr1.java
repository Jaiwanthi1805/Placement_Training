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

        for(int i=0;i<r;i++){
            int sum=0;
            int product=1;
            for(int j=0;j<c;j++){
                sum=sum+arr[i][j];
                product=product*arr[i][j];
            }
            System.out.println("Sum of row "+(i+1)+" : "+sum);
            System.out.println("Product of row "+(i+1)+" : "+product);
        }
    }
}
import java.util.Scanner;

public class multiArray {
    static void printArray(int[][] arr){
        for(int i=0;i<arr.length;i++){//row
//            System.out.println();
            for(int j=0;j<arr[i].length;j++){// column
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {


//        int[][] arr = new int[4][3];
//        int[][] arr2 = {{1, 5, 6}, {5, 4, 4}, {7, 4, 3}};
        Scanner sc =new Scanner(System.in);
        System.out.println("enter number of rows");
        int r=sc.nextInt();
        System.out.println("enter no of column");
        int c= sc.nextInt();
        int[][] arr=new int[r][c];
        System.out.println("enter"+r*c+"elements");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]= sc.nextInt();
            }
        }
        printArray(arr);
    }
}

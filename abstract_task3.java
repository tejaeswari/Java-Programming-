import java.util.*;

abstract class MatrixOperation
{
    abstract void performOperation();
}

class  MatrixAddition extends MatrixOperation
{
    void performOperation()
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] matrix1 = new int[n][n];
        int[][] matrix2 = new int[n][n];
        int[][] result = new int[n][n];

        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                matrix1[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                matrix2[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<n; i++)
        {
            for(int j=0; j<n; j++)
            {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class abstract_task3
{
    public static void main(String[] args)
    {
        MatrixOperation operation = new MatrixAddition();
        operation.performOperation();
    }
}
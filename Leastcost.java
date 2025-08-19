import java.util.Scanner;
public class Leastcost{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int[][] costMatrix = new int[3][4];
    int[] supply = new int[3];
    int[] demand = new int[4];

    System.out.println("enter cost matrix");
    for(int i=0;i<3;i++){
        for(int j=0;j<4;j++){
             costMatrix[i][j] = sc.nextInt();
        }
    }
    System.out.println("enetr supply matrix");
    
  }
}
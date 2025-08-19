public class Simplextwo {
    public static void main(String[] args) {
        double[][] tableau = {
            {1, 4, 1, 0, 0, 24},
            {3, 1, 0, 1, 0, 21},
            {1, 1, 0, 0, 1, 9}
        };

        int[] cj = {2, 5, 0, 0, 0};
        int[] cb = {0, 0, 0};
        double[] zj = new double[6];
        double[] cjmj = new double[6];
        double[] ratio = new double[3];

        for (int j = 0; j < 6; j++) {
            zj[j] = 0;
            for (int i = 0; i < 3; i++) {
                zj[j] += cb[i] * tableau[i][j];
            }
        }

        System.out.println("Cj-Zj row:");
        for (int j = 0; j < 5; j++) {
            cjmj[j] = cj[j] - zj[j];
            System.out.print(cjmj[j] + "\t");
        }
        System.out.println();

        int enteringCol = 0;
        double max = cjmj[0];
        for (int j = 1; j < 5; j++) {
            if (cjmj[j] > max) {
                max = cjmj[j];
                enteringCol = j;
            }
        }

        System.out.println("Entering variable at column: " + enteringCol);

        for (int i = 0; i < 3; i++) {
            if (tableau[i][enteringCol] != 0)
                ratio[i] = (int)(tableau[i][5] / tableau[i][enteringCol]);
            else
                ratio[i] = Integer.MAX_VALUE;
        }

        int leavingRow = 0;
        double minRatio = ratio[0];
        for (int i = 1; i < 3; i++) {
            if (ratio[i] < minRatio) {
                minRatio = ratio[i];
                leavingRow = i;
            }
        }

        System.out.println("Leaving variable at row: " + leavingRow);

        double pivot = tableau[leavingRow][enteringCol];

        for (int j = 0; j < 6; j++) {
            tableau[leavingRow][j] = tableau[leavingRow][j] / pivot;
        }

        for (int i = 0; i < 3; i++) {
            if (i != leavingRow) {
                double factor = tableau[i][enteringCol];
                for (int j = 0; j < 6; j++) {
                    tableau[i][j] -= factor * tableau[leavingRow][j];
                }
            }
        }

        cb[leavingRow] = cj[enteringCol];

        System.out.println("\nNew Tableau:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(tableau[i][j] + "\t");
            }
            System.out.println();
        }
    }
}

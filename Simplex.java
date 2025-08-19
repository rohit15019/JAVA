public class Simplex {
    private double[][] tableau;
    private int numConstraints;
    private int numOriginalVariables;

    public Simplex(double[][] A, double[] b, double[] c) {
        numConstraints = b.length;
        numOriginalVariables = c.length;
        int width = numOriginalVariables + numConstraints + 1;

        
        tableau = new double[numConstraints + 1][width];

        
        for (int i = 0; i < numConstraints; i++) {
            for (int j = 0; j < numOriginalVariables; j++) {
                tableau[i][j] = A[i][j];
            }
            tableau[i][numOriginalVariables + i] = 1; 
            tableau[i][width - 1] = b[i];
        }

        for (int j = 0; j < numOriginalVariables; j++) {
            tableau[numConstraints][j] = -c[j];
        }
    }

    public void solve() {
        while (true) {
            
            int pivotCol = -1;
            double minValue = 0;
            for (int j = 0; j < tableau[0].length - 1; j++) {
                if (tableau[numConstraints][j] < minValue) {
                    minValue = tableau[numConstraints][j];
                    pivotCol = j;
                }
            }

            if (pivotCol == -1) break; 
            int pivotRow = -1;
            double minRatio = Double.MAX_VALUE;
            for (int i = 0; i < numConstraints; i++) {
                if (tableau[i][pivotCol] > 0) {
                    double ratio = tableau[i][tableau[0].length - 1] / tableau[i][pivotCol];
                    if (ratio < minRatio) {
                        minRatio = ratio;
                        pivotRow = i;
                    }
                }
            }

            if (pivotRow == -1) {
                System.out.println("Unbounded solution.");
                return;
            }

            pivot(pivotRow, pivotCol);
        }

        printSolution();
    }

    private void pivot(int row, int col) {
        double pivotValue = tableau[row][col];
        for (int j = 0; j < tableau[0].length; j++) {
            tableau[row][j] /= pivotValue;
        }

        for (int i = 0; i < tableau.length; i++) {
            if (i != row) {
                double factor = tableau[i][col];
                for (int j = 0; j < tableau[0].length; j++) {
                    tableau[i][j] -= factor * tableau[row][j];
                }
            }
        }
    }

    private void printSolution() {
        double[] solution = new double[numOriginalVariables];
        for (int j = 0; j < numOriginalVariables; j++) {
            int row = -1;
            for (int i = 0; i < numConstraints; i++) {
                if (tableau[i][j] == 1) {
                    if (row == -1)
                        row = i;
                    else {
                        row = -1;
                        break;
                    }
                } else if (tableau[i][j] != 0) {
                    row = -1;
                    break;
                }
            }
            if (row != -1) {
                solution[j] = tableau[row][tableau[0].length - 1];
            }
        }

        System.out.println("Optimal solution:");
        for (int i = 0; i < solution.length; i++) {
            System.out.println("x" + (i + 1) + " = " + solution[i]);
        }

        System.out.println("Maximum Z = " + tableau[numConstraints][tableau[0].length - 1]);
    }

    public static void main(String[] args) {
        double[][] A = {
            {1, 0},
            {0, 2},
            {3, 2}
        };
        double[] b = {4, 12, 18};
        double[] c = {3, 5};

        Simplex simplex = new Simplex(A, b, c);
        simplex.solve();
    }
}

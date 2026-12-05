public class Main {
    public static void main(String[] args) {
        long[] v = new long[10];
        long value = 24;
        for (int i = 0; i < v.length; i++) {
            v[i] = value;
            value -= 2;
        }
        float[] x = new float[15];
        java.util.Random rnd = new java.util.Random();
        for (int i = 0; i < x.length; i++) {
            x[i] = -15.0f + rnd.nextFloat() * 28.0f;
        }
        double[][] k = new double[10][15];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 15; j++) {
                k[i][j] = computeElement(v[i], x[j]);
            }
        }
        printMatrix(k);
    }
    static double computeElement(long vi, float xj) {
        double x = xj;
        if (vi == 20) {
            return Math.atan(Math.pow(Math.cos(x), 2));
        } else if (vi == 10 || vi == 12 || vi == 14 || vi == 16 || vi == 18) {
            return Math.cbrt(Math.atan((x - 1) / 28));
        } else {
            double base = Math.asin(Math.pow((x - 1) / 28, 2));
            double exponent1 = Math.cbrt(4 * (1.0 / 4 - x));
            double exponent2 = Math.asin(Math.cos(Math.pow(Math.cbrt(x) / 2, 2))) / (3.0 / 4 - Math.tan(Math.tan(Math.tan(x))));
            return Math.pow(Math.pow(base, exponent1), exponent2);
        }
    }
    static void printMatrix(double[][] k) {
        for (int i = 0; i < k.length; i++) {
            for (int j = 0; j < k[i].length; j++) {
                System.out.printf("%10.5f ", k[i][j]);
            }
            System.out.println();
        }
    }
}
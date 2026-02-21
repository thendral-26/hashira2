    import java.math.BigInteger;
import java.util.*;

public class PolynomialConstant {

    static class Point {
        BigInteger x, y;
        Point(int x, String value, int base) {
            this.x = BigInteger.valueOf(x);
            this.y = new BigInteger(value, base);
        }
    }

    public static void main(String[] args) {

        // First k = 7 points
        Point[] p = {
            new Point(1, "13444211440455345511", 6),
            new Point(2, "aed7015a346d635", 15),
            new Point(3, "6aeeb69631c227c", 15),
            new Point(4, "e1b5e05623d881f", 16),
            new Point(5, "316034514573652620673", 8),
            new Point(6, "2122212201122002221120200210011020220200", 3),
            new Point(7, "20120221122211000100210021102001201112121", 3)
        };

        BigInteger c = BigInteger.ZERO;

        for (int i = 0; i < p.length; i++) {
            BigInteger num = BigInteger.ONE;
            BigInteger den = BigInteger.ONE;

            for (int j = 0; j < p.length; j++) {
                if (i != j) {
                    num = num.multiply(p[j].x.negate());
                    den = den.multiply(p[i].x.subtract(p[j].x));
                }
            }

            BigInteger term =
                p[i].y.multiply(num).divide(den);

            c = c.add(term);
        }

        System.out.println("Constant term c = " + c);
    }
}
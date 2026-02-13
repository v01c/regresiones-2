public class RegresionLinealSimple {

    public double sumatoria(double[] datos) {
        double sum = 0;
        for (int i = 0; i < datos.length; i++) {
            sum += datos[i];
        }
        return sum;
    }

    public double[] mult(double[] datos, double[] datos2) {
        double mult[] = new double[datos.length];
        for (int i = 0; i < datos.length; i++) {
            mult[i] = datos[i] * datos2[i];
        }
        return mult;
    }



    public double b1(double[] x, double[] y) {
        double n = x.length;
        double sumX = sumatoria(x);
        double sumY = sumatoria(y);
        double sumXY = sumatoria(mult(x, y));
        double sumX2 = sumatoria(mult(x, x));

        return (n * sumXY - sumX * sumY) / (n * sumX2 - (sumX * sumX));
    }

    public double b0(double[] x, double[] y) {
        double sumX = sumatoria(x);
        double sumY = sumatoria(y);
        double n = x.length;
        double b1 = b1(x, y);

        double b0 = (sumY - b1 * sumX) / n;
        return b0;

    }

    public double predecir(double x, double b0, double b1) {
        return b0 + b1 * x;
    }



}



public class App {
    public static void main(String[] args) throws Exception {
        RegresionLinealSimple ops = new RegresionLinealSimple();

        // Variable independiente (X)
        double advertising[] = { 23, 26, 30, 34, 43, 48, 52, 57, 58 };
        // Variable dependiente (Y)
        double sales[] = { 651, 762, 856, 1063, 1190, 1298, 1421, 1440, 1518 };


        double b1 = ops.b1(advertising, sales);
        double b0 = ops.b0(advertising, sales);

        System.out.println("Ecuación de Regresión: Y = " + b0 + " + " + b1 + " * X");

        // Ejemplo de predicción para un valor de publicidad de 50
        double prediccion = ops.predecir(50, b0, b1);
        System.out.println("Predicción de ventas para publicidad 50: " + prediccion);
    }
}

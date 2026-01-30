
package user.pkgacalculadora;

public class Calculadora {

    public double calcular(double numero1, double numero2, String operacion) {

        double resultado = 0;

        switch (operacion) {
            case "suma":
                resultado = numero1 + numero2;
                break;
            case "resta":
                resultado = numero1 - numero2;
                break;
            case "multiplicacion":
                resultado = numero1 * numero2;
                break;
            case "division":
                resultado = numero1 / numero2;
                break;
        }

        return resultado;
    }
}

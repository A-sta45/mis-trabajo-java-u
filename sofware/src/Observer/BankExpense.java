package Observer;

import java.util.Observable;
import java.util.Observer;

/**
 * Clase que representa un observador en el patrón de diseño Observer.
 * 
 * BankExpense se suscribe a una cuenta bancaria  
 * y calcula un gasto o deducción basado en un coeficiente de tasa 
 * cada vez que cambia el saldo.
 */
@SuppressWarnings("deprecation")
public class BankExpense implements Observer {

    /**
     * Tipo de gasto que representa este observador 
     * (ejemplo: "Impuesto", "Seguro", "Mantenimiento").
     */
    private String type;

    /**
     * Valor total calculado según el saldo notificado y el coeficiente.
     */
    private double totalCalculated = 0;

    /**
     * Coeficiente que se aplica al saldo para calcular el gasto.
     */
    private final double rateCoefficient;

    /**
     * Constructor que inicializa el observador con su tipo de gasto
     * y el coeficiente que aplicará al saldo.
     *
     * type tipo de gasto.
     * rateCoefficient coeficiente aplicado al saldo.
     */
    public BankExpense(String type, double rateCoefficient) {
        this.type = type;
        this.rateCoefficient = rateCoefficient;
    }

    /**
     * Método que se ejecuta automáticamente cuando el sujeto notifica un cambio.
     *
     * el objeto observable que envió la notificación.
     *  arg el argumento enviado por el observable.
     */
    @Override
    public void update(Observable o, Object arg) {
        if (arg instanceof Double) {
            totalCalculated = ((Double) arg) * rateCoefficient;
            System.out.println("Actualizado " + type + ": " + totalCalculated);
        }
    }

    /**
     * @return tipo de gasto.
     */
    public String getType() {
        return type;
    }

    /**
     * @return total calculado.
     */
    public double getTotalCalculated() {
        return totalCalculated;
    }
}

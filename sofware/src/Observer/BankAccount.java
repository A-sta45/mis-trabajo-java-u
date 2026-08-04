package Observer;

import java.util.Observable;

/**
 * Clase que representa una cuenta bancaria y actúa como sujeto (Observable) 
 * en el patrón de diseño Observer.
 *
 * Cada vez que el saldo cambia, notifica a todos los observadores registrados.
 * 
 * La clase {@link Observable} está deprecada desde Java 9
 */
@SuppressWarnings("deprecation")
public class BankAccount extends Observable {

    /**
     * Saldo actual de la cuenta bancaria.
     */
    private double balance;
    /**
     * Agrega una cantidad al saldo de la cuenta y notifica a los observadores.
     *
     * amount monto a agregar al saldo.
     */
    public void addAmount(double amount) {
        balance += amount;

        // Marca el objeto como "cambiado"
        setChanged();

        // Notifica a los observadores 
        notifyObservers(balance);
    }

    /**
     * @return el saldo actual.
     */
    public double getBalance() {
        return balance;
    }
}

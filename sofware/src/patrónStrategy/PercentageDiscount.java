package patrónStrategy;
/**
 * Clase que implementa la estrategia de descuento porcentual.
 * En este caso, el descuento aplicado corresponde a un porcentaje 
 * del precio original.
 */
public class PercentageDiscount implements DiscountStrategy {
    /**
     * Porcentaje de descuento a aplicar.
     */
    private double percentage;

    /**
     * Constructor que inicializa el porcentaje de descuento.
     *
     * percentage porcentaje a descontar 
     */
    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }
    /**
     * Aplica el descuento porcentual al precio recibido como parámetro.
     *
     * price precio original sobre el cual se aplicará el descuento.
     * @return precio final después de aplicar el descuento porcentual.
     */
 
    public double applyDiscount(double price) {
        return price * (1 - percentage);
    }
}

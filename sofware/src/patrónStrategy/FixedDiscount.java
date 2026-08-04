package patrónStrategy;

/**
 * Clase que implementa la estrategia de descuento fijo.
 * En este caso, el descuento aplicado es un valor fijo definido al crear 
 * la instancia de la clase.
 */
public class FixedDiscount implements DiscountStrategy {

    /** 
     * Cantidad fija a descontar en el precio original. 
     */
    private double discountAmount;

    /**
     * Constructor que inicializa el monto de descuento fijo.
     * discountAmount monto fijo que será descontado al precio original.
     */
    public FixedDiscount(double discountAmount) {
        this.discountAmount = discountAmount;
    }

    /**
     * Aplica el descuento fijo al precio recibido como parámetro.
     * 
     * Si el resultado del precio menos el descuento es menor que 0, 
     * se retorna 0 para evitar valores negativos.
     * 
     * price precio original sobre el cual se aplicará el descuento.
     * @return precio final después de aplicar el descuento fijo, 
     *         o 0 si el descuento excede al precio.
     */

    public double applyDiscount(double price) {
        return price - discountAmount > 0 ? price - discountAmount : 0;
    }
}

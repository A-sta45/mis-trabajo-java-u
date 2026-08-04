package patrónStrategy;

/**
 * Clase que actúa como contexto dentro del patrón de diseño Strategy.
 * {@link DiscountStrategy}, lo que permite aplicar distintos tipos de descuentos
 * (fijo, porcentual, etc.) sin modificar esta clase.
 */
public class PriceCalculator {

    /**
     * Estrategia de descuento que se aplicará al precio.
     */
    private DiscountStrategy discountStrategy;

    /**
     * Constructor que inicializa el contexto con una estrategia de descuento.
     *
     *discountStrategy la estrategia de descuento a utilizar.
     */
    public PriceCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    /**
     * Permite cambiar la estrategia de descuento en tiempo de ejecución.
     *
     * discountStrategy nueva estrategia de descuento a aplicar.
     */
    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    /**
     * Calcula el precio final aplicando la estrategia de descuento al precio original.
     *
     * originalPrice precio original del producto.
     * @return precio final después de aplicar la estrategia de descuento.
     */
    public double calculatePrice(double originalPrice) {
        return discountStrategy.applyDiscount(originalPrice);
    }
}

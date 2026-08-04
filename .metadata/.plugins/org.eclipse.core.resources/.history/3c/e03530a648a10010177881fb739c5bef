package patrónStrategy;

public class Main {
    public static void main(String[] args) {
        PriceCalculator calculator;

        // Usar descuento fijo
        calculator = new PriceCalculator(new FixedDiscount(20));
        System.out.println("Precio con descuento fijo: " + calculator.calculatePrice(100));

        // Cambiar a descuento porcentual
        calculator.setDiscountStrategy(new PercentageDiscount(0.15));
        System.out.println("Precio con descuento porcentual: " + calculator.calculatePrice(100));
    }
}

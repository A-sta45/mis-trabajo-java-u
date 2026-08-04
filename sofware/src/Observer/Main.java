package Observer;
@SuppressWarnings("deprecation")

public class Main {
    public static void main(String[] args) {
    	 // Se crea la cuenta bancaria (sujeto observado)
        BankAccount account = new BankAccount();
        // Se crean distintos observadores con coeficientes diferentes
        BankExpense commission = new BankExpense("Comisión", 0.11);
        BankExpense expense = new BankExpense("Gasto", 0.22);
        BankExpense compensation = new BankExpense("Compensación", 0.33);
        // Se registran los observadores en la cuenta bancaria
        account.addObserver(commission);
        account.addObserver(expense);
        account.addObserver(compensation);

        // Cambiamos el saldo; todos los observadores se notifican
        account.addAmount(1000.0);
        System.out.println(">>> Resumen final:");
        System.out.println(commission.getType() + " = " + commission.getTotalCalculated());
        System.out.println(expense.getType() + " = " + expense.getTotalCalculated());
        System.out.println(compensation.getType() + " = " + compensation.getTotalCalculated());
    }
}

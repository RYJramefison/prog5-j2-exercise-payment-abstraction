//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                // carte VISA
                Customer customer = new Customer("Jean", new VISA(300));

                customer.payer(100);
                customer.payer(250);

                // MobileMoney payment
                customer.setPaymentMethod(new MobileMoney(500));
                customer.payer(200);

                // especes payment
                customer.setPaymentMethod(new Espece(50));
                customer.payer(70);
                customer.payer(30);

    }
}
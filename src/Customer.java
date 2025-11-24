import lombok.AllArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
public class Customer {

    private String name;

    @Setter
    private Payment paymentMethod;

    public void payer(double amount) {
        System.out.println(name + " tente de payer " + amount + " ...");
        System.out.println(paymentMethod.pay(amount));
        System.out.println("--------------");
    }
}

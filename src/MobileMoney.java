import lombok.AllArgsConstructor;

@AllArgsConstructor
public class MobileMoney implements Payment {
    private double money;

    @Override
    public String pay(double amount) {
        if (amount > money) {
            return "MobileMoney : Solde insuffisant ! Solde disponible = " + money;
        }
        money -= amount;
        return "MobileMoney : Paiement de " + amount + " effectué. Nouveau solde = " + money;
    }
}

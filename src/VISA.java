import lombok.AllArgsConstructor;

@AllArgsConstructor
public class VISA implements Payment {
    private double money;

    @Override
    public String pay(double amount) {
        if (amount > money) {
            return "VISA : Solde insuffisant ! Solde disponible = " + money;
        }
        money -= amount;
        return "VISA : Paiement de " + amount + " effectué. Nouveau solde = " + money;
    }
}

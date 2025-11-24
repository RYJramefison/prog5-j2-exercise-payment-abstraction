import lombok.AllArgsConstructor;

@AllArgsConstructor
public class TPE implements Payment {
    private double money;


    @Override
    public String pay(double amount) {
        if (amount > money) {
            return "TPE : Solde insuffisant ! Solde disponible = " + money;
        }
        money -= amount;
        return "TPE : Paiement de " + amount + " effectué. Nouveau solde = " + money;
    }
}

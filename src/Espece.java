import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Espece implements Payment {
    private double money;

    @Override
    public String pay(double amount) {
        if (amount > money) {
            return "Espèce : Solde insuffisant ! Solde disponible = " + money;
        }
        money -= amount;
        return "Espèce : Paiement de " + amount + " effectué. Nouveau solde = " + money;
    }
}

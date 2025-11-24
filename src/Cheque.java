import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Cheque implements Payment {
    private double money;



    @Override
    public String pay(double amount) {
        if (amount > money) {
            return "Cheque : Solde insuffisant ! Solde disponible = " + money;
        }
        money -= amount;
        return "Cheque : Paiement de " + amount + " effectué. Nouveau solde = " + money;
    }
}

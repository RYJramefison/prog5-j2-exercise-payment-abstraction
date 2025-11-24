import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Espece implements Payment {
    private double money;


    @Override
    public String Pay(double amount) {
        money -= amount;
        return money + "";
    }
}

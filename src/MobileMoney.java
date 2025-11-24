import lombok.AllArgsConstructor;

@AllArgsConstructor
public class MobileMoney implements Payment {
    private double money;


    @Override
    public String Pay(double amount) {
        money -= amount;
        return money + "";
    }
}

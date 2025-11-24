import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Cheque implements Payment {
    private double money;



    @Override
    public String Pay(double amount) {
        money -= amount;
        return money + "";
    }
}

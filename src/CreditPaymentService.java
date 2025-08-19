public class CreditPaymentService {
    public int calculate(int credit, double percent, int month) {

        double monthPercent = percent / 12 / 100;
        int payment = (int) (credit * ((monthPercent * Math.pow ((1 + monthPercent), month)) /
                (Math.pow ((1 + monthPercent), month) - 1)));
        return payment;

    }
}

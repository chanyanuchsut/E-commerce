package ObserverPattern;
import Datamodels.*;

/**
 * concrete Observer ส่งเมล์
 */
public class EmailService implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("Confirmation email sent to [customerEmail]"+order.orderId());
    }
    
}

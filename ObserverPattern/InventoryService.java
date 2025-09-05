package ObserverPattern;
import Datamodels.*;

/**
 * concrete Observer ส่งเมล์
 */
public class InventoryService implements OrderObserver {

    @Override
    public void update(Order order) {
        System.out.println("Inventory updated for order [orderId]"+order.orderId());
    }
    
}

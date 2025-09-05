package ObserverPattern;
import Datamodels.*;
import java.util.ArrayList;
import java.util.List;
/**subject แจ้งข่าว */

public class OrderProcessor {
    private final List<OrderObserver> Observer=new ArrayList<>();

    public void register(OrderObserver observer) {
        Observer.add(observer);
    }
    public void unregister(OrderObserver observer) {
        Observer.remove(observer);
    }
    private void notifyObservers (Order order){
        for (OrderObserver observer : Observer){
            observer.update(order);
        }
     }
     public void processOrder(Order order){
        System.out.println("\nProcessing order " + order.orderId() + "........");
        // 
        System.out.println("Order processed successfully.");
        // แจ้งเตือนผู้ติดตามทั้งหมด

        notifyObservers(order);
    }

}

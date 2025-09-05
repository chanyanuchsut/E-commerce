package ObserverPattern;
import Datamodels.*;

/**
 * interface ผู้สังเกตุการณ์
 */

public interface OrderObserver {
    void update(Order order);
    
}

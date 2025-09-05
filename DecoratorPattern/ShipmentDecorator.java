package DecoratorPattern;
import FactoryMethodPattern.Shipment;

/**
 * Abstract decorator ห่อ Shipment
 */

    abstract class ShipmentDecorator implements Shipment {
    protected Shipment wrappShipment;

    public ShipmentDecorator(Shipment wrappShipment) {
        this.wrappShipment = wrappShipment;
    }

    @Override
    public String getInfo() {
        return wrappShipment.getInfo();
    }

    @Override
    public double getCost() {
        return wrappShipment.getCost();
    }
    
}

package DecoratorPattern;
import FactoryMethodPattern.Shipment;
import Datamodels.*;

public class InsuranceDecorator extends ShipmentDecorator{
    private final Order order;

    public InsuranceDecorator(Shipment wrappShipment, Order order) {
        super(wrappShipment);
        this.order=order;
    }
    @Override
    public String getInfo() {
       return super.getInfo()+"+ Insurance";
    }

    @Override
    public double getCost() {
        return super.getCost()+(order.getTotalPrice()*0.10);
    }
}

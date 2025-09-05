package StrategyPattern;
import Datamodels.*;

public interface DiscountStrategy {
    double applyDiscount(Order order);
    
}

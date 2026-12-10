package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.config.ShippingPriceConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;
@Component
public class ExpressInternationalShipping implements ShippingCostCalculator {

    private final ShippingPriceConfig priceConfig;

    public ExpressInternationalShipping(ShippingPriceConfig priceConfig) {
        this.priceConfig = priceConfig;
    }

    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.INTERNATIONAL && r.speed() == Speed.EXPRESS;
    }

    public double calculate(ShippingRequest r) {
        return priceConfig.getInternationalExpressBaseCost() + priceConfig.getInternationalExpressCostPerKg() * r.weightKg();
    }

    @PostConstruct
    public void init() {
        System.out.println("ExpressInternationalShipping bean created");
    }
}

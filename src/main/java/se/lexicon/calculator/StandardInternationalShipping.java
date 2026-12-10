package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.config.ShippingPriceConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;
@Component
public class StandardInternationalShipping implements ShippingCostCalculator {

    private final ShippingPriceConfig priceConfig;

    public StandardInternationalShipping(ShippingPriceConfig priceConfig) {
        this.priceConfig = priceConfig;
    }


    @Override
    public boolean supports(ShippingRequest r) {

        return r.destination() == Destination.INTERNATIONAL && r.speed() == Speed.STANDARD;
    }

    @Override
    public double calculate(ShippingRequest r) {
        return priceConfig.getInternationalStandardBaseCost() + priceConfig.getInternationalStandardCostPerKg()* r.weightKg();
    }

    @PostConstruct
    public void init() {
        System.out.println("StandardInternationalShipping bean created");
    }
}

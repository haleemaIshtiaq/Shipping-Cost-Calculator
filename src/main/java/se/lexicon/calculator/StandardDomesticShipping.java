package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.config.ShippingPriceConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;
@Component

public class StandardDomesticShipping implements ShippingCostCalculator {
    private final ShippingPriceConfig priceConfig;

    public StandardDomesticShipping(ShippingPriceConfig priceConfig) {
        this.priceConfig = priceConfig;
    }


    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.DOMESTIC && r.speed() == Speed.STANDARD;
    }

    public double calculate(ShippingRequest r) {
        return priceConfig.getDomesticStandardBaseCost() + priceConfig.getDomesticStandardCostPerKg() * r.weightKg();
    }
    @PostConstruct
    public void init() {
        System.out.println("StandardDomesticShipping bean created");
    }
}
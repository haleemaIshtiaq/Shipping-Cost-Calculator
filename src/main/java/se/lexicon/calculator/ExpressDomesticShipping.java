package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class ExpressDomesticShipping implements ShippingCostCalculator {
    @Override
    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.DOMESTIC && r.speed() == Speed.EXPRESS;

    }

    @Override
    public double calculate(ShippingRequest r) {
        return 10 + 2.5 * r.weightKg();

    }

    @PostConstruct
    public void init() {
        System.out.println("ExpressDomesticShipping bean created");
    }
}

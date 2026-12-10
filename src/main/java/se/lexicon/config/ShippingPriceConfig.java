package se.lexicon.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ShippingPriceConfig {
    // Domestic Standard
    @Value("${shipping.domestic.standard.base-cost}")
    private double domesticStandardBaseCost;

    @Value("${shipping.domestic.standard.cost-per-kg}")
    private double domesticStandardCostPerKg;

    // Domestic Express
    @Value("${shipping.domestic.express.base-cost}")
    private double domesticExpressBaseCost;

    @Value("${shipping.domestic.express.cost-per-kg}")
    private double domesticExpressCostPerKg;

    // International Standard
    @Value("${shipping.international.standard.base-cost}")
    private double internationalStandardBaseCost;

    @Value("${shipping.international.standard.cost-per-kg}")
    private double internationalStandardCostPerKg;

    // International Express
    @Value("${shipping.international.express.base-cost}")
    private double internationalExpressBaseCost;

    @Value("${shipping.international.express.cost-per-kg}")
    private double internationalExpressCostPerKg;

    // Getter methods

    public double getDomesticStandardBaseCost() {
        return domesticStandardBaseCost;
    }

    public double getDomesticStandardCostPerKg() {
        return domesticStandardCostPerKg;
    }

    public double getDomesticExpressBaseCost() {
        return domesticExpressBaseCost;
    }

    public double getDomesticExpressCostPerKg() {
        return domesticExpressCostPerKg;
    }

    public double getInternationalStandardBaseCost() {
        return internationalStandardBaseCost;
    }

    public double getInternationalStandardCostPerKg() {
        return internationalStandardCostPerKg;
    }

    public double getInternationalExpressBaseCost() {
        return internationalExpressBaseCost;
    }

    public double getInternationalExpressCostPerKg() {
        return internationalExpressCostPerKg;
    }
}

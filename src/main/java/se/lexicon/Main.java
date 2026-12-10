package se.lexicon;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.calculator.ExpressInternationalShipping;
import se.lexicon.calculator.StandardDomesticShipping;
import se.lexicon.config.AnnotationAppConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCalculatorFactory;
import se.lexicon.service.ShippingCostCalculator;
import se.lexicon.service.ShippingService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Manual object creation (composition root)
        /*List<ShippingCostCalculator> calculators = List.of(
                new StandardDomesticShipping(),
                new ExpressInternationalShipping()
        );*/
       // ApplicationContext context = new AnnotationConfigApplicationContext(AnnotationAppConfig.class);
       //---------------Task 4--------------------
        // 1. Create an empty Spring IoC container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext();

        // 2. Activate the development profile
        context.getEnvironment().setActiveProfiles("dev");

        // 3. Register the main configuration class
        context.register(AnnotationAppConfig.class);

        // 4. Initialize the container, load properties,
        // create beans and inject dependencies
        context.refresh();

        // 5. Retrieve the ShippingService bean

        ShippingService shippingService = context.getBean(ShippingService.class);


        // ShippingCalculatorFactory factory = new ShippingCalculatorFactory(calculators);
        
        //ShippingService shippingService = new ShippingService(factory);

        ShippingRequest domesticStandardRequest = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 10.0);
        System.out.println("Shipping cost: " + shippingService.quote(domesticStandardRequest));

        ShippingRequest internationalExpressRequest = new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 15.0);
        System.out.println("Shipping cost: " + shippingService.quote(internationalExpressRequest));

        ShippingRequest lightDomesticRequest = new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 5.0);
        System.out.println("Shipping cost: " + shippingService.quote(lightDomesticRequest));

        ShippingRequest heavyInternationalExpressRequest = new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 20.0);
        System.out.println("Shipping cost: " + shippingService.quote(heavyInternationalExpressRequest));

        ShippingRequest domesticExpressRequest = new ShippingRequest(Destination.DOMESTIC, Speed.EXPRESS, 5.0);
        System.out.println("Shipping cost: " + shippingService.quote(domesticExpressRequest));

        ShippingRequest InternationalStandardRequest = new ShippingRequest(Destination.INTERNATIONAL, Speed.STANDARD, 5.0);
        System.out.println("Shipping cost: " + shippingService.quote(InternationalStandardRequest));
        context.close();
    }
}

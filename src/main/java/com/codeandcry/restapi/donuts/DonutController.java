package com.codeandcry.restapi.donuts;

import com.fasterxml.jackson.annotation.JsonView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping(value = "/api/{version}/donuts", version = "v1")
public class DonutController {

    private static final Logger log = LoggerFactory.getLogger(DonutController.class);

    private final JsonDataLoader loader;
    public DonutController(JsonDataLoader loader) {
        this.loader = loader;
    }

    @GetMapping("/summary")
    @JsonView(Views.Summary.class)
    public List<Donut> getSummary() {
        log.debug("Fetching Donuts with [summary] view");
        return loader.getDonuts();
    }

    @GetMapping("/public")
    @JsonView(Views.Public.class)
    public List<Donut> getPublic() {
        log.debug("Fetching Donuts with [public] view");
        return loader.getDonuts();
    }

    @GetMapping("/internal")
    @JsonView(Views.Internal.class)
    public List<Donut> getInternal() {
        log.debug("Fetching Donuts with [internal] view");
        return loader.getDonuts();
    }

    @GetMapping("/admin")
    @JsonView(Views.Admin.class)
    public List<Donut> getAdmin() {
        log.debug("Fetching Donuts with [admin] view");
        return loader.getDonuts();
    }

    @PostMapping
    @JsonView(Views.Summary.class)
    public Donut createDonut(@RequestBody @JsonView(Views.Summary.class) Donut donut) {
        log.info("Creating Donut Creation Request: {}", donut);

        log.info("Donut Type = {}", donut.type());
        log.info("Donut Price = {}", donut.price());

        log.info("  Glaze: {} (should be null - not in Summary view)", donut.glaze());
        log.info("  Toppings: {} (should be null - not in Summary view)", donut.toppings());
        log.info("  IsVegan: {} (should be false - not in Summary view)", donut.isVegan());
        log.info("  Calories: {} (should be null - not in Summary view)", donut.calories());
        log.info("  BakedAt: {} (should be null - not in Summary view)", donut.bakedAt());

        // Server generates the missing fields
        return new Donut(
                donut.type(),
                Donut.Glaze.CHOCOLATE,  // Server default
                List.of("sprinkles"),    // Server default
                donut.price(),
                false,                   // Server calculates
                300,                     // Server calculates
                LocalDateTime.now()      // Server sets timestamp
        );
    }
}

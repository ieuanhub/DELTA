package com.delta.circuit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configures the circuits available to the DELTA application.
 */
@Configuration
public class CircuitConfiguration {

    /**
     * Creates the default Monaco circuit.
     *
     * @return a Circuit object representing Monaco.
     */
    @Bean
    public Circuit monacoCircuit() {
        return new Circuit("Monaco", "Monaco", 78);
    }

}
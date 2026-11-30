package com.delta.simulation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RaceSimulatorTest {

    RaceSimulator simulator = new RaceSimulator();

    @Test 
    void testStartRace(){
        simulator.startRace();

        assertEquals("Running", simulator.raceStatus);
    }

    @Test 
    void testCannotStartRaceTwice(){
        simulator.startRace();
        simulator.startRace();

        assertEquals("Running", simulator.raceStatus);
    }

}

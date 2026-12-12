package com.delta.simulation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RaceSimulatorTest {

    RaceSimulator simulator = new RaceSimulator();

    @Test
    void testStartRace() {
        simulator.startRace();

        assertEquals("Running", simulator.raceStatus);
    }

    @Test
    void testCannotStartRaceTwice() {
        simulator.startRace();
        simulator.startRace();

        assertEquals("Running", simulator.raceStatus);
    }

    @Test
    void testCompleteLap() {
        simulator.startRace();
        simulator.completeLap();

        assertEquals(1, simulator.completedLaps);
        assertEquals(2, simulator.currentLap);
    }

    @Test
    void testRaceFinishesAfter78Laps() {
        simulator.startRace();
        for (int i = 0; i < 78; i++) {
            simulator.completeLap();
        }
        assertEquals(78, simulator.completedLaps);
        assertEquals(78, simulator.currentLap);
        assertEquals("Finished", simulator.raceStatus);
    }

    @Test
    void testCannotCompleteLapAfterRaceFinishes() {
        simulator.startRace();

        for (int i = 0; i < 78; i++) {
            simulator.completeLap();
        }

        simulator.completeLap();

        assertEquals(78, simulator.completedLaps);
        assertEquals(78, simulator.currentLap);
        assertEquals("Finished", simulator.raceStatus);
    }

    @Test
    void testCannotCompleteLapBeforeRaceStarts(){
        simulator.completeLap();

        assertEquals(0, simulator.completedLaps);
    }

}

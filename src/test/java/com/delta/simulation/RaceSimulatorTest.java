package com.delta.simulation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RaceSimulatorTest {

    RaceSimulator simulator = new RaceSimulator(78);

    @Test
    void testStartRace() {
        simulator.startRace();

        assertEquals("Running", simulator.getRaceStatus());
    }

    @Test
    void testCannotStartRaceTwice() {
        simulator.startRace();
        simulator.startRace();

        assertEquals("Running", simulator.getRaceStatus());
    }

    @Test
    void testCompleteLap() {
        simulator.startRace();
        simulator.completeLap();

        assertEquals(1, simulator.getCompletedLaps());
        assertEquals(2, simulator.getCurrentLap());
    }

    @Test
    void testRaceFinishesAfter78Laps() {
        simulator.startRace();
        for (int i = 0; i < 78; i++) {
            simulator.completeLap();
        }
        assertEquals(78, simulator.getCompletedLaps());
        assertEquals(78, simulator.getCurrentLap());
        assertEquals("Finished", simulator.getRaceStatus());
    }

    @Test
    void testCannotCompleteLapAfterRaceFinishes() {
        simulator.startRace();

        for (int i = 0; i < 78; i++) {
            simulator.completeLap();
        }

        simulator.completeLap();

        assertEquals(78, simulator.getCompletedLaps());
        assertEquals(78, simulator.getCurrentLap());
        assertEquals("Finished", simulator.getRaceStatus());
    }

    @Test
    void testCannotCompleteLapBeforeRaceStarts() {
        simulator.completeLap();

        assertEquals(0, simulator.getCompletedLaps());
        assertEquals(1, simulator.getCurrentLap());
        assertEquals("Not Started", simulator.getRaceStatus());
    }

    @Test
    void testEndRace() {
        simulator.startRace();
        simulator.endRace();

        assertEquals("Finished", simulator.getRaceStatus());
    }

    @Test
    void testCannotEndRaceBeforeStarting() {
        simulator.endRace();

        assertEquals("Not Started", simulator.getRaceStatus());
    }

    @Test
    void testRaceFinishesAfter52Laps() {
        RaceSimulator silverstoneSimulator = new RaceSimulator(52);
        silverstoneSimulator.startRace();
        for (int i = 0; i < 52; i++) {
            silverstoneSimulator.completeLap();
        }
        assertEquals(52, silverstoneSimulator.getCompletedLaps());
        assertEquals(52, silverstoneSimulator.getCurrentLap());
        assertEquals("Finished", silverstoneSimulator.getRaceStatus());
    }

}
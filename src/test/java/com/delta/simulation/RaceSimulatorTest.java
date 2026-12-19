package com.delta.simulation;
import com.delta.circuit.Circuit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests the behaviour of the RaceSimulator class.
 * Checks race starts, lap completion, race endings
 * and different configured race distances.
 */
public class RaceSimulatorTest {

    /** A race simulator configured for a 78-lap race. */
    RaceSimulator simulator = new RaceSimulator(new Circuit("Monaco", "Monaco", 78));
    /**
     * Checks that starting a race changes its status to Running.
     */
    @Test
    void testStartRace() {
        simulator.startRace();

        assertEquals("Running", simulator.getRaceStatus());
    }

    /**
     * Checks that starting an already running race
     * does not change its status.
     */
    @Test
    void testCannotStartRaceTwice() {
        simulator.startRace();
        simulator.startRace();

        assertEquals("Running", simulator.getRaceStatus());
    }

    /**
     * Checks that completing a lap updates the completed lap count
     * and advances the current lap.
     */
    @Test
    void testCompleteLap() {
        simulator.startRace();
        simulator.completeLap();

        assertEquals(1, simulator.getCompletedLaps());
        assertEquals(2, simulator.getCurrentLap());
    }

    /**
     * Checks that a 78-lap race finishes after all laps are completed.
     */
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

    /**
     * Checks that no additional laps can be completed
     * after the race has finished.
     */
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

    /**
     * Checks that laps cannot be completed before the race starts.
     */
    @Test
    void testCannotCompleteLapBeforeRaceStarts() {
        simulator.completeLap();

        assertEquals(0, simulator.getCompletedLaps());
        assertEquals(1, simulator.getCurrentLap());
        assertEquals("Not Started", simulator.getRaceStatus());
    }

    /**
     * Checks that manually ending a running race
     * changes its status to Finished.
     */
    @Test
    void testEndRace() {
        simulator.startRace();
        simulator.endRace();

        assertEquals("Finished", simulator.getRaceStatus());
    }

    /**
     * Checks that attempting to end a race before it starts
     * leaves its status unchanged.
     */
    @Test
    void testCannotEndRaceBeforeStarting() {
        simulator.endRace();

        assertEquals("Not Started", simulator.getRaceStatus());
    }

    /**
     * Checks that a race configured for 52 laps
     * finishes after completing all 52 laps.
     */
    @Test
    void testRaceFinishesAfter52Laps() {
        RaceSimulator silverstoneSimulator = new RaceSimulator(new Circuit("Silverstone", "United Kingdom", 52));        silverstoneSimulator.startRace();
        for (int i = 0; i < 52; i++) {
            silverstoneSimulator.completeLap();
        }
        assertEquals(52, silverstoneSimulator.getCompletedLaps());
        assertEquals(52, silverstoneSimulator.getCurrentLap());
        assertEquals("Finished", silverstoneSimulator.getRaceStatus());
    }

}

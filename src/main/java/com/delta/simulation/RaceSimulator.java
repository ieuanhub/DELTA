
package com.delta.simulation;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

/**
 * Manages the state and progress of a DELTA race simulation.
 * Handles race starts, lap completion and race endings.
 */
@Service
public class RaceSimulator {

    /** The lap the race is currently on. */
    private int currentLap = 1;

    /** The number of laps that have been completed. */
    private int completedLaps = 0;

    /** The total number of laps configured for the race. */
    private int totalLaps;

    /** The current status of the race. */
    private String raceStatus = "Not Started";

    /**
     * Completes a lap if the race is currently running.
     * Updates the completed lap count and finishes the race
     * when the configured total number of laps is reached.
     */
    public void completeLap() {
        if (completedLaps < totalLaps && raceStatus.equals("Running")) {
            completedLaps++;
            if (completedLaps == totalLaps) {
                raceStatus = "Finished";
            } else {
                currentLap++;
            }
        }
    }

    /**
     * Starts the race if it has not already started.
     */
    public void startRace() {
        if (raceStatus.equals("Not Started")) {
            raceStatus = "Running";
        }
    }

    /**
     * Retrieves the current race status.
     *
     * @return the current race status.
     */
    public String getRaceStatus() {
        return raceStatus;
    }

    /**
     * Retrieves the current lap number.
     *
     * @return the current lap number.
     */
    public int getCurrentLap() {
        return currentLap;
    }

    /**
     * Retrieves the configured total number of race laps.
     *
     * @return the total number of laps.
     */
    public int getTotalLaps() {
        return totalLaps;
    }

    /**
     * Retrieves the number of completed laps.
     *
     * @return the number of completed laps.
     */
    public int getCompletedLaps() {
        return completedLaps;
    }

    /**
     * Ends the race if it is currently running.
     */
    public void endRace() {
        if (raceStatus.equals("Running")) {
            raceStatus = "Finished";
        }
    }

    /**
     * Creates a race simulator with a specified total lap count.
     *
     * @param laps the total number of laps for the race.
     */
    public RaceSimulator(@Value("${delta.race.total-laps:78}") int laps) {
        totalLaps = laps;
    }
}

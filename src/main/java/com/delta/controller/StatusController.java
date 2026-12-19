
package com.delta.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Map;
import java.util.HashMap;
import com.delta.simulation.RaceSimulator;

/**
 * Handles HTTP requests for the DELTA backend.
 * Provides API endpoints for retrieving race information
 * and controlling the race simulation.
 */
@RestController
public class StatusController {

    /** The race simulator used to manage race progress and status. */
    private final RaceSimulator simulator;

    /**
     * Creates the controller and injects the race simulator.
     *
     * @param simulator the race simulator managed by Spring.
     */
    public StatusController(RaceSimulator simulator) {
        this.simulator = simulator;
    }

    /**
     * Checks whether the DELTA backend is running.
     *
     * @return a message confirming the backend is running.
     */
    @GetMapping("/api/status")
    public String getStatus() {
        return "DELTA backend is running!";
    }

    /**
     * Returns a greeting from the DELTA backend.
     *
     * @return a greeting message.
     */
    @GetMapping("/api/hello")
    public String getHello() {
        return "Hello from DELTA!";
    }

    /**
     * Retrieves general information about DELTA.
     *
     * @return a map containing the project name, type and status.
     */
    @GetMapping("/api/delta")
    public Map<String, String> getDeltaInfo() {
        Map<String, String> delta = new HashMap<>();
        delta.put("name", "DELTA");
        delta.put("type", "Race Strategy & Simulation");
        delta.put("status", "Online");
        return delta;
    }

    /**
     * Retrieves information about the current race.
     *
     * @return a map containing the track, race status and lap information.
     */
    @GetMapping("/api/race")
    public Map<String, Object> getRaceInfo() {
        Map<String, Object> race = new HashMap<>();
        race.put("track", "Monaco");
        race.put("raceStatus", simulator.getRaceStatus());
        race.put("currentLap", simulator.getCurrentLap());
        race.put("completedLaps", simulator.getCompletedLaps());
        race.put("totalLaps", simulator.getTotalLaps());
        return race;
    }

    /**
     * Starts the race simulation.
     */
    @PostMapping("/api/race/start")
    public void startRace() {
        simulator.startRace();
    }

    /**
     * Ends the race simulation.
     */
    @PostMapping("/api/race/end")
    public void endRace() {
        simulator.endRace();
    }

    /**
     * Completes the current lap of the race.
     */
    @PostMapping("/api/race/lap/complete")
    public void completeLap() {
        simulator.completeLap();
    }

}

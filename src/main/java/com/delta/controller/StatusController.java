package com.delta.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Map;
import java.util.HashMap;
import com.delta.simulation.RaceSimulator;

@RestController
public class StatusController {

    private final RaceSimulator simulator;
    public StatusController(RaceSimulator simulator){
        this.simulator = simulator;
    }

    @GetMapping("/api/status")
    public String getStatus() {
        return "DELTA backend is running!";
    }

    @GetMapping("/api/hello")
    public String getHello() {
        return "Hello from DELTA!";
    }

    @GetMapping("/api/delta")
    public Map<String, String> getDeltaInfo() {
        Map<String, String> delta = new HashMap<>();
        delta.put("name", "DELTA");
        delta.put("type", "Race Strategy & Simulation");
        delta.put("status", "Online");
        return delta;
    }

    @GetMapping("/api/race")
    public Map<String, Object> getRaceInfo() {
        Map<String, Object> race = new HashMap<>();
        race.put("track", "Monaco");
        race.put("raceStatus", simulator.getRaceStatus());
        race.put("currentLap", simulator.getCurrentLap());
        race.put("completedLaps", simulator.getCompletedLaps());
        race.put("totalLaps", 78);
        return race;
    }

    @PostMapping("/api/race/start")
    public void startRace(){
        simulator.startRace();
    }

    @PostMapping("/api/race/end")
    public void endRace(){
        simulator.endRace();
    }

    @PostMapping("/api/race/lap/complete")
    public void completeLap(){
        simulator.completeLap();
    }

}
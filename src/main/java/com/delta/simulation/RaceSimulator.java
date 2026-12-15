package com.delta.simulation;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

@Service
public class RaceSimulator {

    private int currentLap = 1;
    private int completedLaps = 0;
    private int totalLaps;
    private String raceStatus = "Not Started";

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

    public void startRace() {
        if (raceStatus.equals("Not Started")) {
            raceStatus = "Running";
        }
    }

    public String getRaceStatus(){
        return raceStatus;
    }

    public int getCurrentLap(){
        return currentLap;
    }

    public int getCompletedLaps(){
        return completedLaps;
    }

    public void endRace(){
        if (raceStatus.equals("Running")){
            raceStatus = "Finished";
        }
    }

    public RaceSimulator(@Value("${delta.race.total-laps:78}") int laps){
        totalLaps = laps;
    }
}
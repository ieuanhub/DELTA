package com.delta.simulation;

import org.springframework.stereotype.Service;

@Service
public class RaceSimulator {

    private int currentLap = 1;
    private int completedLaps = 0;
    private String raceStatus = "Not Started";

    public void completeLap() {
        if (completedLaps < 78 && raceStatus.equals("Running")) {
            completedLaps++;
            if (completedLaps == 78) {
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
}
package com.delta.circuit;

/**
 * Represents a Formula 1 circuit used in a DELTA race simulation.
 * Stores the circuit name, country and configured race lap count.
 */
public class Circuit {

    /** The name of the circuit. */
    private String name;

    /** The country where the circuit is located. */
    private String country;

    /** The total number of laps for a race at this circuit. */
    private int totalLaps;

    /**
     * Creates a circuit with its name, country and race lap count.
     *
     * @param name      the name of the circuit.
     * @param country   the country where the circuit is located.
     * @param totalLaps the configured race lap count.
     */
    public Circuit(String name, String country, int totalLaps) {
        this.name = name;
        this.country = country;
        this.totalLaps = totalLaps;
    }

    /**
     * Retrieves the circuit name.
     *
     * @return the circuit name.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the country where the circuit is located.
     *
     * @return the circuit's country.
     */
    public String getCountry() {
        return country;
    }

    /**
     * Retrieves the configured race lap count.
     *
     * @return the total number of laps.
     */
    public int getTotalLaps() {
        return totalLaps;
    }

}
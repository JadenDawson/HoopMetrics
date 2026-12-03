package org.csu.cpsc.hooptistics;

/**
 * Represents a basketball tryout candidate waiting in the evaluation queue,
 * including position, vertical leap measurement, and athletic readiness tier.
 */
public class Prospect {
    private final String prospectName;
    private final String position;
    private final double verticalInches;

    /**
     * Constructs a new {@code Prospect} with tryout profile data.
     *
     * @param prospectName   the candidate's full name
     * @param position       the candidate's primary court position
     * @param verticalInches the candidate's standing/running vertical leap in inches
     */
    public Prospect(String prospectName, String position, double verticalInches) {
        this.prospectName = prospectName;
        this.position = position;
        this.verticalInches = verticalInches;
    }

    /**
     * Returns the prospect's name.
     *
     * @return the prospect's name
     */
    public String getProspectName() {
        return prospectName;
    }

    /**
     * Returns the prospect's primary court position.
     *
     * @return the prospect's position
     */
    public String getPosition() {
        return position;
    }

    /**
     * Returns the prospect's vertical leap in inches.
     *
     * @return vertical leap in inches
     */
    public double getVerticalInches() {
        return verticalInches;
    }

    /**
     * Classifies the prospect into an athletic readiness tier based on vertical leap:
     * {@code "High-Upside"} for 34.0 inches or higher, {@code "Solid"} for 28.0 to
     * 33.9 inches, and {@code "Developmental"} below 28.0 inches.
     *
     * @return the prospect's tryout evaluation tier
     */
    public String getTryoutTier() {
        if (verticalInches >= 34.0) {
            return "High-Upside";
        } else if (verticalInches >= 28.0) {
            return "Solid";
        }
        return "Developmental";
    }

    /**
     * Formats the prospect's name, position, vertical leap, and evaluation tier.
     *
     * @return a formatted tryout prospect summary string
     */
    @Override
    public String toString() {
        return String.format("%s (%s) - %.1f\" vert [%s]",
                prospectName, position, verticalInches, getTryoutTier());
    }
}

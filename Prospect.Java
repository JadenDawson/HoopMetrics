package org.csu.cpsc.hooptistics;

public class Prospect {
    private final String prospectName;
    private final String position;
    private final double verticalInches;

    public Prospect(String prospectName, String position, double verticalInches) {
        this.prospectName = prospectName;
        this.position = position;
        this.verticalInches = verticalInches;
    }

    public String getProspectName() {
        return prospectName;
    }

    public String getPosition() {
        return position;
    }

    public double getVerticalInches() {
        return verticalInches;
    }

    /** Custom method: evaluates athletic readiness based on vertical leap. */
    public String getTryoutTier() {
        if (verticalInches >= 34.0) {
            return "High-Upside";
        } else if (verticalInches >= 28.0) {
            return "Solid";
        }
        return "Developmental";
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %.1f\" vert [%s]",
                prospectName, position, verticalInches, getTryoutTier());
    }
}

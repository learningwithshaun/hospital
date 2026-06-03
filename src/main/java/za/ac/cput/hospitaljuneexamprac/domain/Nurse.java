package za.ac.cput.hospitaljuneexamprac.domain;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("nurse")
public class Nurse extends Staff{
    private String nurseId;
    private String ward;
    private String shift;

    public Nurse() {
    }

    public Nurse(Builder builder) {
        super(builder);
        this.nurseId = builder.nurseId;
        this.ward = builder.ward;
        this.shift = builder.shift;
    }

    public String getNurseId() {
        return nurseId;
    }

    public String getWard() {
        return ward;
    }

    public String getShift() {
        return shift;
    }

    public void administerMeds() {
        // Implementation for administering medications
    }

    public static class Builder extends Staff.Builder{
        private String nurseId;
        private String ward;
        private String shift;

        @Override
        public Staff build() {
            return null;
        }
    }
}

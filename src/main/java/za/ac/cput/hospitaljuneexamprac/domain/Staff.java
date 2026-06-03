package za.ac.cput.hospitaljuneexamprac.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "staff")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "Staff_type")
public abstract class Staff {
    @Id
    private String staffId;
    private String name;
    private String location;

    //Do the relational code part

    public Staff(){

    }

    public Staff(Builder builder) {
        this.location = builder.location;
        this.name = builder.name;
        this.staffId = builder.staffId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public static abstract class Builder{
        private String staffId;
        private String name;
        private String location;

        public Builder setStaffId(String staffId){
            this.staffId = staffId;
            return this;
        }

        public Builder setName(String name){
            this.name = name;
            return this;
        }

        public Builder setLocation(String location){
            this.location = location;
            return this;
        }

        public abstract Staff build();
    }
}

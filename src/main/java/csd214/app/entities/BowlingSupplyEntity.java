package csd214.app.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("BowlingSupply")
public class BowlingSupplyEntity extends ProductEntity {

    @Column(name = "brand")
    private String brand;

    @Column(name = "maintenance_required")
    private boolean maintenanceRequired;

    @Column(name = "skill_level")
    private String skillLevel;   // beginner, intermediate, advanced

    // --- Constructors ---
    public BowlingSupplyEntity() {
        super();
    }

    public BowlingSupplyEntity(String name, double price, String brand, boolean maintenanceRequired, String skillLevel) {
        super(name, price);
        this.brand = brand;
        this.maintenanceRequired = maintenanceRequired;
        this.skillLevel = skillLevel;
    }

    // --- Getters & Setters ---
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public boolean isMaintenanceRequired() { return maintenanceRequired; }
    public void setMaintenanceRequired(boolean maintenanceRequired) { this.maintenanceRequired = maintenanceRequired; }

    public String getSkillLevel() { return skillLevel; }
    public void setSkillLevel(String skillLevel) { this.skillLevel = skillLevel; }

    @Override
    public String toString() {
        return "BowlingSupplyEntity{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", price=" + getPrice() +
                ", brand='" + brand + '\'' +
                ", maintenanceRequired=" + maintenanceRequired +
                ", skillLevel='" + skillLevel + '\'' +
                '}';
    }
}
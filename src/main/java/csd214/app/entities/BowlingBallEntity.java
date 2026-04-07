package csd214.app.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("BowlingBall")
public class BowlingBallEntity extends BowlingSupplyEntity {

    @Column(name = "weight")
    private int weight; // 6-16 lbs

    @Column(name = "color")
    private String color;

    @Column(name = "coverstock")
    private String coverstock; // plastic, urethane, reactive resin, hybrid

    @Column(name = "core")
    private String core; // symmetrical, asymmetrical

    // --- Constructors ---
    public BowlingBallEntity() {
        super();
    }

    public BowlingBallEntity(String name, double price, String brand, boolean maintenanceRequired,
                             String skillLevel, int weight, String color, String coverstock, String core) {
        super(name, price, brand, maintenanceRequired, skillLevel);
        this.weight = weight;
        this.color = color;
        this.coverstock = coverstock;
        this.core = core;
    }

    // --- Getters & Setters ---
    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getCoverstock() { return coverstock; }
    public void setCoverstock(String coverstock) { this.coverstock = coverstock; }

    public String getCore() { return core; }
    public void setCore(String core) { this.core = core; }

    @Override
    public String toString() {
        return "BowlingBallEntity{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", price=" + getPrice() +
                ", brand='" + getBrand() + '\'' +
                ", maintenanceRequired=" + isMaintenanceRequired() +
                ", skillLevel='" + getSkillLevel() + '\'' +
                ", weight=" + weight +
                ", color='" + color + '\'' +
                ", coverstock='" + coverstock + '\'' +
                ", core='" + core + '\'' +
                '}';
    }
}
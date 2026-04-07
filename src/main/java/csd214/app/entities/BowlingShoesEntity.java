package csd214.app.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("BowlingShoes")
public class BowlingShoesEntity extends BowlingSupplyEntity {

    @Column(name = "shoe_size")
    private int shoeSize;

    @Column(name = "color")
    private String color;

    @Column(name = "sole")
    private String sole; // left or right-handed sole

    @Column(name = "main_material")
    private String mainMaterial; // synthetic leather, mesh, canvas, full leather

    // --- Constructors ---
    public BowlingShoesEntity() {
        super();
    }

    public BowlingShoesEntity(String name, double price, String brand, boolean maintenanceRequired,
                              String skillLevel, int shoeSize, String color, String sole, String mainMaterial) {
        super(name, price, brand, maintenanceRequired, skillLevel);
        this.shoeSize = shoeSize;
        this.color = color;
        this.sole = sole;
        this.mainMaterial = mainMaterial;
    }

    // --- Getters & Setters ---
    public int getShoeSize() { return shoeSize; }
    public void setShoeSize(int shoeSize) { this.shoeSize = shoeSize; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getSole() { return sole; }
    public void setSole(String sole) { this.sole = sole; }

    public String getMainMaterial() { return mainMaterial; }
    public void setMainMaterial(String mainMaterial) { this.mainMaterial = mainMaterial; }

    @Override
    public String toString() {
        return "BowlingShoesEntity{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", price=" + getPrice() +
                ", brand='" + getBrand() + '\'' +
                ", maintenanceRequired=" + isMaintenanceRequired() +
                ", skillLevel='" + getSkillLevel() + '\'' +
                ", shoeSize=" + shoeSize +
                ", color='" + color + '\'' +
                ", sole='" + sole + '\'' +
                ", mainMaterial='" + mainMaterial + '\'' +
                '}';
    }
}

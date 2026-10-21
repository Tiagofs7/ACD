class Vehicle {
    private int passengers;
    private double fuelCap;
    private double mpg;
 
    public Vehicle(int p, double fc, double m) {
        this.passengers = p;
        this.fuelCap = fc;
        this.mpg = m;
}
    public int getPassengers() {
        return passengers;
}
    public void setPassengers(int p) {
        this.passengers = p;
}
    public double getFuelCap() {
        return fuelCap;
}
    public void setFuelCap(double fc) {
        this.fuelCap = fc;
}
    public double getMpg() {
        return mpg;
}
    public void setMpg(double m) {
        this.mpg = m;
}
    @Override
    public String toString() {
        return "Passageiros: " + passengers +
               ", Combustível: " + fuelCap +
               ", Consumo: " + mpg;
 }
}
class Truck extends Vehicle {
    private double cargoCap;
 
    public Truck(int p, double fc, double m, double cc) {
        super(p, fc, m);
        this.cargoCap = cc;
    }
    public double getCargoCap() {
        return cargoCap;
    }
    public void setCargoCap(double cc) {
        this.cargoCap = cc;
    }
    @Override
    public String toString() {
        return super.toString() + ", Carga: " + cargoCap;
    }
}
class OffRoad extends Vehicle {
    private double groundClearance;
 
    public OffRoad(int p, double fc, double m, double gc) {
        super(p, fc, m);
        this.groundClearance = gc;
    }
    public double getGroundClearance() {
        return groundClearance;
    }
    public void setGroundClearance(double gc) {
        this.groundClearance = gc;
    }
    @Override
    public String toString() {
        return super.toString() + ", Altura do solo: " + groundClearance;
 }
}
 
public class Heranca {
    public static void main(String[] args) {
        Truck truckObj = new Truck(2, 200.0, 7.5, 8000.0);
        OffRoad offRoadObj = new OffRoad(4, 60.0, 12.0, 35.5);
 
        System.out.println("--- Dados dos veículos ---");
        System.out.println(truckObj);
        System.out.println(offRoadObj);
 
        truckObj.setCargoCap(9000);
        System.out.println("Nova capacidade de carga: " + truckObj.getCargoCap());
 
        offRoadObj.setGroundClearance(40);
        System.out.println("Nova altura do solo: " + offRoadObj.getGroundClearance());
    }
}

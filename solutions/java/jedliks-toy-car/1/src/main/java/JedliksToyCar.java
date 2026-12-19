public class JedliksToyCar {
    private int startMeter = 0;
    private int startBattery = 100;
    private String distance = "Driven %d meters";
    private String battery = "Battery at %d%%";
    
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        return String.format(this.distance, this.startMeter);
    }

    public String batteryDisplay() {
        return String.format(this.battery, this.startBattery);
    }

    public void drive() {
        if(this.startBattery < 1) {
            this.battery = "Battery empty";
        } else {
            this.startBattery -= 1;
        }
        if(this.startMeter >= 2000) {
            this.distance = "Driven 2000 meters";
        } else {
            this.startMeter += 20;
        }

    }
}

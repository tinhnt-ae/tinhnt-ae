public class CarsAssemble {
    private static int CAR_PER_HOUR = 221;
    public double productionRatePerHour(int speed) {
        int CAR_PER_RATE = speed * CAR_PER_HOUR;
        switch (speed) {
            case 10:
                return CAR_PER_RATE * 0.77;
            case 9:
                return CAR_PER_RATE * 0.8;
            case 5: case 6: case 7: case 8:
                return CAR_PER_RATE * 0.9;
            default:
                return CAR_PER_RATE;
        }
    }

    public int workingItemsPerMinute(int speed) {
        return (int) this.productionRatePerHour(speed) / 60;
    }
}

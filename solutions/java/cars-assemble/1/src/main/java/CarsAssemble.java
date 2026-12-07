public class CarsAssemble {
    int taxaProd = 221;
    public double productionRatePerHour(int speed) {
        if (speed >=5 && speed <= 8){
            return (speed * taxaProd) * 0.9;
        }
        if (speed == 9){
            return (speed *taxaProd ) * 0.8;
        }
        if (speed == 10) {
            return (speed *taxaProd) * 0.77;
        }
        return speed * taxaProd;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed) / 60) ;
    }
}

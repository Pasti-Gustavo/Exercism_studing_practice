import java.lang.Integer;
class ProductionRemoteControlCar implements RemoteControlCar , Comparable<ProductionRemoteControlCar>{
    private int distanceDriven = 0;
    private int numberOfVictories;

    public ProductionRemoteControlCar(){
        this.distanceDriven = distanceDriven;
        this.numberOfVictories = numberOfVictories;
    }
    @Override
    public void drive() {
        distanceDriven += 10;
    }

    @Override
    public int getDistanceTravelled() {
        return distanceDriven;
    }

    public int getNumberOfVictories() {
        return numberOfVictories;
    }

    public void setNumberOfVictories(int numberOfVictories) {
        this.numberOfVictories = numberOfVictories;
    }

    @Override
    public int compareTo(ProductionRemoteControlCar otherPrdCar ) {
        return Integer.compare(otherPrdCar.getNumberOfVictories(), this.getNumberOfVictories());
    }
}

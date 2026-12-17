class NeedForSpeed {
    private int speed ;
    private int batteryDrain;
    private int distanceDriven = 0;
    private int batteryStatus;
    
    public int getBatteryStatus(){
        return batteryStatus;
    }
    public int getBatteryDrain(){
        return batteryDrain;
    }
    public int getSpeed(){
        return speed;
    }
// TAREFA UM MÉTODO PARA CRIAR O CARRO COM DOIS PARAMETROS
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
        this.batteryStatus = 100 ;
    }
    
//CHECA E RETORNA SE A BATERIA ESTÁ DRENADA 
    
    public boolean batteryDrained() {
        if (batteryStatus < batteryDrain){
            return true;
        }else{
            return false;
        }
    }
    
// RETORNAR A DISTANCIA PERCORRIDA
    
    public int distanceDriven() {
        return distanceDriven;
    }
    
//DRIVE ATUALIZA A BATERIA E DISTANCIA PERCORRIDA DEPOIS DO RESULDO DE BATTERY DRAINED
    
    public void drive() {
        if (batteryDrained()){
            
        }else{
            this.distanceDriven += this.speed;
            this.batteryStatus -= this.batteryDrain;
        }        
    }
// retorna um carro nitro speed = 50 battery drain 4
    public static NeedForSpeed nitro() {
        var nitroCar = new NeedForSpeed(50 , 4);
        return nitroCar;
    }
}

class RaceTrack {
    private int distance;
    RaceTrack(int distance) {
        this.distance = distance;
    }
//verifica se um carro consegue terminar a corrida
    public boolean canFinishRace(NeedForSpeed car) {
        if((car.getBatteryStatus()/car.getBatteryDrain())* car.getSpeed() - distance + car.distanceDriven() >= 0){
            return true;
        }else{
            return false;
        }
    }
}

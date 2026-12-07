public class Lasagna {
    public int expectedTime = 40;
    public int minutesIn;
    public int camadas;  
    public int expectedMinutesInOven(){
        return expectedTime;
    }

    public int remainingMinutesInOven(int minutesIn){
        return (expectedMinutesInOven () - minutesIn);
    }

    public int preparationTimeInMinutes(int camadas){
        return camadas * 2;
    }

    public int totalTimeInMinutes(int camadas, int minutesIn ){
        
        return preparationTimeInMinutes(camadas) + minutesIn;         
    }
   
} 

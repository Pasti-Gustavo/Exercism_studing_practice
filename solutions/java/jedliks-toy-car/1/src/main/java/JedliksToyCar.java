public class JedliksToyCar {
    StringBuilder distanceMessage = new StringBuilder();
    StringBuilder batteryMessage = new StringBuilder();
    private int distance = 0;
    private int battery = 100;
    String batteryEmpty ="Battery empty";
    //TAREFA 1 ###########################################################
    
    public static JedliksToyCar buy() { 
        JedliksToyCar car = new JedliksToyCar();
        return car;
    }
    
    //TAREFA 2 ##########################################################
    
    public String distanceDisplay() {
        
        distanceMessage.append("Driven ");
        distanceMessage.append(String.valueOf(distance));
        distanceMessage.append(" meters");
        return distanceMessage.toString();
    }

    //TAREFA 3 ###########################################################

    public String batteryDisplay() {
        if (battery == 0){
            return batteryEmpty;
        }else{
            batteryMessage.append("Battery at ");
            batteryMessage.append(String.valueOf(battery));
            batteryMessage.append("%");   
        }
        return batteryMessage.toString();
    }

    public void drive() {
        //TAREFA 6 IMPEDIR A DIREÇÃO DO CARRO SEM BATERIA
        if (battery == 0){
            System.out.println(batteryEmpty);
        }else{
            //TAREFA 4 ATUALIZAR OS METROS PERCORRIDOS
            distance += 20;

            //TAREFA 5 ATUALIZAR A PORCENTAGEM (-1 A CADA 20 METROS)
            battery -= 1;    
        }  
    }
}

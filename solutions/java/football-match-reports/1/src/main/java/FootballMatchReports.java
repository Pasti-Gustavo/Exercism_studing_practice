public class FootballMatchReports { 
    public static String onField(int shirtNum) {
        String description = "invalid";
        switch (shirtNum) {
            case 1:
                description ="goalie";    
                return description;
                
            case 2:
                description ="left back";    
                return description;
                
            case 3:
                description ="center back";    
                return description;
                
            case 4:
                description ="center back";    
                return description;
                
            case 5:
                description ="right back";    
                return description;
                
            case 6:
                description ="midfielder";    
                return description;
                
            case 7:
                description ="midfielder";    
                return description;
                
            case 8:
                description ="midfielder";    
                return description;
                
            case 9:
                description ="left wing";    
                return description;
                
            case 10:
                description ="striker";    
                return description;
                
            case 11:
                description ="right wing";    
                return description;
                
            default:
                return description;
        }    
    }
}

class AnnalynsInfiltration {
    boolean knightIsAwake = true;
    boolean prisonerIsAwake = false;
    boolean archerIsAwake = true;
    boolean petDogIsPresent =true;
    
    public static boolean canFastAttack(boolean knightIsAwake){
        if(knightIsAwake){
            return false;
        }
        return true;    
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        if (knightIsAwake || archerIsAwake || prisonerIsAwake){
            return true;
        }
        else{
            return false;
        }
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        if (!archerIsAwake && prisonerIsAwake){
            return true;
        }
        else{
            return false;
        }
    } 

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        if (petDogIsPresent && !archerIsAwake){
            return true;
        }
        if (prisonerIsAwake){
            if (!knightIsAwake && !archerIsAwake){
                return true;
            }
        }
        return false;
    }
}

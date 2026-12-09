
class BirdWatcher {
    private final int[] birdsPerDay;
    
    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int[] birdsLastWeek = {0,2,5,3,7,8,4};
        return birdsLastWeek;
    }

    public int getToday() {
        int todayBirds = this.birdsPerDay[this.birdsPerDay.length-1];
        return todayBirds;
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[this.birdsPerDay.length-1]++;
    }

    public boolean hasDayWithoutBirds() {
        for (int i =0 ; i<this.birdsPerDay.length ; i++){
            if (this.birdsPerDay[i] == 0){
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int countBirds =0;
        int daaysForCount = Math.min(numberOfDays,this.birdsPerDay.length);
        /*Math.min(valor,valor) método da Math que retorna o menor dos valores 
        atribuidos para não ultrpassar o length do Array "birdsPerDay"*/
        for (int p = 0; p < daaysForCount ;p++){
            countBirds+=this.birdsPerDay[p];
        }
        return countBirds;
    }

    public int getBusyDays() {
        int busyDays = 0;
        for (int count : this.birdsPerDay){
            if (count >= 5){
                busyDays+=1; 
            }
        }
        return busyDays;
    }
}

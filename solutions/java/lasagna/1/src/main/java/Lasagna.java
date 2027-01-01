public class Lasagna {
        public int expectedMinutesInOven(){
            return 40;
     }
         public int remainingMinutesInOven(int                             actualMinutes){
             int result =(expectedMinutesInOven()-actualMinutes);
            return result;
         }
        public int preparationTimeInMinutes(int layers){
        int result = (layers * 2 );
        return result;
        }
        public int totalTimeInMinutes(int layers, int mins){
    int total = (preparationTimeInMinutes(layers) + mins);
    return total;
        }
}

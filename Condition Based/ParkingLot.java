public class ParkingLot {

    public static int calculateParkingLot(int hours, int minutes) {
       
        if (hours < 0) {
            return -1;              
        }
        if (minutes < 0 || minutes > 59) {
            return -2;             
        }

        
        int totalMinutes = hours * 60 + minutes;

        if (totalMinutes <= 15) {
            return 0;              
        } else if (totalMinutes <= 120) {
            return 5;               
        } else if (totalMinutes <= 300) {
            return 10;              
        } else {
          
            int extraFullHours = (totalMinutes - 300) / 60;
            return 10 + extraFullHours;
        }
    }

    public static void main(String[] args) {
        System.out.println( "Dollars charged = $"+ calculateParkingLot(1, 25));  
        System.out.println( "Dollars charged = $"+ calculateParkingLot(0, 30));   
        System.out.println( "Dollars charged = $"+ calculateParkingLot(-1, 10));  
        System.out.println( "Dollars charged= $"+ calculateParkingLot(2, 60));   
        System.out.println( "Dollars charged = $"+ calculateParkingLot(8, 59));   
    }
}
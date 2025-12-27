import java.util.List;
import java.util.Scanner;

class BookingSystem{
    public static void main(String[] args) {
        Show show = new Show("Moring_Show_03", "Dhurandhar", 50);

        boolean run = true;

        while (run) {
            System.out.println("Available Seats");
            List<Seat> seats = show.getSeats();
            for(Seat seat : seats){
                if (seat.getStatus() == SeatStatus.AVAILABLE) {
                    System.out.println("Seat Id: " + seat.toString());
                }
            }
            System.out.println("Type \"exit\" to exit");

            System.out.println("Enter the seat id you want");
            Scanner sc = new Scanner(System.in);

            String seatId = sc.nextLine();

            for(Seat seat : seats){
                if(seat.toString().equals(seatId)){
                    if(seat.book()){
                        System.out.println("Seat with seatId "+seatId+" is booked");
                    }
                    else{
                        System.out.println("Seat with seatId "+seatId+" is booked by others");
                    }
                    break;
                }
            }

            if(seatId.equals("exit")){
                run = false;
            }

        }
    }
}
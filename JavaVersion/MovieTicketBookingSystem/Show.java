import java.util.ArrayList;
import java.util.List;

class Show{
    private String showId;
    private String movieName;
    private List<Seat> seats;

    public Show(String showId, String movieName, int numSeats){
        this.showId = showId;
        this.movieName = movieName;
        this.seats = new ArrayList<>();

        for(int i = 0; i < numSeats; i++){
            seats.add(new Seat("S" + i));
        }
    }

    public List<Seat> getSeats(){
        return seats;
    }
}
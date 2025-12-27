class Seat{
    private String seatId;
    private SeatStatus seatStatus = SeatStatus.AVAILABLE;

    public Seat(String seatId){
        this.seatId = seatId;
    }

    public SeatStatus getStatus(){
        return seatStatus;
    }

    public String toString(){
        return seatId;
    }

    public synchronized boolean book(){
        if(seatStatus == SeatStatus.AVAILABLE){
            seatStatus = SeatStatus.BOOKED;
            return true;
        }
        return false;
    }
}
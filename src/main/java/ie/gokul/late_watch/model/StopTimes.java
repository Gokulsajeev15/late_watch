package ie.gokul.late_watch.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
@Entity
@IdClass(StoptimeID.class)
class StopTimes {
    @Id
    private String tripid;
    private int stopId;
    @Id 
    private int stopSequence;

    private int arrivalTime;
    private int departureTime;
    public String getTripid() {
        return tripid;
    }
    public void setTripid(String tripid) {
        this.tripid = tripid;
    }
    public int getStopId() {
        return stopId;
    }
    public void setStopId(int stopId) {
        this.stopId = stopId;
    }
    public int getStopSequence() {
        return stopSequence;
    }
    public void setStopSequence(int stopSequence) {
        this.stopSequence = stopSequence;
    }
    public int getArrivalTime() {
        return arrivalTime;
    }
    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public int getDepartureTime() {
        return departureTime;
    }
    public void setDepartureTime(int departureTime) {
        this.departureTime = departureTime;
    }
}
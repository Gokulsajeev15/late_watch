package ie.gokul.late_watch.model;
import java.io.Serializable;

public class StoptimeID implements Serializable{
    private String tripid;
    private int stopSequence;


    public String getTripid() {
        return tripid;
    }
    public void setTripid(String tripid) {
        this.tripid = tripid;
    }
    public int getStopSequence() {
        return stopSequence;
    }
    public void setStopSequence(int stopSequence) {
        this.stopSequence = stopSequence;
    }
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((tripid == null) ? 0 : tripid.hashCode());
        result = prime * result + stopSequence;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        StoptimeID other = (StoptimeID) obj;
        if (tripid == null) {
            if (other.tripid != null)
                return false;
        } else if (!tripid.equals(other.tripid))
            return false;
        if (stopSequence != other.stopSequence)
            return false;
        return true;
    }
   
}

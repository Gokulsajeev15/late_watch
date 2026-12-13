package ie.gokul.late_watch.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Stops {
    @Id
    private String id;
    private String stopCode;
    private String stopName;
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getStopCode() {
        return stopCode;
    }
    public void setStopCode(String stopCode) {
        this.stopCode = stopCode;
    }
    public String getStopName() {
        return stopName;
    }
    public void setStopName(String stopName) {
        this.stopName = stopName;
    }
}

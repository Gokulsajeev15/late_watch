package ie.gokul.late_watch.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Routes {
    @Id
    private String id;
    private String shortName;
    private String longName;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getShortName() {
        return shortName;
    }
    public void setShortName(String shortName) {
        this.shortName = shortName;
    }
    public String getLongName() {
        return longName;
    }
    public void setLongName(String longName) {
        this.longName = longName;
    }
}

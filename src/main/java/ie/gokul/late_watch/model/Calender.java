package ie.gokul.late_watch.model;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
@Entity
public class Calender {
    @Id
    private String serviceId;
    private int monday;
    private int tuesday;
    private int wednesday;
    private int thursday;
    private int friday;
    private int saturday;
    private int sunday;

    private String startdate;
    private String enddate;
    public String getServiceId() {
        return serviceId;
    }
    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }
    public int getMonday() {
        return monday;
    }
    public void setMonday(int monday) {
        this.monday = monday;
    }
    public int getTuesday() {
        return tuesday;
    }
    public void setTuesday(int tuesday) {
        this.tuesday = tuesday;
    }
    public int getWednesday() {
        return wednesday;
    }
    public void setWednesday(int wednesday) {
        this.wednesday = wednesday;
    }
    public int getThursday() {
        return thursday;
    }
    public void setThursday(int thursday) {
        this.thursday = thursday;
    }
    public int getFriday() {
        return friday;
    }
    public void setFriday(int friday) {
        this.friday = friday;
    }
    public int getSaturday() {
        return saturday;
    }
    public void setSaturday(int saturday) {
        this.saturday = saturday;
    }
    public int getSunday() {
        return sunday;
    }
    public void setSunday(int sunday) {
        this.sunday = sunday;
    }
    public String getStartdate() {
        return startdate;
    }
    public void setStartdate(String startdate) {
        this.startdate = startdate;
    }
    public String getEnddate() {
        return enddate;
    }
    public void setEnddate(String enddate) {
        this.enddate = enddate;
    }

    
    
}
    

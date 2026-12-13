package ie.gokul.late_watch.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity

public class Trips {
    @Id
    private String id;
    private String routeId;
    private String serviceId;
    
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getRouteId() {
        return routeId;
    }
    public void setRouteId(String routeId) {
        this.routeId = routeId;
    }
    public String getServiceId() {
        return serviceId;
    }
    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }
}

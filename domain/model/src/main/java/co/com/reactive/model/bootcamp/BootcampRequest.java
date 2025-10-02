package co.com.reactive.model.bootcamp;

import java.util.List;

public class BootcampRequest {

    private String name;
    private String description;
    private String dateLauncher;
    private Integer duration;
    private List<Long> capacitiesIds;

    public BootcampRequest(String name, String description, String dateLauncher, Integer duration, List<Long> capacitiesIds) {
        this.name = name;
        this.description = description;
        this.dateLauncher = dateLauncher;
        this.duration = duration;
        this.capacitiesIds = capacitiesIds;
    }

    public BootcampRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDateLauncher() {
        return dateLauncher;
    }

    public void setDateLauncher(String dateLauncher) {
        this.dateLauncher = dateLauncher;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public List<Long> getCapacitiesIds() {
        return capacitiesIds;
    }

    public void setCapacitiesIds(List<Long> capacitiesIds) {
        this.capacitiesIds = capacitiesIds;
    }
}

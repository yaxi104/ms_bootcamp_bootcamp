package co.com.reactive.model.bootcamp;

import java.time.LocalDateTime;

public class Bootcamp {

    private Long id;
    private String name;
    private String description;
    private LocalDateTime dateLauncher;
    private Integer duration;

    public Bootcamp(Long id, String name, String description, LocalDateTime dateLauncher, Integer duration) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.dateLauncher = dateLauncher;
        this.duration = duration;
    }

    public Bootcamp() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getDateLauncher() {
        return dateLauncher;
    }

    public void setDateLauncher(LocalDateTime dateLauncher) {
        this.dateLauncher = dateLauncher;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}

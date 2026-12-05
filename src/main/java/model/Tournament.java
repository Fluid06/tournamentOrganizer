package model;

import java.time.LocalDate;

public class Tournament {

    private int id;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer prizePool;

    public Tournament() {
    }

    public Tournament(int id, String name, LocalDate startDate, LocalDate endDate, Integer prizePool) {
        this.id = id;
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.prizePool = prizePool;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Integer getPrizePool() {
        return prizePool;
    }

    public void setPrizePool(Integer prizePool) {
        this.prizePool = prizePool;
    }

    @Override
    public String toString() {
        return id + " - " + name + " (" + startDate + " .. " + endDate + ")";
    }
}

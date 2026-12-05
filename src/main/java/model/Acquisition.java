package model;

import java.time.LocalDate;

public class Acquisition {

    private int id;
    private int personId;
    private int teamId;
    private LocalDate acquisitionDate;
    private LocalDate acquisitionEndDate;

    public Acquisition() {
    }

    public Acquisition(int id, int personId, int teamId, LocalDate acquisitionDate, LocalDate acquisitionEndDate) {
        this.id = id;
        this.personId = personId;
        this.teamId = teamId;
        this.acquisitionDate = acquisitionDate;
        this.acquisitionEndDate = acquisitionEndDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPersonId() {
        return personId;
    }

    public void setPersonId(int personId) {
        this.personId = personId;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public LocalDate getAcquisitionDate() {
        return acquisitionDate;
    }

    public void setAcquisitionDate(LocalDate acquisitionDate) {
        this.acquisitionDate = acquisitionDate;
    }

    public LocalDate getAcquisitionEndDate() {
        return acquisitionEndDate;
    }

    public void setAcquisitionEndDate(LocalDate acquisitionEndDate) {
        this.acquisitionEndDate = acquisitionEndDate;
    }

    @Override
    public String toString() {
        return id + " osoba=" + personId + " tým=" + teamId
                + " " + acquisitionDate + " -> " + acquisitionEndDate;
    }
}

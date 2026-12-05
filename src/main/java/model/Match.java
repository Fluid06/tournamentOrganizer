package model;

import java.time.OffsetDateTime;

public class Match {

    private int id;
    private int tournamentId;
    private int phaseId;
    private Integer team1Id;
    private Integer team2Id;
    private Integer team1Score;
    private Integer team2Score;
    private OffsetDateTime dateTime;

    public Match() {
    }

    public Match(int id, int tournamentId, int phaseId, Integer team1Id, Integer team2Id,
                 Integer team1Score, Integer team2Score, OffsetDateTime dateTime) {
        this.id = id;
        this.tournamentId = tournamentId;
        this.phaseId = phaseId;
        this.team1Id = team1Id;
        this.team2Id = team2Id;
        this.team1Score = team1Score;
        this.team2Score = team2Score;
        this.dateTime = dateTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(int tournamentId) {
        this.tournamentId = tournamentId;
    }

    public int getPhaseId() {
        return phaseId;
    }

    public void setPhaseId(int phaseId) {
        this.phaseId = phaseId;
    }

    public Integer getTeam1Id() {
        return team1Id;
    }

    public void setTeam1Id(Integer team1Id) {
        this.team1Id = team1Id;
    }

    public Integer getTeam2Id() {
        return team2Id;
    }

    public void setTeam2Id(Integer team2Id) {
        this.team2Id = team2Id;
    }

    public Integer getTeam1Score() {
        return team1Score;
    }

    public void setTeam1Score(Integer team1Score) {
        this.team1Score = team1Score;
    }

    public Integer getTeam2Score() {
        return team2Score;
    }

    public void setTeam2Score(Integer team2Score) {
        this.team2Score = team2Score;
    }

    public OffsetDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(OffsetDateTime dateTime) {
        this.dateTime = dateTime;
    }

    @Override
    public String toString() {
        return id + " turnaj=" + tournamentId + " kolo=" + phaseId
                + " " + team1Id + " vs " + team2Id
                + " (" + team1Score + ":" + team2Score + ") " + dateTime;
    }
}

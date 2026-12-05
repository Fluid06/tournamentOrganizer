package model;

import java.time.LocalDate;

public class TournamentTeam {

    private int tournamentId;
    private int teamId;
    private LocalDate registrationDate;

    public TournamentTeam() {
    }

    public TournamentTeam(int tournamentId, int teamId, LocalDate registrationDate) {
        this.tournamentId = tournamentId;
        this.teamId = teamId;
        this.registrationDate = registrationDate;
    }

    public int getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(int tournamentId) {
        this.tournamentId = tournamentId;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    @Override
    public String toString() {
        return "turnaj " + tournamentId + ", tým " + teamId + ", registrace " + registrationDate;
    }
}

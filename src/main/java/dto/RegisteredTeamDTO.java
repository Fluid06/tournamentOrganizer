package dto;

import java.time.LocalDate;

public record RegisteredTeamDTO(
        int tournamentId,
        int teamId,
        String teamName,
        LocalDate registrationDate,
        String managerFirstName,
        String managerLastName
) {
}

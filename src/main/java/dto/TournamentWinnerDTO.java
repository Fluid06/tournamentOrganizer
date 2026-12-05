package dto;

public record TournamentWinnerDTO(
        int tournamentId,
        String tournamentName,
        int winnerTeamId,
        String winnerTeamName,
        Integer prizePool,
        int winnerScore,
        int loserScore
) {
}

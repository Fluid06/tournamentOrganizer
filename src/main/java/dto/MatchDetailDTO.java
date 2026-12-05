package dto;

import java.time.OffsetDateTime;

public record MatchDetailDTO(
        int id,
        String phaseName,
        String team1Name,
        String team2Name,
        Integer team1Score,
        Integer team2Score,
        OffsetDateTime dateTime
) {
}

package dto;

import java.time.LocalDate;

public record AcquisitionHistoryDTO(
        int id,
        int personId,
        int teamId,
        String teamName,
        LocalDate acquisitionDate,
        LocalDate acquisitionEndDate
) {
}

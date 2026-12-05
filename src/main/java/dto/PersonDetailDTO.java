package dto;

import java.time.LocalDate;

public record PersonDetailDTO(
        int id,
        Long gameUid,
        String nickname,
        String firstName,
        String lastName,
        String email,
        LocalDate birthDate,
        String countryName
) {
}

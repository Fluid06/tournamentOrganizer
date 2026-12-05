package dto;

public record TeamWithManagerDTO(
        int id,
        String teamName,
        String managerFirstName,
        String managerLastName,
        String managerNickname,
        String managerEmail
) {
}

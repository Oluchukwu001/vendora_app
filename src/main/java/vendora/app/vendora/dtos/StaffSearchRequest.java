package vendora.app.vendora.dtos;

import vendora.app.vendora.enums.PlatformRole;

public record StaffSearchRequest(
                String firstName,
                String lastName,
                String phoneNumber,
                String email,
                String jobTitle,
                String state,
                PlatformRole role) {
}


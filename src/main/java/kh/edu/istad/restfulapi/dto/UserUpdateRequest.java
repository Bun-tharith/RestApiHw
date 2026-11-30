package kh.edu.istad.restfulapi.dto;

import java.util.UUID;

public record UserUpdateRequest(
        UUID id,
        String fullName,
        Boolean isActive
) {

}

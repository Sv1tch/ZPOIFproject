package com.svich.testProject.user.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSummaryResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
}

package com.svich.testProject.group.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateGroupRequest {

    @NotBlank(message = "Group name cannot be blank")
    @Size(
            min = 2,
            max = 100,
            message = "Group name must be between 2 and 100 characters"
    )
    private String name;

    @Size(
            max = 500,
            message = "Group description must be less than 500 characters"
    )
    private String description;

    @Size(
            min = 3,
            max = 3,
            message = "Base currency must be 3 characters long"
    )
    private String baseCurrency;
}

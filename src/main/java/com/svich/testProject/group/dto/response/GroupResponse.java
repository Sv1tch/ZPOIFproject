package com.svich.testProject.group.dto.response;

import com.svich.testProject.user.dto.response.UserSummaryResponse;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class GroupResponse {

    private Long id;
    private String name;
    private String description;
    private String baseCurrency;
    private UserSummaryResponse createdBy;
    private List<GroupMemberResponse> members;
    private boolean active;
    private LocalDateTime createdAt;
}

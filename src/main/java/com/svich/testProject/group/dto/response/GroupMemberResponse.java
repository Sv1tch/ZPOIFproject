package com.svich.testProject.group.dto.response;

import com.svich.testProject.group.entity.GroupRole;
import com.svich.testProject.user.dto.response.UserSummaryResponse;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GroupMemberResponse {

    private Long id;
    private UserSummaryResponse user;
    private GroupRole role;
    private LocalDateTime joinedAt;
}

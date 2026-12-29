package com.svich.testProject.invitation.repository;

import com.svich.testProject.invitation.InvitationStatus;
import com.svich.testProject.invitation.entity.Invitation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface InvitationRepository extends JpaRepository<Invitation, Long> {
    boolean existsByGroupIdAndEmailAndStatusAndExpiresAtAfter(Long groupId,
                                                              String email,
                                                              InvitationStatus status,
                                                              LocalDateTime now);
}

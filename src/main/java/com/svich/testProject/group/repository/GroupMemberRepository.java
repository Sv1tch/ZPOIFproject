package com.svich.testProject.group.repository;

import com.svich.testProject.group.entity.GroupMember;
import com.svich.testProject.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {
    List<GroupMember> findAllByGroupId(Long groupId);
    List<GroupMember> findAllByUserId(Long userId);

    boolean existsByGroupIdAndUserId(Long groupId, Long userId);
    Optional<GroupMember> findByGroupIdAndUserId(Long groupId, Long userId);

    Long user(User user);
}

package com.svich.testProject.expense.repository;

import com.svich.testProject.expense.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findAllByGroupIdOrderByCreatedAtDesc(Long groupId);
}

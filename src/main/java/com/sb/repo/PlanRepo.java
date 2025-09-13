package com.sb.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.Plan;

public interface PlanRepo extends JpaRepository<Plan, Integer> {

}

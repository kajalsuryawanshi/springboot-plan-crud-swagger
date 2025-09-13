package com.sb.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sb.entity.PlanCategory;

public interface PlanCategoryRepo  extends JpaRepository<PlanCategory, Integer>{

}

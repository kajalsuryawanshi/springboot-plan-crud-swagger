package com.sb.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name ="PLAN_MASTER")
@Data
public class Plan {
	
	@Column(name="PLAN_ID")
	@GeneratedValue
	@Id
    private Integer planId;	
	
	@Column(name="PLAN_NAME")
	private String planName;
	
	@Column(name="PLAN_START_DATE")
	private LocalDate startDate;
	
	@Column(name="PLAN_END_DATE")
	private LocalDate endDate;
	
	
	@Column(name="ACTIVE_SW")
	private String activeSW;
	
	
	@Column(name="PLAN_CATEGORY_ID")
	private String planCategoryId;

}

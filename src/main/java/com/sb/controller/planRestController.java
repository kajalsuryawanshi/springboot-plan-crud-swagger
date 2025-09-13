package com.sb.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sb.constants.AppConstants;
import com.sb.entity.Plan;
import com.sb.props.AppProperties;

import com.sb.service.PlanService;

@RestController
public class planRestController {

	private PlanService planService;

	private AppProperties appProperties;

	public planRestController(PlanService planService, AppProperties appProperties) {

		this.planService = planService;

		this.messages = messages;
	}

	Map<String, String> messages = appProperties.getMessages();

	@GetMapping("/categories")
	public ResponseEntity<Map<Integer, String>> planCategories() {

		Map<Integer, String> categories = planService.getPlanCategories();
		return new ResponseEntity<>(categories, HttpStatus.OK);
	}

	@PostMapping("/plan")
	public ResponseEntity<String> savePlan(@RequestBody Plan plan) {

		boolean isSaved = planService.savePlan(plan);
		String msg = AppConstants.EMPTY_STR;

		if (isSaved) {
			msg = messages.get(AppConstants.PLAN_SAVE_SUCC);
		} else {
			msg = messages.get(AppConstants.PLAN_SAVE_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.CREATED);

	}

	@GetMapping("/plans")
	public ResponseEntity<List<Plan>> plans() {

		List<Plan> allPlans = planService.getAllPlans();
		return new ResponseEntity<>(allPlans, HttpStatus.OK);
	}

	@GetMapping("/plan/{planId}")
	public ResponseEntity<Plan> editPlan(@PathVariable Integer planId) {

		Plan plan = planService.getPlanById(planId);
		return new ResponseEntity<>(plan, HttpStatus.OK);

	}

	@PutMapping("/plan")
	public ResponseEntity<String> updatePlan(@RequestBody Plan plan) {

		boolean isUpdated = planService.updatePlan(plan);

		String msg = AppConstants.EMPTY_STR;

		if (isUpdated) {
			msg = messages.get(AppConstants.PLAN_UPDATED_SUCC);
		} else {
			msg = messages.get(AppConstants.PLAN_UPDATED_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);

	}

	@DeleteMapping("/plan/{planId}")
	public ResponseEntity<String> deletePlan(@PathVariable Integer planId) {

		boolean isDeleted = planService.deletePlanById(planId);
		String msg = AppConstants.EMPTY_STR;

		if (isDeleted) {
			msg = messages.get(AppConstants.PLAN_DELETE_SUCC);
		} else {
			msg = messages.get(AppConstants.PLAN_DELETE_FAIL);
		}
		return new ResponseEntity<>(msg, HttpStatus.OK);

	}

	@PutMapping("/status-chnage/{plan/{status}")
	public ResponseEntity<String> statusChange(@PathVariable Integer PlanId, @PathVariable String status) {

		boolean isStatusChanged = planService.planStatusChange(PlanId, status);
		String msg = AppConstants.EMPTY_STR;

		if (isStatusChanged) {
			msg = messages.get(AppConstants.PLAN_STATUS_CHANGE);
		} else {
			msg = messages.get(AppConstants.PLAN_STATUS_CHANGE_FAIL);
		}

		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
}

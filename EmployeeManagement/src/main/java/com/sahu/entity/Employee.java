package com.sahu.entity;

import java.time.LocalDate;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "emp")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_no")
	private Long empNo;

	@Column(name = "commission")
	private Double commission;

	@Column(name = "dept_no")
	private Integer deptNo;

	@Column(name = "emp_name", nullable = false, length = 100)
	private String empName;

	@Column(name = "hiar_date")
	private OffsetDateTime hireDate;

	@Column(name = "job", length = 50)
	private String job;

	@Column(name = "mgr_id")
	private Long mgrId;

	@Column(name = "salary")
	private Double salary;

	@Column(name = "status", length = 20)
	private String status;
}

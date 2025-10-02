package com.library.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class AdminInformation 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int adminid;
	private String name;
	private String emailid;
	private String password;
}

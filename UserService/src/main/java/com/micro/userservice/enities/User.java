package com.micro.userservice.enities;

import java.util.List;

import com.micro.userservice.payloads.RatingASBO;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user")
public class User {

	@Id
	private String userId;
	
	private String name;
	
	private String email;
	
	private String mobileNo;
	
	private String about;
	
	@Transient
	private List<RatingASBO> ratings;
	
	
	
}

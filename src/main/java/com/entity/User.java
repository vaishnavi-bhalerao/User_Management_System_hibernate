package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="User_Info")


//@Data---- setter getter
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {

	@Id
	@Column(name="User_Id")
	private int id;
	
	@Column(name="User_Name")
	private String name;
	
	@Column(name="User_Email")
	private String email;
	
	@Column(name="User_Password")
	private String password;
	
	@Column(name="User_City")
	private String city;
}

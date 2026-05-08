package com.app.demo.model.request;

import jakarta.validation.constraints.NotNull;

public class UpdateUserRequestModel {
    @NotNull(message="First name cannot be null")
	private String firstName;
    @NotNull(message="LastName cannot be null")
private String lastName;
	public UpdateUserRequestModel() {
		
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

}

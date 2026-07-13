package com.example.usermanagement.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;


public class CountryDTO {
   
	private Integer countryId;
	
	@NotBlank
	private String countryName;

	public Integer getCountryId() {
		return countryId;
	}

	public void setCountryId(Integer countryId) {
		this.countryId = countryId;
	}

	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

//	@Override
//	public String toString() {
//		return "CountryDTO [countryId=" + countryId + ", countryName=" + countryName + "]";
//	}
	
	
}

package com.example.usermanagement.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "country")
public class CountryEntity {

	@Id
	private Integer countryId;
	
	@Column(name = "country_name")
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
//		return "CountryEntity [countryId=" + countryId + ", countryName=" + countryName + "]";
//	}
	
	
	
	
}

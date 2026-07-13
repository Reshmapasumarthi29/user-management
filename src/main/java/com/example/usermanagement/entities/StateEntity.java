package com.example.usermanagement.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name ="state")
public class StateEntity {

	@Id
	private Integer stateId;
	
	@Column(name ="state_name")
	private String stateName;
	
	@ManyToOne
	@JoinColumn(name = "country_id")
	private CountryEntity country;

	public Integer getStateId() {
		return stateId;
	}

	public void setStateId(Integer stateId) {
		this.stateId = stateId;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public CountryEntity getCountry() {
		return country;
	}

	public void setCountry(CountryEntity country) {
		this.country = country;
	}

//	@Override
//	public String toString() {
//		return "StateEntity [stateId=" + stateId + ", stateName=" + stateName + ", country=" + country + "]";
//	}
	
	
	
}

package src.main.java.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="timestamp_tbl")
public class TimeStampEntity {

	@Id
	@Column(name="time_stamp_id")
	private int timeStampID;
	
	@Column(name="time_stamp_name")
	private String timeStampName;
	
	@CreationTimestamp
	@Column(name="created_dtm")
	private LocalDateTime createdDateTime;
	
	@UpdateTimestamp
	@Column(name="lst_updt_dtm")
	private LocalDateTime lastUpdatedDateTime;
	
	public LocalDateTime getCreatedDateTime() {
		return createdDateTime;
	}
	public void setCreatedDateTime(LocalDateTime createdDateTime) {
		this.createdDateTime=createdDateTime;
	}
	public int getTimeStampID() {
		return timeStampID;
	}
	public void setTimeStampID(int timeStampID) {
		this.timeStampID = timeStampID;
	}
	public String getTimeStampName() {
		return timeStampName;
	}
	public void setTimeStampName(String timeStampName) {
		this.timeStampName = timeStampName;
	}
	public LocalDateTime getLastUpdatedDateTime() {
		return lastUpdatedDateTime;
	}
	public void setLastUpdatedDateTime(LocalDateTime lastUpdatedDateTime) {
		this.lastUpdatedDateTime = lastUpdatedDateTime;
	}
	
	
	
}


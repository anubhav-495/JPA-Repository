package com.travel.sbean;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@Table(name = "Travel_Agency")
@AllArgsConstructor
@NoArgsConstructor
public class Travel {
	@Id
	@Column(name = "Traveler_Id")
	@GeneratedValue(strategy = GenerationType.AUTO)
	private  Long id;
	@Column(length = 50 , name = "Traveler_Destination")
	private String destination;
	@Column(length = 20 , name = "Traveler_Mode")
	private String transportationMode;
	@Column(name = "Traveler_bill")
	private double price;
}

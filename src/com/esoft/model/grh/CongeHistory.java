/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.esoft.model.grh;

import com.esoft.model.BaseEntity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


public class CongeHistory {
  
    private Long id;
    private Double aJouir;
    private Double joui;
    private Double restAJouir;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Double getaJouir() {
		return aJouir;
	}
	public void setaJouir(Double aJouir) {
		this.aJouir = aJouir;
	}
	public Double getJoui() {
		return joui;
	}
	public void setJoui(Double joui) {
		this.joui = joui;
	}
	public Double getRestAJouir() {
		return restAJouir;
	}
	public void setRestAJouir(Double restAJouir) {
		this.restAJouir = restAJouir;
	}
	
	
}

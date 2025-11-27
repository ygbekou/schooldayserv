package com.esoft.vo;


public class LookUpTableVO  {
	
	private Long id;
	
	private String name;
	
	private Boolean flag1;
	
	private Integer integer1;

	private Integer integer2;

	private Integer integer3;

	private Integer integer4;
	
	private String string1;

	private String string2;
	
	private String string3;
	
	private String string4;
	
	private Double double1;
	
	private Double double2;

	public LookUpTableVO() {}
	
	public LookUpTableVO(Long id, String name) {
		this.id = id;
		this.name = name;
	}
	
	public LookUpTableVO(Long id, String name, String string1) {
		this.id = id;
		this.name = name;
		this.string1 = string1;
	}
	
	public LookUpTableVO(Long id, String name, String string1, String string2, String string3, String string4) {
		super();
		this.id = id;
		this.name = name;
		this.string1 = string1;
		this.string2 = string2;
		this.string3 = string3;
		this.string4 = string4;
	}
	
	public LookUpTableVO(Long id, String name, String string1, String string2, String string3) {
		super();
		this.id = id;
		this.name = name;
		this.string1 = string1;
		this.string2 = string2;
		this.string3 = string3;
	}

	public LookUpTableVO(Long id, String name, Boolean flag1) {
		this.id = id;
		this.name = name;
		this.flag1 = flag1;
	}
	
	public LookUpTableVO(Long id, String name, Boolean flag1,Integer integer1) {
		this.id = id;
		this.name = name;
		this.flag1 = flag1;
		this.integer1=integer1;
	}

	public LookUpTableVO(Long id, String name, Integer integer1, String string1) {
		this.id = id;
		this.name = name;
		this.integer1 = integer1;
		this.string1 = string1;
	}
	
	public LookUpTableVO(Long id, String name, Integer integer1, String string1, Double double1, 
			Integer integer2, Integer integer3) {
		this.id = id;
		this.name = name;
		this.integer1 = integer1;
		this.string1 = string1;
		this.double1 = double1;
		this.integer2 = integer2;
		this.integer3 = integer3;
	}

	public LookUpTableVO(Long id, String name, Integer integer1, Integer integer2, 
			Integer integer3, Integer integer4) {
		this.id = id;
		this.name = name;
		this.integer1 = integer1;
		this.integer2 = integer2;
		this.integer3 = integer3;
		this.integer4 = integer4;
	}
	
	public LookUpTableVO(Long id, String name, Double cost) {
		this.id = id;
		this.name = name;
		this.double1 = cost;
	}
	
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Boolean getFlag1() {
		return flag1;
	}

	public void setFlag1(Boolean flag1) {
		this.flag1 = flag1;
	}
	
	public Integer getInteger1() {
		return integer1;
	}

	public void setInteger1(Integer integer1) {
		this.integer1 = integer1;
	}

	public Integer getInteger2() {
		return integer2;
	}

	public void setInteger2(Integer integer2) {
		this.integer2 = integer2;
	}

	public Integer getInteger3() {
		return integer3;
	}

	public void setInteger3(Integer integer3) {
		this.integer3 = integer3;
	}

	public Integer getInteger4() {
		return integer4;
	}

	public void setInteger4(Integer integer4) {
		this.integer4 = integer4;
	}

	public String getString1() {
		return string1;
	}

	public void setString1(String string1) {
		this.string1 = string1;
	}

	public String getString2() {
		return string2;
	}

	public void setString2(String string2) {
		this.string2 = string2;
	}

	@Override
	public boolean equals(Object obj) {
		LookUpTableVO other = (LookUpTableVO) obj;
		if (this.getId() != null && other.getId() != null) {
			if (this.getId().equals(other.getId()))
				return true;
		} 
		return false;
	}

	public Double getDouble1() {
		return double1;
	}

	public void setDouble1(Double double1) {
		this.double1 = double1;
	}

	public Double getDouble2() {
		return double2;
	}

	public void setDouble2(Double double2) {
		this.double2 = double2;
	}

	public String getString3() {
		return string3;
	}

	public void setString3(String string3) {
		this.string3 = string3;
	}

	public String getString4() {
		return string4;
	}

	public void setString4(String string4) {
		this.string4 = string4;
	}
	
	
}

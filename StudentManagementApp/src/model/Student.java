package model;

public class Student {
	
	int id;
	private String regno;
	private String name;
	private String email;
	private String gender;
	private int age;
	private String course;
	
	 // Constructor
	
	public Student(int id,String regno,String name,String email,String gender,int age,String course) {
		
		this.id = id;
		this.regno = regno;
		this.name = name;
		this.email = email;
		this.gender =gender;
		this.age = age;
		this.course = course;
	}
	
	// Empty constructor

	public Student() {}
	
	// Getters and Setters
	
	public void setId(int id) {
		
		this.id = id;
	}
	
	public int getId() {
		
		return id;
	}
	
	public void setRegno(String regno) {
		
		this.regno = regno;
	}
	
	public String getRegno() {
		
		return regno;
	}
	
	public String getName() {
		
		return name;
		
		}
    public void setName(String name) { 
    	
    	this.name = name;
    	
    }

    public String getEmail() {
    	
    	return email;
    	
    }
    public void setEmail(String email) {
    	
    	this.email = email; 
    	
    }
    
public String getGender() { 
    	
    	return gender;
    	
    }
    public void setGender(String gender) {
    	
    	this.gender = gender; 
    	
    }

    public int getAge() { 
    	
    	return age;
    	
    }
    public void setAge(int age) {
    	
    	this.age = age; 
    	
    }

    public String getCourse() { 
    	
    	return course;
    
    }
    public void setCourse(String course) { 
    	
    	this.course = course; 
    	
    }
	
	
	

}

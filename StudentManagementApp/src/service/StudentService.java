package service;
import db.DBConnection;
import model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
	
	//CREATE: Add a new student
	
	public boolean addStudent(Student student) {
		
		String sql = "INSERT INTO students(regno,name,email,gender,age,course) values (?,?,?,?,?,?)";
		
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement pst = conn.prepareStatement(sql)){
			
			
			 pst.setString(1, student.getRegno());
	            pst.setString(2, student.getName());
	            pst.setString(3, student.getEmail());
	            pst.setString(4, student.getGender());
	            pst.setInt(5, student.getAge());
	            pst.setString(6, student.getCourse());
	            
	            int rows = pst.executeUpdate();
	            return rows > 0; // true if insert successful
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    
			
		}
	
	// READ: Get all students
	
	public List<Student> getAllStudents(){
		
		List<Student> students = new ArrayList<>();
		String sql = "SELECT * FROM students";
		
		try(
				Connection conn = DBConnection.getConnection();
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql)){
			
			
			while (rs.next()) {
				
				Student student = new Student(
				
				rs.getInt("id"),
				rs.getString("regno"),
				 rs.getString("name"),
                 rs.getString("email"),
                 rs.getString("gender"),
                 rs.getInt("age"),
                 rs.getString("course")
                 
                 );
				
				students.add(student);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return students;
		
	}
		
		// UPDATE: Update existing student
	    public boolean updateStudent(Student student) {
	        String sql = "UPDATE students SET regno=?, name=?, email=?, gender=?, age=?, course=? WHERE id=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pst = conn.prepareStatement(sql)) {

	            pst.setString(1, student.getRegno());
	            pst.setString(2, student.getName());
	            pst.setString(3, student.getEmail());
	            pst.setString(4, student.getGender());
	            pst.setInt(5, student.getAge());
	            pst.setString(6, student.getCourse());
	            pst.setInt(7, student.getId());

	            int rows = pst.executeUpdate();
	            return rows > 0;

	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }

	    // DELETE: Delete student by ID
	    public boolean deleteStudent(int id) {
	        String sql = "DELETE FROM students WHERE id=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pst = conn.prepareStatement(sql)) {

	            pst.setInt(1, id);
	            int rows = pst.executeUpdate();
	            return rows > 0;

	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	}

				
				
	
	
	
	
	
	
	
	
	




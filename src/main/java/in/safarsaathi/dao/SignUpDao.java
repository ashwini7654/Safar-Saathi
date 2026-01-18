package in.safarsaathi.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import in.safarsaathi.dbutil.DBConnection;
import in.safarsaathi.pojo.SignUpPojo;



public class SignUpDao {
	
		 private  static Connection conn;
		 private static String query;
		 public static boolean addUsers(SignUpPojo signUpPojo) throws SQLException{
			    conn = DBConnection.getConnection();
			    String checkQuery = "SELECT email FROM users WHERE email = ?";
			    PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
			    checkStmt.setString(1, signUpPojo.getEmail());
			    ResultSet rs = checkStmt.executeQuery();
			    
			    if (rs.next()) {
			        // Email already exists, do not insert
			        rs.close();
			        checkStmt.close();
			        return false;
			    }
			    rs.close();
			    checkStmt.close();
			    
			    query="INSERT INTO users(name,age,city,email,password)VALUES(?,?,?,?,?)";
				PreparedStatement ps=conn.prepareStatement(query);
				ps.setString(1,signUpPojo.getName());
				ps.setString(2,signUpPojo.getAge());
				ps.setString(3,signUpPojo.getCity());
				ps.setString(4,signUpPojo.getEmail());
				ps.setString(5, signUpPojo.getPassword());
				
				 int result=ps.executeUpdate();
				 ps.close();
				 return result>0;
		 }
		 
		 public static List<SignUpPojo>getAllUsers() throws SQLException{
			  conn= DBConnection.getConnection();
			    query="SELECT * from users";
			 Statement st=conn.createStatement();
			 ResultSet rs=st.executeQuery(query);
			 List<SignUpPojo> users=new ArrayList<>();
			 SignUpPojo user;
			 while(rs.next()) {
				 user=new SignUpPojo();
				 user.setUserId(rs.getInt("user_id"));
				 user.setName(rs.getString("name"));
				 user.setAge(rs.getString("age"));
				 user.setCity(rs.getString("city"));
				 user.setEmail(rs.getString("email"));
				 user.setPassword(rs.getString("password"));
				 
				 		users.add(user);
			 }
			 st.close();
			 rs.close();
			 return users;
		 }

		public static SignUpPojo getUserByEmailId(String emailId) throws SQLException {
			conn=DBConnection.getConnection();
			System.out.println("getUserByEmailId method called...");
			String query ="SELECT * FROM users WHERE email = ?";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, emailId);
			ResultSet rs = ps.executeQuery();
			SignUpPojo pojo = new SignUpPojo();
			if(rs.next()) {
				pojo.setEmail(emailId);
				pojo.setName(rs.getString("name"));
				pojo.setPassword(rs.getString("password"));
				return pojo;
			}
			return null;
			
		}
}

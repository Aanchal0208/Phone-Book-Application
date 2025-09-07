package dao;

import java.sql.*;

import com.entity.User;

public class UserDAO {
	
	public UserDAO(Connection conn) {
		super();
		this.conn = conn;
	}

	private Connection conn;
	
	public Boolean UserRegister(User u) {
		Boolean f=false;
		try {
			String sql="insert into users(name,email,password) values(?,?,?)";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1, u.getName());
			pst.setString(2, u.getEmail());
			pst.setString(3, u.getPassword());
			int i=pst.executeUpdate();
			if(i==1) {
				f=true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	
	public User UserLogin(String p,String q) {
		User user=null;
		try {
			String sql="select * from users where email=? and Password=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1, p);
			pst.setString(2, q);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				user=new User();
				user.setId(rs.getInt(1));
				user.setName(rs.getString(2));
				user.setEmail(rs.getString(3));
				user.setPassword(rs.getString(4));
				
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}
	
}

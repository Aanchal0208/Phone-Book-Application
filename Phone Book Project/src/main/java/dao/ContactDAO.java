package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.entity.Contact;

public class ContactDAO {
	private Connection conn;

	public ContactDAO(Connection conn) {
		super();
		this.conn = conn;
	}
	
	public boolean SaveContact(Contact c) {
		boolean f=false;
		try {
			String sql="insert into contact(name,email,phoneno,about,userid) value(?,?,?,?,?)";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1,c.getName());
			pst.setString(2,c.getEmail());
			pst.setString(4,c.getPhoneno());
			pst.setString(3,c.getAbout());
			pst.setString(5,c.getUserid());
			int i=pst.executeUpdate();
			if(i==1) {
				f=true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	
	public List<Contact> getAllContact(int uid){
		List<Contact> list=new ArrayList<Contact>();
		Contact c=null;
		try {
			String sql="select * from contact where userid=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setInt(1, uid);
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				c=new Contact();
				c.setId(rs.getInt("id"));
				c.setName(rs.getString("name"));
				c.setEmail(rs.getString("email"));
				c.setPhoneno(rs.getString("phoneno"));
				c.setAbout(rs.getString("about"));
				c.setUserid(rs.getString("userid"));
				list.add(c);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public Contact getContactById(int id) {
		Contact c=null;
		try {
			String sql="select * from contact where id=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setInt(1, id);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				c=new Contact();
				c.setId(rs.getInt(1));
				c.setName(rs.getString(2));
				c.setEmail(rs.getString(3));
				c.setPhoneno(rs.getString(4));
				c.setAbout(rs.getString(5));
				c.setUserid(rs.getString(6));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return c;
	}
	
	public boolean updateContact(Contact c) {
		boolean f=false;
		try {
			String sql="update contact set name=?, email=?, phoneno=?, about=?, userid=? where id=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setString(1, c.getName());
			pst.setString(2, c.getEmail());
			pst.setString(3, c.getPhoneno());
			pst.setString(4, c.getAbout());
			pst.setString(5, c.getUserid());
			pst.setInt(6, c.getId());
			int i=pst.executeUpdate();
			if(i==1) {
				f=true;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return f;
	}
	
	public boolean deleteContactById(int cid) {
		boolean f=false;
		try {
			String sql="delete from contact where id=?";
			PreparedStatement pst=conn.prepareStatement(sql);
			pst.setInt(1, cid);
			int i=pst.executeUpdate();
			if(i==1) {
				f=true;
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return f;
	}
}

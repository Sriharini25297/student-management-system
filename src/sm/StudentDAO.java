package sm;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class StudentDAO {
	public static void addStudent(Student s) {
		try {
			Connection con = DBConnection.getConnection();
			String sql = "INSERT INTO sms2(id,name,dob,gender,phone,email,address) VALUES(?,?,?,?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, s.id);
			ps.setString(2, s.name);
			ps.setString(3, s.dob);
			ps.setString(4, s.gender);
			ps.setString(5, s.phone);
			ps.setString(6, s.email);
			ps.setString(7,s.address);
			
			ps.executeUpdate();
			System.out.println("Student Added Successfully");
			}catch(Exception e) {
				e.printStackTrace();
			}
	}
	public static void deleteStudent(int id) {
		try {
			Connection con = DBConnection.getConnection();
			String sql = "DELETE FROM sms2 WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Deleted");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void updateStudent(int id,String phone,String address) {
		try {
			Connection con = DBConnection.getConnection();
			String sql = "UPDATE sms2 SET phone=? address=? WHERE id = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1,phone);
			ps.setString(2, address);
			ps.setInt(3, id);
			ps.executeUpdate();
			System.out.println("Updated");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}

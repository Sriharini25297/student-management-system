package sm;
import com.sun.net.httpserver.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
public class StudentServer {
	public static void main(String args[]) throws Exception{
		HttpServer server = HttpServer.create(new InetSocketAddress(8081),0);
		server.createContext("/add",exchange -> {
			String body = new String(exchange.getRequestBody().readAllBytes(),StandardCharsets.UTF_8);
			String[] d = body.split(",");
			Student s = new Student();
			s.id = Integer.parseInt(d[0]);
			s.name = d[1];
			s.dob = d[2];
			s.gender = d[3];
			s.phone = d[4];
			s.email = d[5];
			s.address = d[6];
			StudentDAO.addStudent(s);
			exchange.sendResponseHeaders(200,0);
			exchange.getResponseBody().write("OK".getBytes());
			exchange.close();
		});
		server.createContext("/delete",exchange->{
			String id = new String(exchange.getRequestBody().readAllBytes());
			StudentDAO.deleteStudent(Integer.parseInt(id));
			exchange.sendResponseHeaders(200,0);
			exchange.getResponseBody().write("OK".getBytes());
			exchange.close();
		});
		server.createContext("/Update",exchange -> {
			String body = new String(exchange.getRequestBody().readAllBytes());
			String d[] = body.split(",");
			StudentDAO.updateStudent(Integer.parseInt(d[0]),d[1],d[2]);
			exchange.sendResponseHeaders(200,0);
			exchange.getResponseBody().write("OK".getBytes());
			exchange.close();
		});
		server.start();
		System.out.println("Server running at http://localhost:8081");
	}
}

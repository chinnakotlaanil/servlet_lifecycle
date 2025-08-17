import java.io.IOException;
import java.security.Provider.Service;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/lifecycle")
public class lifecycle extends GenericServlet {
   public lifecycle() {
	   System.out.println("intantiation");
   }
   @Override
	public void init() throws ServletException {
		System.out.println("initialization");
	}
   @Override
	public void service(ServletRequest arg0, ServletResponse arg1) throws ServletException, IOException {
		System.out.println("service");
		
	}
    @Override
    	public void destroy() {
    	System.out.println("distroy");
    	}
}

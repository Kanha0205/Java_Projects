package controler;



import java.io.IOException;

import Dao.studentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.st_info;

@WebServlet("/reg")
public class indexServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String  name = req.getParameter("name");
		String email = req.getParameter("emial");
		String contact = req.getParameter("contect");
		String age = req.getParameter("age");
		String location = req.getParameter("location");
		
		st_info st = new st_info();
	   st.setName(name);
	   st.setEmail(email);
	   st.setContact(contact);
	   st.setAge(age);
	   st.setLoaction(location);
		
	   studentDao dao = new  studentDao();
	   
	   int i  = dao.addStudent(st);
	   if(i>0)
	   {
		   req.setAttribute("msg", "Registration sucessfully");
		   req.getRequestDispatcher("index.jsp").forward(req, resp);
	   }
	}
}
package controler;

import java.io.IOException;


import Dao.studentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.st_info;

@WebServlet("/edit")
public class EditServlet extends HttpServlet{

	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int id= Integer.parseInt(req.getParameter("id"));
		String  name = req.getParameter("name");
		String email = req.getParameter("emial");
		String contact = req.getParameter("contect");
		String age = req.getParameter("age");
		String location = req.getParameter("location");
		
		st_info st = new st_info();
		st.setId(id);
	   st.setName(name);
	   st.setEmail(email);
	   st.setContact(contact);
	   st.setAge(age);
	   st.setLoaction(location);
	   
	   studentDao dao = new studentDao();
	   int i = dao.updatest_info(st);
	   
	   if(i>0)
	   {
		   req.setAttribute("msg", "Update Successfully");
		   req.getRequestDispatcher("update.jsp").forward(req, resp);
	   }
	}
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		int eid = Integer.parseInt(req.getParameter("eid"));
		
		studentDao dao = new studentDao();
		st_info st = dao.getst_infoById(eid);
		
		req.setAttribute("st_info", st);
		req.getRequestDispatcher("update.jsp").forward(req, resp);
	}
	  
}

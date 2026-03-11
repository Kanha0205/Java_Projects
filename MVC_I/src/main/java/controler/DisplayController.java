package controler;

import java.io.IOException;
import java.util.ArrayList;

import Dao.studentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.st_info;

@WebServlet("/display")
public class DisplayController extends	HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
	   studentDao  dao = new studentDao();
	   ArrayList<st_info>  al = dao.viewStudents();
	   req.setAttribute("data", al);
		req.getRequestDispatcher("display.jsp").forward(req, resp);
	}
}

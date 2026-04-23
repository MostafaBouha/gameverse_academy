package ma.ac.esi.gameverseacademy.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ma.ac.esi.gameverseacademy.service.UserService;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet implementation class LoginController
 */

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String login= request.getParameter("uname");
		String Password= request.getParameter("psw");
		UserService userService= new UserService();
		
		try {
			if(userService.finUserByCredentials(login, Password))
			{
				HttpSession session = request.getSession();
				session.setAttribute("user",login);
				response.sendRedirect("/GameVerseAcademy/mods");
			}
			else 
				response.sendRedirect("error.html");
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		}
}
package ma.ac.esi.gameverseacademy.main;

import ma.ac.esi.gameverseacademy.controller.LoginController;

import org.apache.catalina.Context;

import org.apache.catalina.startup.Tomcat;

import java.io.File;


public class main {

	public static void main(String[] args) throws Exception {

		Tomcat tomcat = new Tomcat();

		tomcat.setPort(6060);

		tomcat.getConnector();


		String webappDir = new File("src/main/webapp").getAbsolutePath();

		Context ctx = tomcat.addWebapp("/gameverseacademy", webappDir);

		ctx.setParentClassLoader(main.class.getClassLoader());


		// Enregistrement des servlets

		Tomcat.addServlet(ctx, "LoginController", new LoginController()).setLoadOnStartup(1);

		ctx.addServletMappingDecoded("/LoginController", "LoginController");

		tomcat.start();

		System.out.println(">>> http://localhost:8087/gameverseacademy/LoginController");


		Runtime.getRuntime().addShutdownHook(new Thread(() -> {

			try { 
				tomcat.stop(); tomcat.destroy(); 
				}

			catch (Exception e) { 
				e.printStackTrace(); 
				}

}));


tomcat.getServer().await();

}

}

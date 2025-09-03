package mypackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLPermission;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Formatter;
import java.util.Scanner;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
@WebServlet("/Myservlet1")

public class Myservlet1 extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");
		
		String cityname = req.getParameter("cityname");
		String apikey="37d2a5ee878bb79c083429c870f7739f";
	
		
		String apiurl="https://api.openweathermap.org/data/2.5/weather?q="+ cityname +"&appid="+apikey;
		
		URL url = new URL(apiurl);
		HttpURLConnection conn  = (HttpURLConnection)url.openConnection();
		conn.setRequestMethod("GET");
		
		InputStream inputStream = conn.getInputStream();
		InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
		
		StringBuilder responsecontent = new StringBuilder();
		
		try 
		{
		
		Scanner scanner = new Scanner(inputStreamReader);
			while(scanner.hasNext())
			{
				responsecontent.append(scanner.nextLine());
				
			}
		
	}
		catch(Exception e)
		{
			System.out.println(e);
		}
		
		
	
		Gson gson = new Gson();

		
		JsonObject jsonobj = gson.fromJson(responsecontent.toString(),JsonObject.class);
		System.out.println(jsonobj);
		
		// get date and time 
		long datestamp = 	jsonobj.get("dt").getAsLong()*1000;
		Date dateobj = new Date(datestamp);
		
		
		SimpleDateFormat simpledate = new SimpleDateFormat("dd MMM yyyy hh:mm a");
		
		String date = simpledate.format(dateobj);
		
		
		
		
		// get temperature
		
	double tempreaturekelivin = jsonobj.getAsJsonObject("main").get("temp").getAsDouble();
		int tempreaturecelius = (int)(tempreaturekelivin-273.15);
		
		int  humidity = jsonobj.getAsJsonObject("main").get("humidity").getAsInt();
		
		double windsspeed = jsonobj.getAsJsonObject("wind").get("speed").getAsDouble();
		
		String  weatherconditions = jsonobj.getAsJsonArray("weather").get(0).getAsJsonObject().get("main").getAsString();
		
	
		req.setAttribute("date", date);
		req.setAttribute("tempreature", tempreaturecelius);
		req.setAttribute("humidity", humidity);
		req.setAttribute("windsspeed", windsspeed);
		req.setAttribute("weatherconditions", weatherconditions);
		req.setAttribute("cityname", cityname);
		
		req.getRequestDispatcher("index.jsp").forward(req, resp);
		
	
	
		
	}

	
}

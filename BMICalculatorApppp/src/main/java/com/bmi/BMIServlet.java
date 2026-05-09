package com.bmi;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/bmi")

public class BMIServlet extends HttpServlet
{
	protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException
              {
                 response.sendRedirect("index.html");
              } 
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException
    {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Get Name
        String name =
                request.getParameter("name");

        // Get Weight
        double weight =
                Double.parseDouble(
                        request.getParameter("weight"));

        // Get Height in CM
        double heightCm =
                Double.parseDouble(
                        request.getParameter("height"));

        // Convert CM to Meter
        double heightMeter =
                heightCm / 100;

        // Calculate BMI
        double bmi =
                weight / (heightMeter * heightMeter);

        // BMI Category
        String category = "";

        if(bmi < 18.5)
        {
            category = "Underweight";
        }
        else if(bmi < 24.9)
        {
            category = "Normal Weight";
        }
        else if(bmi < 29.9)
        {
            category = "Overweight";
        }
        else
        {
            category = "Obese";
        }

        try
        {
            Connection con =
                    DBConnection.getConnection();

            // Safety Check
            if(con == null)
            {
                out.println("<h1>Database Connection Failed</h1>");
                return;
            }

            // Insert Query
            String query =
                    "INSERT INTO bmi_records(name, weight, height, bmi, category) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, name);

            ps.setDouble(2, weight);

            // Store Height in CM
            ps.setDouble(3, heightCm);

            ps.setDouble(4, bmi);

            ps.setString(5, category);

            ps.executeUpdate();

            // Result Page
            out.println("<html>");

            out.println("<head>");

            out.println("<title>BMI Result</title>");

            out.println("<style>");

            out.println("body{");
            out.println("font-family:Arial;");
            out.println("background:linear-gradient(135deg,#00c6ff,#0072ff);");
            out.println("display:flex;");
            out.println("justify-content:center;");
            out.println("align-items:center;");
            out.println("height:100vh;");
            out.println("margin:0;");
            out.println("}");

            out.println(".box{");
            out.println("background:white;");
            out.println("padding:40px;");
            out.println("border-radius:20px;");
            out.println("width:400px;");
            out.println("text-align:center;");
            out.println("box-shadow:0 10px 25px rgba(0,0,0,0.3);");
            out.println("}");

            out.println("h1{");
            out.println("margin-bottom:20px;");
            out.println("color:#333;");
            out.println("}");

            out.println("p{");
            out.println("font-size:20px;");
            out.println("margin:15px 0;");
            out.println("}");

            out.println("a{");
            out.println("display:inline-block;");
            out.println("margin-top:20px;");
            out.println("padding:12px 20px;");
            out.println("background:#0072ff;");
            out.println("color:white;");
            out.println("text-decoration:none;");
            out.println("border-radius:10px;");
            out.println("}");

            out.println("a:hover{");
            out.println("background:#0056cc;");
            out.println("}");

            out.println("</style>");

            out.println("</head>");

            out.println("<body>");

            out.println("<div class='box'>");

            out.println("<h1>BMI Result</h1>");

            out.println("<p><b>Name:</b> "
                    + name + "</p>");

            out.println("<p><b>Weight:</b> "
                    + weight + " KG</p>");

            out.println("<p><b>Height:</b> "
                    + heightCm + " CM</p>");

            out.println("<p><b>BMI:</b> "
                    + String.format("%.2f", bmi)
                    + "</p>");

            out.println("<p><b>Category:</b> "
                    + category + "</p>");

            out.println("<a href='index.html'>Calculate Again</a>");

            out.println("</div>");

            out.println("</body>");

            out.println("</html>");

            con.close();
        }
        catch(Exception e)
        {
            out.println(e);
        }
    }
}
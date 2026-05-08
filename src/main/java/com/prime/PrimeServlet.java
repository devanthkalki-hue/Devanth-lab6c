//6c.Build a servlet program to check the given number is prime number or not using HTML with step by
//step procedure.



package com.prime;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/prime")
public class PrimeServlet extends HttpServlet {

protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

response.setContentType("text/html");
PrintWriter out = response.getWriter();

try {
int number = Integer.parseInt(request.getParameter("number"));

String steps = "Checking divisibility:<br>";
boolean isPrime = true;

if (number <= 1) {
isPrime = false;
steps += number + " is not prime (numbers <= 1 are not prime)";
} else {
for (int i = 2; i <= number / 2; i++) {
steps += number + " ÷ " + i + " = ";
if (number % i == 0) {
steps += "Exact division → Not Prime<br>";
isPrime = false;
break;
} else {
steps += "Not divisible<br>";
}
}
}

// HTML Output
out.println("<html><body>");
out.println("<div style='margin:20px; padding:20px; width:400px; border:1px solid #ccc;'>");
out.println("<h2>Prime Number Result</h2>");

out.println("<p><b>Number:</b> " + number + "</p>");
out.println("<p>" + steps + "</p>");

if (isPrime && number > 1) {
out.println("<p style='color:green;'><b>" + number + " is a Prime Number</b></p>");
} else {
out.println("<p style='color:red;'><b>" + number + " is NOT a Prime Number</b></p>");
}

out.println("<a href='index.html'>Try Another Number</a>");
out.println("</div>");
out.println("</body></html>");

} catch (NumberFormatException e) {
out.println("<html><body>");
out.println("<p style='color:red;'>Please enter a valid number</p>");
out.println("<a href='index.html'>Go Back</a>");
out.println("</body></html>");
}
}

protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
response.sendRedirect("index.html");
}
}
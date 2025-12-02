package team1.finalproject;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet(name ="Test Servlet", value = "/test-servlet")
public class TestServlet extends HttpServlet {

    public static String html = """
            
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <title>Project</title>
            </head>
            <body>
                <h1>Test succeeded!</h1>
            </body>
            </html>""";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        resp.setContentType("text/html");

        var pw = resp.getWriter();

        resp.setStatus(200);

        pw.write(html);


        pw.close();


    }
}

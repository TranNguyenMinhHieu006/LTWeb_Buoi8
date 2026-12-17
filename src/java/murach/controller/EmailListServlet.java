package murach.controller;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.mail.MessagingException;
import murach.bussiness.User;
import murach.data.UserDB;
import murach.util.MailUtilLocal;

@WebServlet("/emailList")
public class EmailListServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String url = "/emailList.jsp";

        String action = request.getParameter("action");
        if (action == null) {
            action = "join";
        }

        if (action.equals("join")) {
            url = "/emailList.jsp";
        } else if (action.equals("add")) {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String email = request.getParameter("email");

            User user = new User(firstName, lastName, email);

            String message;
            if (UserDB.emailExists(user.getEmail())) {
                message = "This email address already exists.<br>"
                        + "Please enter another email address.";
                url = "/emailList.jsp";
            } else {
                if (UserDB.insert(user) == 0) {
                    message = "Unable to create your account. Please try again.";
                    url = "/emailList.jsp";
                } else {
                    message = "";
                    url = "/thanks.jsp";

                    String from = System.getenv("MAIL_USERNAME");
                    String subject = "Welcome to our email list";
                    String body = "Thanks for joining our email list.";
                    try {
                        MailUtilLocal.sendMail(user.getEmail(), from, subject, body, false);
                    } catch (MessagingException | IllegalStateException e) {
                        getServletContext().log("Account created, but the welcome email could not be sent.", e);
                    }
                }
            }
            request.setAttribute("user", user);
            request.setAttribute("message", message);
        }

        getServletContext()
                .getRequestDispatcher(url)
                .forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
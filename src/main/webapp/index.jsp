<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="style.css">
    <title>WeathTracker - Home</title>
</head>
<body>
    <div class="card">
        <% 
            String userName = (String) session.getAttribute("userName");
            if (userName != null) { 
        %>
            <h2>Hey, <%= userName %>! 👋</h2>
            <div style="margin-bottom: 20px;">
                <a href="history.jsp" style="color:#00d2ff; text-decoration:none; margin-right:15px;">View History</a>
                <a href="LogoutServlet" style="color:#ff4b2b; text-decoration:none;">Logout</a>
            </div>
        <% } else { %>
            <h1>WeathTracker</h1>
            <div style="margin-bottom: 20px;">
                <a href="login.html" style="color:#00d2ff; text-decoration:none; margin-right:15px;">Login</a>
                <a href="signup.html" style="color:#00d2ff; text-decoration:none;">Sign Up</a>
            </div>
        <% } %>

        <form action="MyServlet" method="post">
            <input name="city" placeholder="Enter City (e.g. Mumbai)" required>
            <button type="submit">Get Weather Report</button>
        </form>
        
        <% if (request.getAttribute("city") != null) { %>
    <div style="margin-top: 30px; border-top: 1px solid rgba(255,255,255,0.2); padding-top: 20px;">
        <p><%= request.getAttribute("date") %></p>
        <h2 style="font-size: 3rem; text-transform: uppercase;"><%= request.getAttribute("city") %></h2>
        <img src="<%= request.getAttribute("iconUrl") %>" alt="Weather Icon">
        <h1 style="font-size: 5rem;"><%= request.getAttribute("temperature") %>°C</h1>
        <h3><%= request.getAttribute("weatherCondition") %></h3>
        <div style="display: flex; justify-content: space-around; margin-top: 20px;">
            <p>Humidity: <%= request.getAttribute("humidity") %>%</p>
            <p>Wind: <%= request.getAttribute("windSpeed") %> km/h</p>
        </div>
    </div>
<% } else if (request.getAttribute("errorMessage") != null) { %>
    <p style="color: #ff4b2b; margin-top: 20px;"><%= request.getAttribute("errorMessage") %></p>
<% } %>
    </div>
</body>
</html>
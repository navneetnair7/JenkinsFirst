<%@page import="org.example.SavingsAccount"%>
<%SavingsAccount savAcc = new SavingsAccount(100); %>
<h2>Balance is <%=savAcc.getBalance() %></h2>
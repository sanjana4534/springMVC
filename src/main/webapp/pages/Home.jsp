${message}
<html>
	<table>
	<thead>
         <tr>
			<th>Username</th>
			<th>Password</th>
			<th>Mobile</th>
			<th>DOB</th>
			<th>City</th>
          </tr>
   </thead>
   <tbody>
	<%
	List<User> list = (List<User>)request.getAttribute("users");
		for(User user : list){
	%>
	<tr>
		<td> <%=user.getId()%></td>
		<td><%=user.getUsername()%></td>
		<td><%=user.getpassword()%></td>
		<td><%=user.getDOB()%></td>
		<td><%=user.getCity()%></td>
	</tr>
	<%
	}
	%>
	</tbody>
	</table>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.reva.water.bean.WaterBillBean" %>
<html>
<head>
    <title>Water Bill Details</title>
    <style>
        body { font-family: Arial; margin: 50px; }
        .bill-container { max-width: 700px; margin: auto; }
        .no-record { text-align: center; color: #d32f2f; font-size: 18px; margin: 50px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
        th { background-color: #f2f2f2; font-weight: bold; }
        .back-link { margin-top: 20px; }
        a { color: #2196F3; text-decoration: none; }
    </style>
</head>
<body>
    <div class="bill-container">
			<%
			    WaterBillBean bill = (WaterBillBean) request.getAttribute("waterBill");
			    boolean noRecord = request.getAttribute("noRecord") != null;
			    if (noRecord || bill == null) {
			%>
			    <div class="no-record">
			        No matching records exists! Please try again!
			    </div>
			<%
				} else {
			%>
            <h2>Water Bill Details</h2>
            <table>
                <tr><th>Consumer No</th><td><%= bill.getConsumerNumber() %></td></tr>
                <tr><th>Month</th><td><%= bill.getBillMonth() %></td></tr>
                <tr><th>Year</th><td><%= bill.getYear() %></td></tr>
                <tr><th>Start Reading</th><td><%= bill.getStartReading() %></td></tr>
                <tr><th>Current Reading</th><td><%= bill.getCurrentReading() %></td></tr>
                <tr><th>Consumption</th><td><%= bill.getTotalConsumption() %> Litres</td></tr>
                <tr><th>Connection Type</th><td><%= bill.getConnectionType() %></td></tr>
                <tr><th>Fixed Charges</th><td>Rs. <%= String.format("%.2f", bill.getFixedCharges()) %></td></tr>
                <tr><th>Variable Charges</th><td>Rs. <%= String.format("%.2f", bill.getVariableCharges()) %></td></tr>
                <tr><th style="background: #4CAF50; color: white;">Total Charges</th>
                    <td style="background: #e8f5e8; font-weight: bold; font-size: 18px;">
                        Rs. <%= String.format("%.2f", bill.getTotalCharges()) %>
                    </td></tr>
            </table>
        <% } %>
        <div class="back-link">
            <a href="menu.html">← Back to Menu</a>
        </div>
    </div>
</body>
</html>
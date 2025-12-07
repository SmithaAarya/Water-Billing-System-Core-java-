package com.reva.water.servlets;
 
import com.reva.water.bean.WaterBillBean;
import com.reva.water.service.Administrator;
import com.reva.water.util.InvalidInputException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MainServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String operation = request.getParameter("operation");
        
        if ("generate".equals(operation)) 
        {
            // Generate Water Bill
            String result = generateWaterBill(request);
            
            if ("FAIL".equals(result) || "INVALID INPUT".equals(result) || "ALREADY EXISTS".equals(result)) 
            {
                response.sendRedirect("error.html");
            } 
            else 
            {
                response.sendRedirect("success.html");
            }
            
        } 
        else if ("view".equals(operation)) 
        {
            // View Water Bill
            WaterBillBean bill = viewWaterBill(request);
            
            if (bill == null) 
            {
                // Forward to displayBill.jsp with no record message
                request.setAttribute("noRecord", "true");
                request.getRequestDispatcher("displayBill.jsp").forward(request, response);
            } 
            else 
            {
                // Forward bill details to displayBill.jsp
                request.setAttribute("waterBill", bill);
                request.getRequestDispatcher("displayBill.jsp").forward(request, response);
            }
        }
    }
    
    public String generateWaterBill(HttpServletRequest request) 
    {
        try {
            WaterBillBean waterBill = new WaterBillBean();
            waterBill.setConsumerNumber(Integer.parseInt(request.getParameter("consumerNumber")));
            waterBill.setBillMonth(request.getParameter("billMonth"));
            waterBill.setYear(request.getParameter("year"));
            waterBill.setStartReading(Long.parseLong(request.getParameter("startReading")));
            waterBill.setCurrentReading(Long.parseLong(request.getParameter("currentReading")));
            waterBill.setConnectionType(request.getParameter("connectionType"));
            
            Administrator admin = new Administrator();
            return admin.addWaterBill(waterBill);
            
        } catch (InvalidInputException e) {
            return "INVALID INPUT";
        } catch (Exception e) {
            return "FAIL";
        }
    }

    
    public WaterBillBean viewWaterBill(HttpServletRequest request) {
        try {
            int consumerNumber = Integer.parseInt(request.getParameter("consumerNumber"));
            String billMonth = request.getParameter("billMonth");
            String year = request.getParameter("year");
            
            Administrator admin = new Administrator();
            return admin.viewWaterBill(consumerNumber, billMonth, year);
            
        } catch (Exception e) {
            return null;
        }
    }
}
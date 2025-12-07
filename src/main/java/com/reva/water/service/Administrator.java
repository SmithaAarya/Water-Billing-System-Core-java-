package com.reva.water.service;

import com.reva.water.bean.WaterBillBean;
import com.reva.water.dao.WaterBillDAO;
import com.reva.water.util.InvalidInputException;

public class Administrator {
    
    private WaterBillDAO waterBillDAO = new WaterBillDAO();
    
    public String addWaterBill(WaterBillBean waterBill) throws InvalidInputException {
        // 1. Input validation
        if (waterBill == null || 
            waterBill.getConsumerNumber() == 0 ||
            waterBill.getBillMonth() == null || waterBill.getBillMonth().trim().isEmpty() ||
            waterBill.getYear() == null || waterBill.getYear().trim().isEmpty() ||
            waterBill.getStartReading() == 0 ||
            waterBill.getCurrentReading() == 0 ||
            waterBill.getConnectionType() == null || waterBill.getConnectionType().trim().isEmpty()) {
            throw new InvalidInputException("Invalid Input");
        }
        
        String connType = waterBill.getConnectionType().trim().toLowerCase();
        if (!"domestic".equals(connType) && !"industrial".equals(connType)) {
            throw new InvalidInputException("Invalid Input");
        }
        
        if (waterBill.getCurrentReading() < waterBill.getStartReading()) {
            throw new InvalidInputException("Invalid Input");
        }
        
        // 2. Check if bill already exists
        if (waterBillDAO.waterBillExists(waterBill.getConsumerNumber(), 
                                        waterBill.getBillMonth(), 
                                        waterBill.getYear())) {
            return "ALREADY EXISTS";
        }
        
        // 3. Calculate total consumption
        long totalConsumption = waterBill.getCurrentReading() - waterBill.getStartReading();
        waterBill.setTotalConsumption(totalConsumption);
        
        // 4. Calculate charges based on connection type
        calculateCharges(waterBill);
        
        // 5. Save to database
        return waterBillDAO.createWaterBill(waterBill);
    }
    
    public WaterBillBean viewWaterBill(int consumerNumber, String billMonth, String year) {
        return waterBillDAO.fetchWaterBill(consumerNumber, billMonth, year);
    }
    
    private void calculateCharges(WaterBillBean waterBill) {
        long consumption = waterBill.getTotalConsumption();
        String connType = waterBill.getConnectionType().trim().toLowerCase();
        double fixedCharges = 0;
        double variableCharges = 0;
        double totalCharges = 0;
        
        if ("domestic".equals(connType)) {
            fixedCharges = 20.00;
            
            // Domestic slabs
            if (consumption <= 5000) {
                variableCharges = consumption * 0.004;
            } else if (consumption <= 10000) {
                variableCharges = (5000 * 0.004) + ((consumption - 5000) * 0.010);
            } else if (consumption <= 15000) {
                variableCharges = (5000 * 0.004) + (5000 * 0.010) + ((consumption - 10000) * 0.015);
            } else {
                variableCharges = (5000 * 0.004) + (5000 * 0.010) + (5000 * 0.015) + ((consumption - 15000) * 0.025);
            }
            
        } else if ("industrial".equals(connType)) {
            fixedCharges = (consumption <= 10000) ? 150.00 : 200.00;
            
            // Industrial slabs
            if (consumption <= 5000) {
                variableCharges = consumption * 0.015;
            } else if (consumption <= 10000) {
                variableCharges = (5000 * 0.015) + ((consumption - 5000) * 0.020);
            } else if (consumption <= 15000) {
                variableCharges = (5000 * 0.015) + (5000 * 0.020) + ((consumption - 10000) * 0.025);
            } else {
                variableCharges = (5000 * 0.015) + (5000 * 0.020) + (5000 * 0.025) + ((consumption - 15000) * 0.035);
            }
        }
        
        totalCharges = fixedCharges + variableCharges;
         
        waterBill.setFixedCharges(fixedCharges);
        waterBill.setVariableCharges(variableCharges);
        waterBill.setTotalCharges(totalCharges);
    }
}
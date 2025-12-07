package com.reva.water.dao;

import com.reva.water.bean.WaterBillBean;
import com.reva.water.util.DBUtil;

import java.sql.*;

public class WaterBillDAO {
    
    public String createWaterBill(WaterBillBean waterBill) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = DBUtil.getDBConnection();
            if (conn == null) {
                return "FAIL";
            }
            
            String sql = "INSERT INTO WATERBILL_TB (CONSUMERNO, MONTH, YEAR, START_READING, CURR_READING, " +
                        "CONSUMPTION, CONN_TYPE, FIXED, TOTAL_CHARGES, VAR_CHARGES) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, waterBill.getConsumerNumber());
            pstmt.setString(2, waterBill.getBillMonth());
            pstmt.setString(3, waterBill.getYear());
            pstmt.setLong(4, waterBill.getStartReading());
            pstmt.setLong(5, waterBill.getCurrentReading());
            pstmt.setLong(6, waterBill.getTotalConsumption());
            pstmt.setString(7, waterBill.getConnectionType());
            pstmt.setDouble(8, waterBill.getFixedCharges());
            pstmt.setDouble(10, waterBill.getTotalCharges());
            pstmt.setDouble(9, waterBill.getVariableCharges());
            
            int rowsAffected = pstmt.executeUpdate();
            return (rowsAffected > 0) ? "SUCCESS" : "FAIL";
            
        } catch (SQLException e) {
            e.printStackTrace();
            return "FAIL";
        } finally {
            closeResources(conn, pstmt, null);
        }
    }
    
    public WaterBillBean fetchWaterBill(int consumerNumber, String billMonth, String year) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        WaterBillBean waterBill = null;
        
        try {
            conn = DBUtil.getDBConnection();
            if (conn == null) {
                return null;
            }
            
            String sql = "SELECT * FROM WATERBILL_TB WHERE CONSUMERNO = ? AND MONTH = ? AND YEAR = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, consumerNumber);
            pstmt.setString(2, billMonth);
            pstmt.setString(3, year);
            
            rs = pstmt.executeQuery();
            if (rs.next()) {
                waterBill = new WaterBillBean();
                waterBill.setConsumerNumber(rs.getInt("CONSUMERNO"));
                waterBill.setBillMonth(rs.getString("MONTH"));
                waterBill.setYear(rs.getString("YEAR"));
                waterBill.setStartReading(rs.getLong("START_READING"));
                waterBill.setCurrentReading(rs.getLong("CURR_READING"));
                waterBill.setTotalConsumption(rs.getLong("CONSUMPTION"));
                waterBill.setConnectionType(rs.getString("CONN_TYPE"));
                waterBill.setFixedCharges(rs.getDouble("FIXED"));
                waterBill.setVariableCharges(rs.getDouble("VAR_CHARGES"));
                waterBill.setTotalCharges(rs.getDouble("TOTAL_CHARGES"));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return waterBill;
    }
    
    public boolean waterBillExists(int consumerNumber, String billMonth, String year) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBUtil.getDBConnection();
            if (conn == null) {
                return false;
            }
            
            String sql = "SELECT COUNT(*) FROM WATERBILL_TB WHERE CONSUMERNO = ? AND MONTH = ? AND YEAR = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, consumerNumber);
            pstmt.setString(2, billMonth);
            pstmt.setString(3, year);
            
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            closeResources(conn, pstmt, rs);
        }
        
        return false;
    }
    
    private void closeResources(Connection conn, PreparedStatement pstmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (pstmt != null) pstmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
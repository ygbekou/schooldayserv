package com.esoft.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.repo.DataAdapterResource;

public class JasperReportFill {
	
	public static Connection getConnection() throws SQLException, InstantiationException, IllegalAccessException, ClassNotFoundException {

		Class.forName("com.mysql.jdbc.Driver").newInstance();
		
	    Connection conn = null;
	    Properties connectionProps = new Properties();
	    connectionProps.put("user", "root");
	    connectionProps.put("password", "admin");

	  conn = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/ipnetexp",
	                   connectionProps);
	   
	    System.out.println("Connected to database");
	    return conn;
	}
	
   @SuppressWarnings("unchecked")
   public static void main(String[] args) throws SQLException, InstantiationException, IllegalAccessException, ClassNotFoundException {
      String sourceFileName = "C:\\Myprojects\\ipnetunivserv\\WebContent\\reports\\Blank_A4.jasper";
      String printFileName = null;
      DataAdapterResource dataAdapterResource =
         new DataAdapterResource();
      
      

      Map parameters = new HashMap();
      
      try {
         printFileName = JasperFillManager.fillReportToFile(sourceFileName,
            parameters, getConnection());
         if (printFileName != null) {
            /**
             * 1- export to PDF
             */
            JasperExportManager.exportReportToPdfFile(printFileName,
               "C://test//sample_report.pdf");

            /**
             * 2- export to HTML
             */
            JasperExportManager.exportReportToHtmlFile(printFileName,
               "C://test//sample_report.html");

            /**
             * 3- export to Excel sheet
             */
            JRXlsExporter exporter = new JRXlsExporter();

            exporter.setParameter(JRExporterParameter.INPUT_FILE_NAME,
               printFileName);
            exporter.setParameter(JRExporterParameter.OUTPUT_FILE_NAME,
               "C://test//sample_report.xls");

            exporter.exportReport();
         }
      } catch (JRException e) {
         e.printStackTrace();
      }
   }
   
}
package com.iispl.service;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.iispl.dao.DBConnection;
import com.iispl.model.DataBean;
import com.iispl.model.DataBeanList;
import com.iispl.model.UserDataBean;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class ReportGeneratorWithDB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			DataBeanList dataBeanList = new DataBeanList();
//			Load data
			ArrayList<UserDataBean> dataList = dataBeanList.getUserDataBeanList();
			
//			Load style (means format of pdf)
			JasperReport jasperReport = JasperCompileManager.compileReport("jasper_report_templateDB.jrxml");
			
			/*
			 * JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dataList);
			 */
			/* DB Connection passing as data source */
			Connection connection = DBConnection.getConnection();
			
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("ReportTitle", "Sample Report");
			
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
			
			JasperExportManager.exportReportToPdfFile(jasperPrint, "UserReportDB.pdf");
			System.out.println("Report GenerationSuccessful!");
		}
		
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}

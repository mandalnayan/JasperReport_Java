package com.iispl.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import com.iispl.model.DataBean;
import com.iispl.model.DataBeanList;
import com.iispl.model.UserDataBean;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class ReportGenerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			DataBeanList dataBeanList = new DataBeanList();
//			Load data		
			ArrayList<UserDataBean> dataList = new ArrayList<>();
			String user_name = "Mohan Mandal";
			dataList.add(new UserDataBean(user_name));
			
//			Load style (means format of pdf)
			JasperReport jasperReport = JasperCompileManager.compileReport("NewProjectReport.jrxml");
			
			JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(dataList);
			
			Map<String, Object> parameters = new HashMap<String, Object>();
			parameters.put("ReportTitle", "Sample Report");
			
			JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
			
			JasperExportManager.exportReportToPdfFile(jasperPrint, user_name + "_Report.pdf");
			System.out.println("Report GenerationSuccessful!");
		}
		
		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}

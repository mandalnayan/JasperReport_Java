package com.iispl.service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import com.iispl.model.Invoice;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

public class InvoiceReportGenerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {

			JasperReport jasperReport = JasperCompileManager.compileReport("NewProjectReport.jrxml");

			// Parameter
			Map<String, Object> params = new HashMap<>();			
			Invoice invoice = new Invoice();
			String user_name = "Mr. Ashish Gautam";
			
//			Set parameter value
			params.put("customerName", user_name);

			invoice.setAddress("B-38, Bihar Sethi Marg, Kalkaji, New Delhi");
			invoice.setRelationshipNumber("WWDDD12345");
			invoice.setBillNumber("FT21231001651899");
			invoice.setBillDate("23-Dec-2020");
			invoice.setBillPeriod("26-Oct-2020 to 25-Nov-2020");
			invoice.setPayByDate("07-Dec-2020");
			invoice.setAlternateMobile("7582012469");

			List<Invoice> list = List.of(invoice);
			JRBeanCollectionDataSource ds = new JRBeanCollectionDataSource(list);

			JasperPrint print = JasperFillManager.fillReport(jasperReport, params, ds);
			JasperExportManager.exportReportToPdfFile(print, user_name + "_Report.pdf");
			System.out.println("Report GenerationSuccessful!");
		}

		catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}

	}

}

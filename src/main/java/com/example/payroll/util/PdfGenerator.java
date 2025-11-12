package com.example.payroll.util;

import com.example.payroll.model.Employee;
import com.example.payroll.model.SalaryRecord;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;

import java.io.ByteArrayOutputStream;

public class PdfGenerator {

    public static byte[] generatePayslipPdf(Employee emp, SalaryRecord record) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, baos);
        document.open();

        Font h1 = new Font(Font.HELVETICA, 18, Font.BOLD);
        Font normal = new Font(Font.HELVETICA, 12, Font.NORMAL);

        document.add(new Paragraph("Payslip", h1));
        document.add(new Paragraph(" "));

        document.add(new Paragraph("Employee: " + emp.getName(), normal));
        document.add(new Paragraph("Designation: " + emp.getDesignation(), normal));
        document.add(new Paragraph("Department: " + emp.getDepartment(), normal));
        document.add(new Paragraph("Month: " + record.getMonth(), normal));
        document.add(new Paragraph(" "));

        document.add(new Paragraph("Gross Salary: " + record.getGrossSalary(), normal));
        document.add(new Paragraph("Deductions: " + record.getDeductions(), normal));
        document.add(new Paragraph("Net Salary: " + record.getNetSalary(), normal));

        document.close();
        return baos.toByteArray();
    }
}

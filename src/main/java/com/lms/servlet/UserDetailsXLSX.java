package com.lms.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.lms.app.User;
import com.lms.service.AdditionalFeaturesService;

import java.util.ArrayList;
import java.util.List;


@WebServlet("/userXLSX")
@MultipartConfig
public class UserDetailsXLSX extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Part filePart = request.getPart("file"); // get uploaded file
        InputStream fileContent = filePart.getInputStream();
        DataFormatter formatter = new DataFormatter();
        
        List<User> userDetails=new ArrayList<User>();

        try (Workbook workbook = new XSSFWorkbook(fileContent)) {
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                String userId=formatter.formatCellValue(row.getCell(0));
                String name=formatter.formatCellValue(row.getCell(1));
                String dept= formatter.formatCellValue(row.getCell(2));
                int deptId=0;
                switch(dept) {
                case "CY":
                	deptId=1;
                	break;
                case "CV":
                	deptId=2;
                	break;
                case "MC":
                	deptId=3;
                	break;
                case "EC":
                	deptId=4;
                	break;
                
                }
                long phoneNum=(long) row.getCell(3).getNumericCellValue();
                
                userDetails.add(new User(userId, name, deptId, phoneNum, "Student", "Active"));
            }
        }
        AdditionalFeaturesService additionalFeaturesService=new AdditionalFeaturesService();
        int isUserAdded=0;
		try {
			isUserAdded = additionalFeaturesService.addUser(userDetails);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        if(isUserAdded>0) {
        	 request.setAttribute("success", "File uploaded successfully!");
        } else {
        	 request.setAttribute("unSuccess", "Invalid file format. Only .xlsx allowed.");
        }
        RequestDispatcher rd = request.getRequestDispatcher("UserXLSX.jsp");
        rd.forward(request, response);
    }

}

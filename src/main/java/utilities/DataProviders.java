package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="ProjectData")
	public String[][] getProjectData() throws Exception {
	    String path = ".\\testData\\Projects.xlsx";
	    ExcelUtility xlutil = new ExcelUtility(path);

	    int totalRows = xlutil.getRowCount("Sheet1");
	    int totalCols = xlutil.getCellCount("Sheet1", 1);

	    String data[][] = new String[totalRows][totalCols];

	    for(int i = 1; i <= totalRows; i++) {
	        for(int j = 0; j < totalCols; j++) {
	            data[i-1][j] = xlutil.getCellData("Sheet1", i, j);
	        }
	    }
	    return data;
	}

	@DataProvider(name="TaskData")
	public String[][] getTaskData() throws Exception {
	    String path = ".\\testData\\Tasks.xlsx";
	    ExcelUtility xlutil = new ExcelUtility(path);

	    int totalRows = xlutil.getRowCount("Sheet1");
	    int totalCols = xlutil.getCellCount("Sheet1", 1);

	    String data[][] = new String[totalRows][totalCols];

	    for(int i = 1; i <= totalRows; i++) {
	        for(int j = 0; j < totalCols; j++) {
	            data[i-1][j] = xlutil.getCellData("Sheet1", i, j);
	        }
	    }
	    return data;
	}

}

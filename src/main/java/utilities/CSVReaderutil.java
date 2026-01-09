package utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

public class CSVReaderutil {

	public static List<Map<String, String>> readCsv(String filepath) throws CsvValidationException, IOException {
	List<Map<String,String>>dataList=new ArrayList<>();
	try {
		CSVReader reader =new CSVReader(new FileReader(filepath));
		String[] headers=reader.readNext();
		String []line;
        while ((line = reader.readNext()) != null) {
            Map<String, String> rowData = new HashMap<>();
            for (int i = 0; i < headers.length; i++) {
                rowData.put(headers[i].trim(), line[i].trim());
            }
            dataList.add(rowData);
        }

	} catch (FileNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	return dataList;
	}

}

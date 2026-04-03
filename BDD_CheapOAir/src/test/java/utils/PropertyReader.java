package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {
	
	static String fileName = ".\\src\\test\\resources\\config\\config.properties";
	
	static FileInputStream fis ;
	static Properties prop;
	public static Properties readProperties() {
		
		try {
		fis = new FileInputStream(fileName);
		prop = new Properties();
		prop.load(fis);
		} catch(IOException e) {
			System.out.println("Is not correct");
			e.printStackTrace();
		}
		return prop;
	}

}

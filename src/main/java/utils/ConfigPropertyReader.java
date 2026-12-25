package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import frameworkconstants.FrameworkConstants;

public final class ConfigPropertyReader {

	private ConfigPropertyReader() {
	}

	private static Properties property=new Properties();
	private static HashMap<String, Object> propertiesMap = new HashMap<String, Object>();

	static {
//		System.out.println("inside static block");
		String path = FrameworkConstants.getInstance().getPropertyFilePath();
//		System.out.println(path);
		try (FileInputStream inputStream = new FileInputStream(path)) {
			property.load(inputStream);
//			System.out.println("property "+property);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.exit(0);
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.exit(0);
		}

		for (Map.Entry<Object, Object> temp : property.entrySet()) {
			propertiesMap.put(String.valueOf(temp.getKey()), temp.getValue());
		}

	}
	
	public static Object getValue(Enum key)
	{
		return propertiesMap.get(String.valueOf(key).toLowerCase());
	}

}

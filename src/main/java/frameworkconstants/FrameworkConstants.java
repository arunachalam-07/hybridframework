package frameworkconstants;

import lombok.Getter;

public class FrameworkConstants {
	
	private FrameworkConstants() {}
	
	public static @Getter String propertyFilePath=System.getProperty("user.dir")+"/src/test/resources/config.properties";
	public static @Getter String reportFilePath="index.html";
	private static FrameworkConstants instance=null;
	
	public static FrameworkConstants getInstance()
	{
		if(instance==null)
		{
			instance=new FrameworkConstants();
		}
		return instance;
	}

}

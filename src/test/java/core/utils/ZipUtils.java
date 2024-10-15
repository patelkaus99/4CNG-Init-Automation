package core.utils;

import java.io.File;
import static core.constants.FrameworkConstants.REPORTS_CUCUMBER_LOCATION;
import static core.constants.FrameworkConstants.REPORTS_ZIPPED_FILE_NAME;
import org.zeroturnaround.zip.ZipUtil;

public class ZipUtils {

	public static void zip() {

		ZipUtil.pack(new File(REPORTS_CUCUMBER_LOCATION), new File(REPORTS_ZIPPED_FILE_NAME));

		System.out.println("Zipped Cucumber reports successfuly");
	}

//	public static void main(String[] args) {
//
//		String reportsLocation = "./target/cucumber/";
//		ZipUtil.pack(new File(reportsLocation), new File("CucumberReports.zip"));
//
//	}

}

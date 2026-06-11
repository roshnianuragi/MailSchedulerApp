package com.work.resources;

import java.io.File;

public class FilePathResource {

	public static final String BASE_PATH = "C:/Users/HP/OneDrive/Desktop/Springboot/MailSchedulerApp/files/";

	public static final String REPORT_PATH = BASE_PATH + "reports/";

	public static File getReportFolder() {
		return new File(REPORT_PATH);
	}
}
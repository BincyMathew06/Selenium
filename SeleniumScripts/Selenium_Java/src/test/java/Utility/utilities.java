package Utility;

import static org.testng.Assert.fail;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import io.cucumber.datatable.DataTable;

import javax.xml.bind.DatatypeConverter;

public class utilities {
	
	final static Logger logger = LogManager.getLogger(utilities.class);
	public static Properties prop;
	public static boolean updateDrivers = setDownloadStatus();
	
	/**
	 * Size of the buffer to read/write data
	 */
	private static final int BUFFER_SIZE = 4096;

	public static void main(String[] args) {
		getAbsoluteArtifactPath();

	}
	
	public static boolean setDownloadStatus() {
		// The -D property is a key/value pair; however, during code review a decision was
		// made to key off the presence of the property. This means setting skipDriverUpdate
		// to 'no' or 'false' will still skip the driver download.
			
		String skipDownload = System.getProperty("skipDriverUpdate");
			
		if (skipDownload == null) {
			return true;
		}
		
		return false;
	}

	public static void logFields(Object obj) {
		Class<?> class1 = obj.getClass();
		logger.info("Class name - " + class1);

		for (Field field : class1.getDeclaredFields()) {
			try {
				Object value = field.get(obj);
				if (value != null) {
					logger.info(field.getName() + "=" + value);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

	/**
	 * Compares the field values of 2 objects. List of fields are passed as a
	 * parameter to compare, 'fieldToCompare' list.
	 * Objects with fields of types with a meaningful implementation of Equals method can be 
	 * compared using this helper method. 
	 * Returns a list of errors if there is any comparison errors
	 */
	
	public static List<String> compareObjects(Object obj1, Object obj2, List<String> fieldsToCompare) {
		Class<?> class1 = obj1.getClass();
		Class<?> class2 = obj2.getClass();

		List<String> unequalFields = new ArrayList<String>();
		for (String fieldName : fieldsToCompare) {

			try {
				Field f1 = class1.getDeclaredField(fieldName);
				Object val1 = f1.get(obj1);
				Field f2 = class2.getDeclaredField(fieldName);
				Object val2 = f2.get(obj2);
				if (!val1.equals(val2)) {
					unequalFields.add(fieldName);
					logger.info("Fields are not equal, FieldName - " + fieldName);
					logger.info("value1 =  " + val1 + ", value2 = " + val2);
				}
			} catch (Exception e) {
				e.printStackTrace();
				logger.info(fieldName + " comparison failed ");
				unequalFields.add(fieldName);
			}

		}

		return unequalFields;
	}

	public static void implicitWait(int time) {
		logger.debug("implicitly waiting " + time + " milliseconds");
		try {
			Thread.sleep(time);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public static void cleanUp() {
		try {
			logger.debug("Performing cleanup functions");
			killDrivers();
			
			if(updateDrivers == true) {
				logger.debug("-D flag skipDriverUpdate is not set, so existing drivers will be deleted");
				deleteArtifacts();
			}
			
			logger.debug("Cleanup functions performed");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void killDrivers() throws IOException {
		removeprocess("chromedriver.exe");
		removeprocess("geckodriver.exe");
	}

	public static void removeprocess(String processToBeKilled) throws IOException {
		if (isProcessRunning(processToBeKilled)) {
			killProcess(processToBeKilled);
		}
	}

	public static boolean isProcessRunning(String serviceName) throws IOException {
		Process p = Runtime.getRuntime().exec("tasklist");
		BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
		String line;
		while ((line = reader.readLine()) != null) {
			if (line.contains(serviceName)) {
				return true;
			}
		}
		return false;
	}

	public static void killProcess(String serviceName) throws IOException {
		Runtime.getRuntime().exec("taskkill /F /IM " + serviceName);
		logger.info("process " + serviceName + " was killed.");
	}

	public static void reportInfo(String message) {
		Reporter.log(message);
	}

	public static void reportFail(String message) {
		Reporter.log("Fail: " + message);
	}

	public static String getTimestamp() {
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		Long time = timestamp.getTime();
		String t = time.toString();
		return t;
	}

	public static String getUnqiueNumber(int num) {
		String unqiue = getTimestamp();
		String shorten = unqiue.substring(unqiue.length() - (num + 3), num);
		return shorten;
	}

	public static String RandomNumber() {
		double number = Math.random();
		number = number * 10000;
		int personNumber = (int) (number);
		return "" + personNumber;
	}

	public static String RandNumSize() {
		SecureRandom random = new SecureRandom();
		int num = random.nextInt(100000);
		String formatted = String.format("%05d", num);
		return formatted;
	}

	public static void deleteArtifacts() {
		String path = getAbsoluteArtifactPath();
		File file = new File(path);
		deleteFolder(file);
	}

	public static void deleteFolder(File folder) {
		File[] files = folder.listFiles();
		if (files != null) {
			for (File f : files) {
				if (f.isDirectory()) {
					deleteFolder(f);
				} else {
					f.delete();
				}
			}
		}
		folder.delete();
	}
	
	public static boolean IsDirectoryPresent(String directorypath) throws Exception {
		File f = new File(directorypath);
		if ((f.exists()) && (f.isDirectory())) {
			logger.debug("directory exists");
			return true;
		}
		logger.error("directory \"" + directorypath + "\" doesn't exist");
		return false;
	}
	
	public static boolean IsFilePresent(String fullpath) throws Exception {
		File f = new File(fullpath);
		if ((f.exists()) && (f.isFile())) {
			logger.debug("file exists");
			return true;
		}
		logger.error("file \"" + fullpath + "\" doesn't exist");
		return false;
	}
	
	public static void writeToPropertiesFile(String propertiesPath, String key, String value) {
		prop = new Properties();
		File propertiesFile = new File(propertiesPath);
		try {
			FileOutputStream xlsFos = new FileOutputStream(propertiesFile, true);
			prop.setProperty(key, value);
			prop.store(xlsFos, null);
			xlsFos.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static String ReadFromPropertiesFile(String propertiesPath, String key) {
		prop = new Properties();
		File propertiesFile = new File(propertiesPath);
		String value = null;
		try {
			FileInputStream fileInput = new FileInputStream(propertiesFile);
			prop.load(fileInput);
			value = prop.getProperty(key);
			fileInput.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return value;
	}
	
	/**
	 * Deletes a file and returns true for successful deletion
	 * Returns false if file does not exist
	 * @param filePath
	 * @return boolean
	 */
	public static boolean deleteFileIfExists(String filePath) {
		File file = null;
		try {
			file = new File(filePath);
			return Files.deleteIfExists(file.toPath()); 
		} catch (Exception e) {
			Assert.assertTrue(false);
			return false;
		}
	}
	
	public static String getAbsoluteArtifactPath() {
		String artifactPath = "\\Test_Automation\\COMMON\\src\\main\\resources\\artifacts\\";
		String userPath = System.getProperty("user.dir");
		String[] split = userPath.split("Test_Automation");
		String finalUserPath = split[0];
		String getAbsoluteArtifactPath = finalUserPath + artifactPath;
		return getAbsoluteArtifactPath;
	}

	public static String getDate(int incrementdate) {
		Calendar c = Calendar.getInstance();
		c.add(Calendar.DATE, incrementdate);
		String date = new SimpleDateFormat("MM/dd/yyyy").format(c.getTime());
		return date;
	}

	public static String getTodayDateAndTime() {
		DateFormat dateFormat = new SimpleDateFormat("MM-dd-yyyy hh:mm:ss");
		Date date = new Date();
		return dateFormat.format(date);
	}

	public static String getFutureDate(int days) {
		LocalDate date = LocalDate.now();
		date = date.plusDays(days);
		return date.format(DateTimeFormatter.ofPattern("M/d/yy"));
	}

	public static String formatDate(String date, String format) {
		return LocalDate.parse(date, DateTimeFormatter.ofPattern(format)).toString();
	}

	public static String getFutureDateInSpecificFormat(int days, String dateformat) {
		DateFormat dateFormat = new SimpleDateFormat(dateformat);
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_YEAR, days);
		Date tomorrow = calendar.getTime();
		return dateFormat.format(tomorrow);
	}

	public static int dateCompare(String Date1, String Date2) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date date1 = null;
		try {
			date1 = sdf.parse(Date1);
		} catch (ParseException e) {
			logger.debug("Date comparison failed ");
			e.printStackTrace();
		}
		Date date2 = null;
		try {
			date2 = sdf.parse(Date2);
		} catch (ParseException e) {
			Assert.fail("Date comparison failed ");
			e.printStackTrace();
		}

		// logger.info("date1 : " + sdf.format(date1));
		// logger.info("date2 : " + sdf.format(date2));

		int result = date1.compareTo(date2);
		// logger.info("result: " + result);

//        if (result == 0) {
//        	logger.info("Date1 is equal to Date2");
//        } else if (result > 0) {
//        	logger.info("Date1 is after Date2");
//        } else if (result < 0) {
//        	logger.info("Date1 is before Date2");
//        } else {
//        	logger.info("How to get here?");
//        }
		return result;
	}

	/**
	 * Extracts a zip file specified by the zipFilePath to a directory specified by
	 * destDirectory (will be created if does not exists)
	 * 
	 * @param zipFilePath
	 * @param destDirectory
	 * @throws IOException
	 */
	public static void unzip(String zipFilePath, String destDirectory) throws IOException {
		File destDir = new File(destDirectory);
		if (!destDir.exists()) {
			destDir.mkdir();
		}
		ZipInputStream zipIn = new ZipInputStream(new FileInputStream(zipFilePath));
		ZipEntry entry = zipIn.getNextEntry();
		// iterates over entries in the zip file
		while (entry != null) {
			String filePath = destDirectory + File.separator + entry.getName();
			if (!entry.isDirectory()) {
				// if the entry is a file, extracts it
				extractFile(zipIn, filePath);
				logger.debug(filePath + " is extracted");
			} else {
				// if the entry is a directory, make the directory
				File dir = new File(filePath);
				dir.mkdir();
				logger.debug(dir + " is created");
			}
			zipIn.closeEntry();
			entry = zipIn.getNextEntry();
		}
		zipIn.close();
	}

	/**
	 * Extracts a zip entry (file entry)
	 * 
	 * @param zipIn
	 * @param filePath
	 * @throws IOException
	 */
	public static void extractFile(ZipInputStream zipIn, String filePath) throws IOException {
		BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath));
		byte[] bytesIn = new byte[BUFFER_SIZE];
		int read = 0;
		while ((read = zipIn.read(bytesIn)) != -1) {
			bos.write(bytesIn, 0, read);
		}
		bos.close();
	}


	// q:cucumber dataTable.asLists raw
	// https://stackoverflow.com/questions/46130455/how-to-convert-a-datatable-in-cucumber-to-a-list-of-objects
	public static List<String> dataTableToList(DataTable dataTable, int index) {
		ArrayList<String> cleanedList = new ArrayList<String>();
		List<List<String>> data = dataTable.asLists(String.class);
		List<String> dataList = data.stream().map(it -> it.get(index)).collect(Collectors.toList());
		for (String dataValues : dataList) {
			String value = dataValues.replace("\"", "");
			cleanedList.add(value);
		}
		return cleanedList;
	}

	public static Map<String, String> dataTableToMap(DataTable dataTable) {
		Map<String, String> map = new HashMap<String, String>();
		ArrayList<String> keyList = new ArrayList<String>();
		List<List<String>> key = dataTable.asLists(String.class);
		List<String> dataList1 = key.stream().map(it -> it.get(0)).collect(Collectors.toList());
		for (String dataValues : dataList1) {
			String value1 = dataValues.replace("\"", "");
			keyList.add(value1);
		}
		List<List<String>> value = dataTable.asLists(String.class);
		List<String> dataList2 = value.stream().map(it -> it.get(1)).collect(Collectors.toList());
		for (String dataValues : dataList2) {
			String value2 = dataValues.replace("\"", "");
			keyList.add(value2);
		}
		return map;
	}

	public static boolean areValuesInList(List<String> expected, List<String> actual) {
		boolean areValuesInList = false;
		for (String str : expected) {
			if (actual.contains(str)) {
				areValuesInList = true;
			} else {
				areValuesInList = false;
				break;
			}
		}
		return areValuesInList;
	}

	public static boolean areListsEqual(List<String> expected, List<String> actual) {
		if (expected == null && actual == null) {
			return true;
		}
		if ((expected == null && actual != null) || expected != null && actual == null
				|| expected.size() != actual.size()) {
			return false;
		}
		Collections.sort(expected);
		Collections.sort(actual);
		return expected.equals(actual);
	}

	/**
	 * returns true if given element is clearable
	 * 
	 * @param element
	 * @return boolean true if clearable
	 */
	public static boolean elementIsClearable(WebElement element) {
		String tag = element.getTagName().toLowerCase();
		switch (tag) {
		case "textarea":
			return true;
		case "input":
			String type = element.getAttribute("type").toLowerCase();
			switch (type) {
			case "text":
			case "password":
				return true;
			}
		}
		return false;
	}

	/**
	 * implicit wait given milliseconds until element exists
	 * 
	 * @param element
	 * @param time
	 * @return boolean
	 */
	public static boolean waitUntilElementExists(WebElement element, int time) {
		Exception nfe = null;
		for (int n = 0; n < 30; n++) {
			try {
				element.isDisplayed();
				return true;
			} catch (NotFoundException e) {
				nfe = e;
			}
			utilities.implicitWait(time);
		}
		fail("Element not found after 30 seconds: " + nfe.getMessage() + Arrays.toString(nfe.getStackTrace()));
		return false;
	}

	/**
	 * returns text array of text from each of the given elements in elementArray
	 * 
	 * @param textArray
	 * @return ArrayList<String> of text from given textArray
	 */
	public static ArrayList<String> compilePageTextArray(List<WebElement> elementArray) {
		ArrayList<String> textArray = new ArrayList<>();
		for (WebElement elements : elementArray) {
			// condense whitespace to make up for line breaks etc.
			textArray.add(elements.getText().replaceAll("\\s+", " "));
		}
		// The web page results includes empty cells; remove them.
		textArray.removeAll(Arrays.asList(" ", "", null));
		return textArray;
	}

	/**
	 * Tests if given WebElement exists
	 * 
	 * @param e
	 * @return
	 */
	public static boolean testIfElementExists(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (NoSuchElementException nsee) {
			return false;
		}
	}

	public static String generateMD5Hash(String file) {
		String checksum = null;
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			md.update(Files.readAllBytes(Paths.get(file)));
			byte[] digest = md.digest();
			checksum = DatatypeConverter.printHexBinary(digest);
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		logger.debug("Checksum from local file: " + checksum);

		return checksum;
	}

	public static void printenv() {
		printenv(null);
	}

	public static void printenv(String envVarName) {
		try {
			if ((envVarName == null) 

					|| envVarName.isEmpty()) {
				Map<String, String> winEnv = System.getenv();
				StringBuilder sbKey = new StringBuilder();
				Set<String> entries = winEnv.keySet();
				Iterator<String> key = entries.iterator();

				while (key.hasNext()) {
					sbKey.delete(0, sbKey.length());
					sbKey.append(key.next());
					logger.debug("[ENV] " + sbKey.toString() + " = " + winEnv.get(sbKey.toString()));
				}
			}

			else {
				logger.debug("[ENV] " + envVarName + " = " + System.getenv(envVarName));
			}
		}

		catch (SecurityException e) {
			logger.error("SecurityException");
			logger.error(e.getMessage());
			return;
		}

		catch (NullPointerException e) {
			logger.error("NullPointerException");
			logger.error(e.getMessage());
			return;
		}

		catch (StringIndexOutOfBoundsException e) {
			logger.error("StringIndexOutOfBoundsException");
			logger.error(e.getMessage());
		}
	}

	/*
	 * You can retrieve the entire Windows Environment with System.getenv( ) or
	 * provide a string to get a specific environment variable; however, java
	 * doesn't have a corresponding setenv( ) method.
	 */

	public static void setenv(String envVarName, String appendValue) {
		try {
			StringBuilder sbEnvVarValue = null;

			if ((envVarName == null) ||  envVarName.isEmpty()) {
				sbEnvVarValue = new StringBuilder();
			}

			else {
				sbEnvVarValue = new StringBuilder(System.getenv(envVarName));
			}

			if (sbEnvVarValue.toString().endsWith(";")) {
				sbEnvVarValue.append(appendValue);
			}

			else {
				sbEnvVarValue.append(";" + appendValue);
			}

			ProcessBuilder pb = new ProcessBuilder("CMD.exe", "/C", "SET");
			pb.redirectErrorStream(true);
			Map<String, String> env = pb.environment();
			env.put(envVarName, sbEnvVarValue.toString());
		}

		catch (SecurityException e) {
			logger.error("SecurityException");
			logger.error(e.getMessage());
			return;
		}

		catch (NullPointerException e) {
			logger.error("NullPointerException");
			logger.error(e.getMessage());
			return;
		}

		catch (IllegalArgumentException e) {
			logger.error("IllegalArgumentException");
			logger.error(e.getMessage());
			return;
		}

		catch (UnsupportedOperationException e) {
			logger.error("UnsupportedOperationException");
			logger.error(e.getMessage());
			return;
		}

		catch (ClassCastException e) {
			logger.error("ClassCastException");
			logger.error(e.getMessage());
			return;
		}
	}

	/**
	 * Get an environment variable value based on a given key, also works for
	 * getting values set from the 'Variables' tab in ADO Pipelines.
	 * https://docs.microsoft.com/en-us/azure/devops/pipelines/build/variables?view=azure-devops&tabs=yaml
	 * 
	 * @param key
	 * @return value
	 */
	public static String getenv(String key) {
		String value = null;
		try {
			value = System.getenv(key);
		} catch (Exception e) {
			logger.error("GetEnvException");
			logger.error(e.getMessage());
		}
		return value;
	}

	/**
	 * Returns a String Map of all environment variables also works for getting
	 * values set from the 'Variables' tab in ADO Pipelines.
	 * 
	 * @return
	 */
	public static Map<String, String> getenv() {
		Map<String, String> valueMap = null;
		try {
			valueMap = System.getenv();
		} catch (Exception e) {
			logger.error("GetEnvException");
			logger.error(e.getMessage());
		}
		return valueMap;
	}
	

    /**
     * Convert List<String> to Map<String, String> of key pairs based on given delimiter 
     * If no delimiter is found then return as a single key value
     *
     * @param inputList
     * @return Map<String, String>
     */
    public static Map<String, String> convertListToMap(List<String> inputList, String delimiter) {
        Map<String, String> actualTestData = new HashMap<String, String>();
        for (String lineItemText : inputList) {
            String value = "";
            String key = "";
            String[] currentLineItemPair =
                lineItemText.split(delimiter); 
            try {
                if (currentLineItemPair.length > 1) { // Array boundary Safety check
                    value = currentLineItemPair[1];
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            key = currentLineItemPair[0];
            actualTestData.put(key.trim(), value.trim());
        }
        return actualTestData;
    }

}

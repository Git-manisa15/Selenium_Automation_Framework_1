package MyAutomatedProject.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Utility class to read JSON test data from the project data folder and
 * convert it into List<HashMap<String,String>> format for use by
 * TestNG DataProviders.
 */
public class DataReader {

	/**
	 * Reads the PurchaseOrder.json file and converts it into a list of maps.
	 *
	 * @return list of maps representing JSON objects
	 * @throws IOException when file cannot be read or parsed
	 */
	public List<HashMap<String, String>> getJsonDatatoMap() throws IOException {
		// Read the JSON content from file
		String jsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir")
				+ "\\src\\test\\java\\MyAutomatedProject\\data\\PurchaseOrder.json"), StandardCharsets.UTF_8);

		// Convert JSON string to List<HashMap<String,String>> using Jackson
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return data;
	}

}

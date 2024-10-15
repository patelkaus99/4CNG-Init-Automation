package core.utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JacksonUtils {

	public static <T> T deserializeJson(String fileName, Class<T> T) throws IOException {
		InputStream inputStream = JacksonUtils.class.getClassLoader().getResourceAsStream(fileName);
		if (inputStream ==null){
			throw new FileNotFoundException("System cannot file the file at "+fileName);
		}
		ObjectMapper objectMapper = new ObjectMapper();
		return objectMapper.readValue(inputStream, T);
	}
}

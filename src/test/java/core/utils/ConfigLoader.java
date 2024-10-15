package core.utils;

import static core.constants.FrameworkConstants.DIRECTORY_ENV_CONFIG;
import static core.constants.FrameworkConstants.ENV_CONFIG_INT;
import static core.constants.FrameworkConstants.ENV_CONFIG_PROD;
import static core.constants.FrameworkConstants.ENV_CONFIG_TEST;
import static core.constants.FrameworkConstants.ENV_CONFIG_STG;
import static core.constants.FrameworkConstants.PARAMETER_ENV;

import java.util.Properties;

import core.enums.EnvType;

public class ConfigLoader {

	private static final String BASE_URL = "baseUrl";
	private static final String API_URL = "apiUrl";
	private static final String CLIENT_PORTAL_URL = "clientPortalUrl";
	private static final String MAILTRAP_URL = "mailtrapUrl";
	private Properties properties;
	private static ConfigLoader configLoader;

	private ConfigLoader() {
		String env = System.getProperty(PARAMETER_ENV, String.valueOf(EnvType.TEST));

		switch (EnvType.valueOf(env)) {

		case INT: {
			properties = PropertyUtils.propertyLoader(DIRECTORY_ENV_CONFIG + ENV_CONFIG_INT);
			break;
		}
		case STG: {
			properties = PropertyUtils.propertyLoader(DIRECTORY_ENV_CONFIG + ENV_CONFIG_STG);
			break;
		}

		case TEST: {
			properties = PropertyUtils.propertyLoader(DIRECTORY_ENV_CONFIG + ENV_CONFIG_TEST);
			break;
		}

		case PROD: {
			properties = PropertyUtils.propertyLoader(DIRECTORY_ENV_CONFIG + ENV_CONFIG_PROD);
			break;
		}
		default:
			throw new IllegalStateException("INVALID ENV: " + env);
		}
	}

	public static ConfigLoader getInstance() {
		if (configLoader == null) {
			configLoader = new ConfigLoader();
		}
		return configLoader;
	}

	public String getBaseUrl() {
		return getPropertyValue(BASE_URL);
	}

	public String getApiUrl() {
		return getPropertyValue(API_URL);
	}

	public String getClientPortalUrl() {
		return getPropertyValue(CLIENT_PORTAL_URL);
	}

	public String getMailtrapUrl() {
		return getPropertyValue(MAILTRAP_URL);
	}

	private String getPropertyValue(String propertyKey) {
		String prop = properties.getProperty(propertyKey);
		if (prop != null) {
			return prop.trim();
		} else {
			throw new RuntimeException("Property " + propertyKey + " is not specified in the config.properties file");
		}
	}
	
	
}

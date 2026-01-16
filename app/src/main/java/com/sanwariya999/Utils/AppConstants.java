package com.sanwariya999.Utils;

public final class AppConstants {
	private AppConstants() {
	}

	// ============================================
	// BASE URLS - All server URLs centralized here
	// ============================================
	public static final String BASE_DOMAIN = "matkajunction.online";
	public static final String BASE_URL = "https://" + BASE_DOMAIN + "/Sanwariya999_AdminPanel/adminkolkataff/api/";
	public static final String FALLBACK_BASE_URL = "https://" + BASE_DOMAIN
			+ "/Sanwariya999_AdminPanel/adminkolkataff/";

	// API Endpoints
	public static final String UPDATE_CHECK_URL = "https://" + BASE_DOMAIN
			+ "/Sanwariya999_AdminPanel/ApkVersionCheck.json";

	// Landing Page URLs
	public static final String LANDING_PAGE_URL = "https://" + BASE_DOMAIN
			+ "/Sanwariya999_AdminPanel/LandingPage/Index.html";
	public static final String LANDING_PAGE_FALLBACK_URL = "https://" + BASE_DOMAIN + "/LandingPage/Index.html";

	// External Service URLs (for reference - these are standard)
	public static final String TELEGRAM_BASE_URL = "https://telegram.me/";
	public static final String WHATSAPP_API_URL = "http://api.whatsapp.com/send?phone=";

	// DNS IP (for custom DNS resolver)
	public static final String DNS_IP = "31.97.235.30";

	// SharedPreferences files/keys
	public static final String PREF_CUSTOMER_DETAILS = "CustomerDetails";
	public static final String PREF_APP_DATA = "AppData";

	// Intent extras
	public static final String EXTRA_UPDATE_URL = "extra_update_url";
}

package com.kolkataffplayResultAp.Utils;

public final class AppConstants {
	private AppConstants() {}

	// Self-hosted update JSON endpoint (can be updated server-side)
	public static final String UPDATE_CHECK_URL = "https://matkajunction.online/AdminPanel/adminkolkataff/app-update.json";

	// SharedPreferences files/keys
	public static final String PREF_CUSTOMER_DETAILS = "CustomerDetails";
	public static final String PREF_APP_DATA = "AppData";

	// Intent extras
	public static final String EXTRA_UPDATE_URL = "extra_update_url";
}


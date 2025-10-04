package com.kolkataffplayResultAp.Utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;

import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class UpdateChecker {

	private final Activity activity;
	private final OkHttpClient httpClient;

	public UpdateChecker(Activity activity) {
		this.activity = activity;
		this.httpClient = new OkHttpClient.Builder().build();
	}

	/**
	 * Parse version string like "1.0.0" to double like 1.0
	 * Handles versions like 1.0.0, 1.1.0, 2.0.0, etc.
	 */
	private double parseVersionToDouble(String versionName) {
		try {
			// Split by dots and take first two parts (major.minor)
			String[] parts = versionName.split("\\.");
			if (parts.length >= 2) {
				return Double.parseDouble(parts[0] + "." + parts[1]);
			} else if (parts.length == 1) {
				return Double.parseDouble(parts[0]);
			}
		} catch (Exception e) {
			// If parsing fails, return 0.0
		}
		return 0.0;
	}

	public void checkAndPrompt() {
		Request request = new Request.Builder()
				.url(AppConstants.UPDATE_CHECK_URL)
				.get()
				.build();

		httpClient.newCall(request).enqueue(new Callback() {
			@Override
			public void onFailure(Call call, IOException e) {
				// Ignore silently for now
			}

			@Override
			public void onResponse(Call call, Response response) throws IOException {
				if (!response.isSuccessful()) return;
				String body = response.body() != null ? response.body().string() : null;
				if (body == null || body.isEmpty()) return;
				try {
					JSONObject json = new JSONObject(body);
					double latest = json.optDouble("latest_version_code", -1);
					double minSupported = json.optDouble("min_supported_version_code", -1);
					boolean force = json.optBoolean("force_update", false);
					final String updateUrl = json.optString("update_url", null);

					// Get current version name (e.g., "1.0.0") and convert to double for comparison
					String currentVersionName = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 0).versionName;
					double current = parseVersionToDouble(currentVersionName);

					if ((force && latest > 0 && current < latest) || (minSupported > 0 && current < minSupported)) {
						showForceDialog(updateUrl);
					} else if (latest > 0 && current < latest) {
						showSoftDialog(updateUrl);
					}
				} catch (Exception e) {
					// Log the error for debugging
					e.printStackTrace();
				}
			}
		});
	}

    private void showForceDialog(final String url) {
        activity.runOnUiThread(new Runnable() {
            @Override
            public void run() {
                // Build a custom content view with two equal buttons
                final int padding = (int) (activity.getResources().getDisplayMetrics().density * 16);
                final int buttonHeight = (int) (activity.getResources().getDisplayMetrics().density * 44);
                final int darkBlue = android.graphics.Color.parseColor("#7B1FA2");

                android.widget.LinearLayout root = new android.widget.LinearLayout(activity);
                root.setOrientation(android.widget.LinearLayout.VERTICAL);
                root.setPadding(padding, padding, padding, padding);

                android.widget.TextView msg = new android.widget.TextView(activity);
                msg.setText("A new version is available. Please update to continue.");
                msg.setTextColor(android.graphics.Color.BLACK);
                msg.setTextSize(16);
                msg.setPadding(0, 0, 0, padding);
                root.addView(msg);

                android.widget.LinearLayout bar = new android.widget.LinearLayout(activity);
                bar.setOrientation(android.widget.LinearLayout.HORIZONTAL);
                bar.setWeightSum(2f);

                android.widget.Button btnUpdate = new android.widget.Button(activity);
                android.widget.LinearLayout.LayoutParams lp1 = new android.widget.LinearLayout.LayoutParams(0, buttonHeight, 1f);
                lp1.setMarginEnd(padding / 2);
                btnUpdate.setLayoutParams(lp1);
                btnUpdate.setText("UPDATE");
                btnUpdate.setAllCaps(true);
                btnUpdate.setBackgroundColor(darkBlue);
                btnUpdate.setTextColor(android.graphics.Color.WHITE);

                android.widget.Button btnClose = new android.widget.Button(activity);
                android.widget.LinearLayout.LayoutParams lp2 = new android.widget.LinearLayout.LayoutParams(0, buttonHeight, 1f);
                lp2.setMarginStart(padding / 2);
                btnClose.setLayoutParams(lp2);
                btnClose.setText("CLOSE");
                btnClose.setAllCaps(true);
                btnClose.setBackgroundColor(darkBlue);
                btnClose.setTextColor(android.graphics.Color.WHITE);

                bar.addView(btnUpdate);
                bar.addView(btnClose);
                root.addView(bar);

                final AlertDialog dialog = new AlertDialog.Builder(activity)
                        .setTitle("Update required")
                        .setView(root)
                        .setCancelable(false)
                        .create();

                btnUpdate.setOnClickListener(new android.view.View.OnClickListener() {
                    @Override
                    public void onClick(android.view.View v) {
                        openUrl(url);
                        dialog.dismiss();
                        activity.finishAffinity();
                    }
                });

                btnClose.setOnClickListener(new android.view.View.OnClickListener() {
                    @Override
                    public void onClick(android.view.View v) {
                        dialog.dismiss();
                        activity.finishAffinity();
                    }
                });

                dialog.show();
            }
        });
    }

	private void showSoftDialog(final String url) {
		activity.runOnUiThread(new Runnable() {
			@Override
			public void run() {
					AlertDialog dialog = new AlertDialog.Builder(activity)
							.setTitle("Update available")
							.setMessage("We have added new features. Update now?")
							.setPositiveButton("UPDATE", new DialogInterface.OnClickListener() {
								@Override
								public void onClick(DialogInterface d, int which) {
									openUrl(url);
								}
							})
							.setNegativeButton("LATER", null)
							.create();

						dialog.setOnShowListener(new DialogInterface.OnShowListener() {
						@Override
						public void onShow(DialogInterface d) {
							try {
								int bg = android.graphics.Color.parseColor("#7B1FA2");
								android.widget.Button pos = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
								android.widget.Button neg = dialog.getButton(AlertDialog.BUTTON_NEGATIVE);
								if (pos != null) { pos.setBackgroundColor(bg); pos.setTextColor(android.graphics.Color.WHITE); }
								if (neg != null) { neg.setBackgroundColor(bg); neg.setTextColor(android.graphics.Color.WHITE); }
							} catch (Exception ignored) {}
						}
					});

					dialog.show();
			}
		});
	}

	private void openUrl(String url) {
		try {
			if (url == null || url.trim().isEmpty()) return;
			Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
			i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
			activity.startActivity(i);
		} catch (Exception ignored) {}
	}
}



package com.kolkataffplayResultAp.NavigationPackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.kolkataffplayResultAp.Activity.HomePageActivity;
import com.kolkataffplayResultAp.Classes.ProgressBar;
import com.kolkataffplayResultAp.Connection.ApiConfig;
import com.kolkataffplayResultAp.Connection.AppConfig;
import com.kolkataffplayResultAp.Models.AdminDetaisModel;
import com.kolkataffplayResultAp.Models.DataResponse;
import com.kolkataffplayResultAp.Mvvm.DataViewModel;
import com.kolkataffplayResultAp.R;
import com.kolkataffplayResultAp.RoomDatabase.ProfileDetailListTable;
import com.kolkataffplayResultAp.RoomDatabase.RoomViewModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.app.Activity.RESULT_OK;
import static android.app.Activity.RESULT_CANCELED;
import static android.content.Context.MODE_PRIVATE;

public class AddFundsFragment extends Fragment implements View.OnClickListener {

	View view;
	private TextView payButton;
	private EditText fieldAmount;
	private TextView quick500, quick1000, quick2000, quick5000;
	String memberId;
	String transactionId;
	String amount;
	float f;
	LinearLayout layout;
	ProgressBar progressBar;
	CardView success;
	AppCompatButton btnSuccess;
	RelativeLayout relativeLayout;
	Double i;
	DataViewModel mainViewModel;
	private RoomViewModel noteViewModel;
	String whatsappNumber;
	TextView txtWalletBalance;
	int minimumdepositamount=0,maximumdepositamount=0;
	TextView txt_minamount;
    TextView txt_maxamount;
	LinearLayout layoutGoogle,layoutPhonepe,layoutPaytm;
	int type=0;
	TextView txt_othernote,txt_paytmnote,txt_phonepenote,txt_googlepaynote;
	String paytm_upi,phonpe_upi,googlepay_upi,other_upi;
	String paymenttype="";

	RadioGroup radiogropPaymetMode;
	// Removed checkboxes - now using direct icon selection

	private void updateSelectionUI() {
		// Reset all icons to unselected state
		if (layoutGoogle != null) {
			layoutGoogle.setBackgroundColor(getResources().getColor(android.R.color.transparent));
			layoutGoogle.setElevation(0f);
		}
		if (layoutPhonepe != null) {
			layoutPhonepe.setBackgroundColor(getResources().getColor(android.R.color.transparent));
			layoutPhonepe.setElevation(0f);
		}
		if (layoutPaytm != null) {
			layoutPaytm.setBackgroundColor(getResources().getColor(android.R.color.transparent));
			layoutPaytm.setElevation(0f);
		}

		// Highlight selected icon
		if (type == 1 && layoutGoogle != null) {
			layoutGoogle.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
			layoutGoogle.setElevation(8f);
		} else if (type == 2 && layoutPhonepe != null) {
			layoutPhonepe.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
			layoutPhonepe.setElevation(8f);
		} else if (type == 3 && layoutPaytm != null) {
			layoutPaytm.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
			layoutPaytm.setElevation(8f);
		}
	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
		view = inflater.inflate(R.layout.fragment_add_funds, container, false);
		SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", MODE_PRIVATE);
		memberId = sharedPreferences.getString("CustomerId", "");
		initViews();
		mutablelivedata();

		return view;
	}

	private void initViews() {
		HomePageActivity.isHomeFragment = false;
		noteViewModel = new ViewModelProvider(this).get(RoomViewModel.class);
		relativeLayout = view.findViewById(R.id.addMoneytopLayout);
		txtWalletBalance = view.findViewById(R.id.txtWalletBalance);

		progressBar = new ProgressBar(getActivity());
		payButton = view.findViewById(R.id.addmoney);
		fieldAmount = view.findViewById(R.id.wallet_amount_add);
		quick500 = view.findViewById(R.id.quick_500);
		quick1000 = view.findViewById(R.id.quick_1000);
		quick2000 = view.findViewById(R.id.quick_2000);
		quick5000 = view.findViewById(R.id.quick_5000);
		success = view.findViewById(R.id.successAddmoneyCard);
		btnSuccess = view.findViewById(R.id.successAddMoneyBtn);
		btnSuccess.setOnClickListener(this::onClick);
		txt_minamount=view.findViewById(R.id.txt_minamount);
        txt_maxamount=view.findViewById(R.id.txt_maxamount);
		layout=view.findViewById(R.id.layout_addFunds);
		success.setVisibility(View.GONE);
		payButton.setOnClickListener(this::onClick);
		View.OnClickListener quickFill = new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				String value = ((TextView) v).getText().toString();
				fieldAmount.setText(value);
			}
		};
		if (quick500 != null) quick500.setOnClickListener(quickFill);
		if (quick1000 != null) quick1000.setOnClickListener(quickFill);
		if (quick2000 != null) quick2000.setOnClickListener(quickFill);
		if (quick5000 != null) quick5000.setOnClickListener(quickFill);
		relativeLayout.setOnClickListener(this);

		// Enable marquee programmatically for compatibility with older build tools
		TextView marquee = view.findViewById(R.id.addFundsNote);
		if (marquee != null) {
			marquee.setSelected(true);
		}

		// Direct icon selection - no checkboxes needed

		txt_othernote = view.findViewById(R.id.txt_othernote);
		txt_paytmnote = view.findViewById(R.id.txt_paytmnote);
		txt_phonepenote =view.findViewById(R.id.txt_phonepenote);
		txt_googlepaynote = view.findViewById(R.id.txt_googlepaynote);

		layoutGoogle=view.findViewById(R.id.layoutGoogle);
		layoutGoogle.setOnClickListener(this);

		layoutPhonepe=view.findViewById(R.id.layoutPhonepe);
		layoutPhonepe.setOnClickListener(this);

		layoutPaytm=view.findViewById(R.id.layoutPaytm);
		layoutPaytm.setOnClickListener(this);

		payButton.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				amount = fieldAmount.getText().toString().trim();
				if (!amount.isEmpty()) {
					if (Integer.parseInt(amount) < minimumdepositamount) {
						Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
					}
					else if (Integer.parseInt(amount) > maximumdepositamount) {
						Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
					}
					else {
						tranId();
					}
				} else {
					fieldAmount.setError("enter amount");
				}
			}
		});
	}

	public void mutablelivedata() {
		mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
		mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
			@Override
			public void onChanged(List<AdminDetaisModel> adminDetaisModels) {
				if(adminDetaisModels!=null) {
					if(adminDetaisModels.size()>0) {
						try {
							minimumdepositamount=Integer.parseInt(adminDetaisModels.get(0).getMin_deposit_rate());
							maximumdepositamount=Integer.parseInt(adminDetaisModels.get(0).getMax_deposite_rate());
							paytm_upi=adminDetaisModels.get(0).getPaytm_upiid();
							phonpe_upi=adminDetaisModels.get(0).getPhonpe_upiid();
							googlepay_upi=adminDetaisModels.get(0).getGooglepay_upiid();
							other_upi=adminDetaisModels.get(0).getOtherupi_id();

							if (txt_googlepaynote != null) {
								txt_googlepaynote.setText(adminDetaisModels.get(0).getGoogle_paynote());
							}
							if (txt_paytmnote != null) {
								txt_paytmnote.setText(adminDetaisModels.get(0).getPaytm_upinote());
							}
							if (txt_phonepenote != null) {
								txt_phonepenote.setText(adminDetaisModels.get(0).getPhonepe_upinote());
							}
							if (txt_othernote != null) {
								txt_othernote.setText(adminDetaisModels.get(0).getOther_paynote());
							}

						txt_minamount.setText("Minimum Deposit -: \u20B9"+minimumdepositamount);
						if(txt_maxamount!=null){
							txt_maxamount.setText("Maximum Deposit -: No Limit");
						}
							whatsappNumber = adminDetaisModels.get(0).getWhatsappNumber();
						}
						catch (Exception e) {
							// Handle exception
						}
					}
				}
			}
		});

		mainViewModel.getwalletbalance().observe(getActivity(), new Observer<String>() {
			@Override
			public void onChanged(String s) {
				if (txtWalletBalance != null && s != null) {
					txtWalletBalance.setText("\u20B9" + s);
				}
			}
		});
	}

	public void roomdatabase() {
		noteViewModel.getprofiledetailslist().observe(getActivity(), new Observer<List<ProfileDetailListTable>>() {
			@Override
			public void onChanged(List<ProfileDetailListTable> profileDetailListTables) {
				if (profileDetailListTables != null) {
					if (profileDetailListTables.size() > 0) {
						HomePageActivity.wallet_amt = profileDetailListTables.get(0).getProfileDetailsModals().get(0).getMember_wallet_balance();
						txtWalletBalance.setText("₹" + HomePageActivity.wallet_amt);
					}
				}
			}
		});
	}

	// New UPI payment method replacing all EasyUpiPayment methods
	private void makeUpiPayment(String upiId, String name, String paymentType) {
		try {
			Log.d("Payment", "makeUpiPayment called with: " + paymentType + ", UPI: " + upiId);
			
			amount = fieldAmount.getText().toString().trim();
			i = Double.parseDouble(amount);
			String amt = String.valueOf(i);

			this.paymenttype = paymentType;

			// Check if selected payment app is installed first
			String packageName = getPackageNameForPaymentType(paymentType);
			if (packageName != null && !isAppInstalled(packageName)) {
				toast(paymentType + " app not installed. Please install it first.");
				Log.d("Payment", paymentType + " app not installed");
				return; // Don't start intent
			}

			// Create UPI URI
			Uri uri = Uri.parse("upi://pay").buildUpon()
					.appendQueryParameter("pa", upiId)
					.appendQueryParameter("pn", name)
					.appendQueryParameter("tn", "Add money to wallet")
					.appendQueryParameter("am", amt)
					.appendQueryParameter("tr", transactionId)
					.appendQueryParameter("cu", "INR")
					.build();

			Intent upiPayIntent = new Intent(Intent.ACTION_VIEW, uri);

			// Try specific app packages first
			String[] candidatePackages = new String[0];
			if ("PhonePe".equalsIgnoreCase(paymentType)) {
				candidatePackages = new String[] { 
					"com.phonepe.app", 
					"com.phonepe.simapp",
					"com.phonepe.apps"
				};
			} else if ("Google Pay".equalsIgnoreCase(paymentType)) {
				candidatePackages = new String[] { 
					"com.google.android.apps.nbu.paisa.user", 
					"com.google.android.apps.walletnfcrel",
					"com.google.android.apps.pay"
				};
			} else if ("Paytm".equalsIgnoreCase(paymentType)) {
				candidatePackages = new String[] { 
					"net.one97.paytm", 
					"com.paytm.paytm",
					"com.paytm.android"
				};
			}

			// Try each package with proper UPI intent
			for (String pkg : candidatePackages) {
				try {
					Log.d("Payment", "Trying package: " + pkg);
					
					upiPayIntent.setPackage(pkg);
					Log.d("Payment", "Starting activity for package: " + pkg);
					startActivityForResult(upiPayIntent, 1);
					Log.d("Payment", "Activity started successfully for: " + pkg);
					return;
				} catch (Exception e) {
					Log.e("Payment", "Failed to start activity for package " + pkg + ": " + e.getMessage());
				}
			}


			// Special handling for Paytm with custom scheme
			if ("Paytm".equalsIgnoreCase(paymentType)) {
				// Prepare UPI Intent without package for Paytm
				String paytmUri1 = "paytmmp://pay?pa=" + upiId + 
					"&pn=" + Uri.encode(name) + 
					"&tn=" + Uri.encode("Add money to wallet") + 
					"&am=" + amt + 
					"&cu=INR&tr=" + transactionId;
				
				String paytmUri2 = "paytm://pay?pa=" + upiId + 
					"&pn=" + Uri.encode(name) + 
					"&tn=" + Uri.encode("Add money to wallet") + 
					"&am=" + amt + 
					"&cu=INR&tr=" + transactionId;
				
				Intent paytmIntent1 = new Intent(Intent.ACTION_VIEW);
				Intent paytmIntent2 = new Intent(Intent.ACTION_VIEW);
				
				try {
					Log.d("Payment", "Trying Paytm scheme 1: " + paytmUri1);
					paytmIntent1.setData(Uri.parse(paytmUri1));
					startActivityForResult(paytmIntent1, 1);
					Log.d("Payment", "Paytm scheme 1 launched successfully");
					return;
				} catch (Exception e1) {
					Log.e("Payment", "Paytm scheme 1 failed: " + e1.getMessage());
					try {
						Log.d("Payment", "Trying Paytm scheme 2: " + paytmUri2);
						paytmIntent2.setData(Uri.parse(paytmUri2));
						startActivityForResult(paytmIntent2, 1);
						Log.d("Payment", "Paytm scheme 2 launched successfully");
						return;
					} catch (Exception e2) {
						Log.e("Payment", "Paytm scheme 2 also failed: " + e2.getMessage());
						// fallback to chooser
						Intent chooser = Intent.createChooser(upiPayIntent, "Choose UPI app");
						startActivityForResult(chooser, 1);
						Log.d("Payment", "Paytm fallback to UPI chooser");
						return;
					}
				}
			}

			// Fallback: show UPI chooser
			try {
				upiPayIntent.setPackage(null);
				Intent chooser = Intent.createChooser(upiPayIntent, "Select UPI App");
				startActivityForResult(chooser, 1);
				Log.d("Payment", "Launched UPI chooser as fallback");
			} catch (Exception e) {
				Log.e("Payment", "UPI chooser failed: " + e.getMessage());
				Toast.makeText(getActivity(), "No UPI apps found. Please install PhonePe or Google Pay.", Toast.LENGTH_LONG).show();
			}
		} catch (Exception e) {
			e.printStackTrace();
			Toast.makeText(getActivity(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
		}
	}

	// Handle UPI payment result
	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
		super.onActivityResult(requestCode, resultCode, data);

		if (requestCode == 1) {
			Log.d("Payment", "onActivityResult - requestCode: " + requestCode + ", resultCode: " + resultCode);
			
			// Only show cancelled if user explicitly cancelled (not for app launch failures)
			if (resultCode == RESULT_CANCELED) {
				Log.d("Payment", "Payment cancelled by user");
				toast("Payment Cancelled");
				return;
			}
			
			// For result code 0, it might be app launch failure, not user cancellation
			if (resultCode == 0) {
				Log.d("Payment", "App launch may have failed, trying fallback");
				// Don't show error immediately, try to open the app directly
				openPaymentAppDirectly();
				return;
			}
			
			// For direct app launches (PhonePe/Paytm), don't process payment result
			if ("PhonePe".equalsIgnoreCase(paymenttype) || "Paytm".equalsIgnoreCase(paymenttype)) {
				Log.d("Payment", "Direct app launch detected, not processing payment result");
				toast("Please complete payment in the app");
				return;
			}
			
			if (resultCode == RESULT_OK || resultCode == 11 || resultCode == -1) {
				if (data != null) {
					String response = data.getStringExtra("response");
					String status = data.getStringExtra("Status");
					String txnId = data.getStringExtra("txnId");
					String responseCode = data.getStringExtra("responseCode");
					
					Log.d("Payment", "UPI Response: " + response);
					Log.d("Payment", "Status: " + status);
					Log.d("Payment", "TxnId: " + txnId);
					Log.d("Payment", "ResponseCode: " + responseCode);

					if (response != null) {
						if (response.toLowerCase().contains("success") || response.contains("00")) {
							// Payment successful
							toast("Payment Successful! Processing...");
							addMoney();
						} else if (response.toLowerCase().contains("submitted")) {
							// Payment pending
							toast("Payment Pending | Submitted");
							addMoney();
						} else if (response.toLowerCase().contains("failed")) {
							// Payment failed
							toast("Payment Failed");
						} else {
							// Unknown response - assume success for UPI apps
							Log.d("Payment", "Unknown response, assuming success");
							toast("Payment completed. Processing...");
							addMoney();
						}
					} else {
						// No response data - common with custom schemes
						Log.d("Payment", "No response data, assuming payment in progress");
						toast("Payment initiated. Please complete in the payment app.");
					}
				} else {
					// No data returned - common with custom schemes
					Log.d("Payment", "No data returned, assuming payment in progress");
					toast("Payment initiated. Please complete in the payment app.");
				}
			} else {
				// Unknown result code - might still be successful
				Log.d("Payment", "Unknown result code: " + resultCode + ", assuming payment in progress");
				toast("Payment initiated. Please complete in the payment app.");
			}
		}
	}

	private void toast(String message) {
		Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
	}

	// Get package name for payment type
	private String getPackageNameForPaymentType(String paymentType) {
		switch (paymentType.toLowerCase()) {
			case "phonepe":
				return "com.phonepe.app";
			case "paytm":
				return "net.one97.paytm";
			case "google pay":
				return "com.google.android.apps.nbu.paisa.user";
			default:
				return null;
		}
	}

	// Check if app is installed
	private boolean isAppInstalled(String packageName) {
		try {
			requireActivity().getPackageManager().getPackageInfo(packageName, 0);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	private void openPaymentAppDirectly() {
		try {
			Log.d("Payment", "Opening payment app directly as fallback");
			if ("PhonePe".equalsIgnoreCase(paymenttype)) {
				Intent phonepeIntent = requireActivity().getPackageManager().getLaunchIntentForPackage("com.phonepe.app");
				if (phonepeIntent != null) {
					phonepeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					startActivity(phonepeIntent);
					toast("Please complete payment in PhonePe app");
				} else {
					toast("PhonePe app not found. Please install it first.");
				}
			} else if ("Paytm".equalsIgnoreCase(paymenttype)) {
				Intent paytmIntent = requireActivity().getPackageManager().getLaunchIntentForPackage("net.one97.paytm");
				if (paytmIntent != null) {
					paytmIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					startActivity(paytmIntent);
					toast("Please complete payment in Paytm app");
				} else {
					toast("Paytm app not found. Please install it first.");
				}
			} else if ("Google Pay".equalsIgnoreCase(paymenttype)) {
				Intent gpayIntent = requireActivity().getPackageManager().getLaunchIntentForPackage("com.google.android.apps.nbu.paisa.user");
				if (gpayIntent != null) {
					gpayIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
					startActivity(gpayIntent);
					toast("Please complete payment in Google Pay app");
				} else {
					toast("Google Pay app not found. Please install it first.");
				}
			}
		} catch (Exception e) {
			Log.e("Payment", "Failed to open payment app directly: " + e.getMessage());
			toast("Failed to open payment app. Please try again.");
		}
	}

	public void tranId() {
		progressBar.showDialog();
		ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
		Call<DataResponse> call = apiConfig.getTransectionId(memberId);
		call.enqueue(new Callback<DataResponse>() {
			@Override
			public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
				if (response.isSuccessful()) {
					progressBar.hideDiaolg();
					String status = response.body().getStatus();
					if (status.equalsIgnoreCase("success")) {
						transactionId = response.body().getTransection_id();
						Log.d("Payment", "Transaction ID: " + transactionId);
						Log.d("Payment", "Type: " + type);
						Log.d("Payment", "Google Pay UPI: " + googlepay_upi);
						Log.d("Payment", "PhonePe UPI: " + phonpe_upi);
						Log.d("Payment", "Paytm UPI: " + paytm_upi);
						
						if (type==1) {
							if (googlepay_upi != null && !googlepay_upi.trim().isEmpty()) {
								makeUpiPayment(googlepay_upi, HomePageActivity.adminName, "Google Pay");
							} else {
								Toast.makeText(getActivity(), "Google Pay UPI ID not configured", Toast.LENGTH_SHORT).show();
							}
						}
						else if (type==2) {
							if (phonpe_upi != null && !phonpe_upi.trim().isEmpty()) {
								makeUpiPayment(phonpe_upi, HomePageActivity.adminName, "PhonePe");
							} else {
								Toast.makeText(getActivity(), "PhonePe UPI ID not configured", Toast.LENGTH_SHORT).show();
							}
						}
						else if (type==3) {
							if (paytm_upi != null && !paytm_upi.trim().isEmpty()) {
								makeUpiPayment(paytm_upi, HomePageActivity.adminName, "Paytm");
							} else {
								Toast.makeText(getActivity(), "Paytm UPI ID not configured", Toast.LENGTH_SHORT).show();
							}
						}
					} else {
						Toast.makeText(getActivity(), "Network Error", Toast.LENGTH_SHORT).show();
					}
				}
			}
			@Override
			public void onFailure(Call<DataResponse> call, Throwable t) {
				Toast.makeText(getActivity(), "Connection Failure", Toast.LENGTH_SHORT).show();
				progressBar.hideDiaolg();
			}
		});
	}

	public void addMoney() {
		progressBar.showDialog();
		ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
		Call<DataResponse> call = apiConfig.addMoneyInfo(memberId, amount, transactionId, paymenttype);
		call.enqueue(new Callback<DataResponse>() {
			@Override
			public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
				progressBar.hideDiaolg();
				if (response.isSuccessful()) {
					String status = response.body().getStatus();
					String message = response.body().getMessage();

					layout.setVisibility(View.GONE);
					success.setVisibility(View.VISIBLE);

					btnSuccess.setOnClickListener(new View.OnClickListener() {
						@Override
						public void onClick(View v) {
							success.setVisibility(View.GONE);
							startActivity(new Intent(getActivity(), HomePageActivity.class));
						}
					});

					if (status.equalsIgnoreCase("success")) {
						Toast.makeText(getContext(), "Add Money Request has been successfully sent", Toast.LENGTH_SHORT).show();
					} else {
						Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
					}
				}
			}

			@Override
			public void onFailure(Call<DataResponse> call, Throwable t) {
				Toast.makeText(getContext(), "Connection Failure", Toast.LENGTH_SHORT).show();
				progressBar.hideDiaolg();
			}
		});
	}

	@Override
	public void onClick(View v) {
		if (v.getId() == R.id.successAddMoneyBtn) {
			success.setVisibility(View.GONE);
			startActivity(new Intent(getActivity(), HomePageActivity.class));
		} else if (v.getId() == R.id.addmoney) {
			amount = fieldAmount.getText().toString().trim();
			if (!amount.isEmpty()) {
				if (Integer.parseInt(amount) < minimumdepositamount) {
					Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
				}
				else if (Integer.parseInt(amount) > maximumdepositamount) {
					Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
				}
				else {
					tranId();
				}
			} else {
				fieldAmount.setError("enter amount");
			}
		} else if (v.getId() == R.id.layoutGoogle) {
			Log.d("Payment", "Google Pay icon clicked");
			type = 1;
			updateSelectionUI();
		} else if (v.getId() == R.id.layoutPhonepe) {
			Log.d("Payment", "PhonePe icon clicked");
			type = 2;
			updateSelectionUI();
		} else if (v.getId() == R.id.layoutPaytm) {
			Log.d("Payment", "Paytm icon clicked");
			type = 3;
			updateSelectionUI();
		}
	}
}

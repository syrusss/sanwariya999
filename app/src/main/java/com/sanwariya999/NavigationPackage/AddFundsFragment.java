package com.sanwariya999.NavigationPackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.sanwariya999.Activity.HomePageActivity;
import com.sanwariya999.Classes.ProgressBar;
import com.sanwariya999.Connection.ApiConfig;
import com.sanwariya999.Connection.AppConfig;
import com.sanwariya999.Models.AdminDetaisModel;
import com.sanwariya999.Models.DataResponse;
import com.sanwariya999.Mvvm.DataViewModel;
import com.sanwariya999.R;
import com.sanwariya999.RoomDatabase.ProfileDetailListTable;
import com.sanwariya999.RoomDatabase.RoomViewModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static android.app.Activity.RESULT_CANCELED;
import static android.app.Activity.RESULT_OK;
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
    androidx.cardview.widget.CardView layoutOtherUpi,layoutPhonepe,layoutPaytm;
	int type=0;
	TextView txt_othernote,txt_paytmnote,txt_phonepenote;
	String paytm_upi,phonpe_upi,other_upi;
	String paymenttype="";
	
	// Guard to prevent duplicate wallet crediting for same transaction
	private boolean isWalletCreditInProgress = false;
	private String lastCreditedTransactionId = null;

	// Transaction notification
	androidx.cardview.widget.CardView transactionNotificationBanner;
	TextView notificationText;
	ImageView btnCloseNotification;
	Handler notificationHandler;
	Runnable notificationRunnable;
	
	// Indian names for fake notifications (Boys only - South, Maharashtra, Hyderabad - Hindu & Muslim)
	String[] indianNames = {
		// South Indian Hindu names
		"Arjun", "Aditya", "Vikram", "Ravi", "Karthik", "Siddharth", "Raj", "Rohit",
		"Varun", "Akash", "Harsh", "Kunal", "Yash", "Aryan", "Rishabh", "Sahil",
		"Pranav", "Aarav", "Vishal", "Nikhil", "Rahul", "Karan", "Aman", "Siddharth",
		"Aniket", "Abhinav", "Arnav", "Aayush", "Dhruv", "Ishaan", "Krishna", "Rohan",
		"Vedant", "Vivaan", "Advait", "Atharv", "Darsh", "Devansh", "Harshit", "Kartik",
		"Manav", "Nayan", "Om", "Parth", "Raghav", "Ritvik", "Samarth", "Shaurya",
		"Shivam", "Tanish", "Vansh", "Ved", "Yuvraj", "Aarush", "Ansh", "Ayush",
		"Bhavesh", "Chirag", "Daksh", "Gaurav", "Harshvardhan", "Jay", "Karan", "Laksh",
		"Mohit", "Naman", "Nishant", "Piyush", "Rajat", "Rishit", "Sarthak", "Shiv",
		"Shlok", "Tanay", "Uday", "Vedang", "Vihaan", "Yatharth", "Yug", "Zain",
		// South Indian Muslim names
		"Mohammed", "Ahmed", "Ali", "Hassan", "Husain", "Ibrahim", "Ishaq", "Yusuf",
		"Zain", "Ayan", "Aariz", "Ayaan", "Fahad", "Hamza", "Ibrahim", "Kabir",
		"Saif", "Sameer", "Shahid", "Tariq", "Umar", "Usman", "Waseem", "Zaid",
		"Aadil", "Aamir", "Aarif", "Aashir", "Aatif", "Aazam", "Abdul", "Adeeb",
		"Adnan", "Affan", "Ahad", "Ahmad", "Aizaan", "Ajmal", "Akram", "Amaan",
		"Amir", "Anas", "Anis", "Arham", "Arif", "Armaan", "Arsalan", "Asad",
		"Asif", "Aslam", "Ateeb", "Ayaan", "Azhar", "Aziz", "Bilal", "Danish",
		"Faiyaz", "Faiz", "Fardeen", "Farhan", "Faris", "Fawad", "Fazal", "Hadi",
		"Haider", "Hakim", "Hammad", "Haris", "Haroon", "Hasnain", "Husain", "Ibad",
		"Ibahim", "Ibraheem", "Idris", "Iftikhar", "Ijaz", "Ikram", "Imad", "Imran",
		"Imtiaz", "Inaam", "Inayat", "Irfan", "Irtiza", "Isa", "Ishaan", "Ishraq",
		"Ismail", "Izaan", "Jabir", "Jahan", "Jai", "Jalal", "Jameel", "Jamil",
		"Javed", "Jawad", "Junaid", "Kaif", "Kamal", "Kamil", "Kashif", "Khalid",
		"Khalil", "Khurram", "Luqman", "Maaz", "Mahad", "Mahdi", "Mahir", "Malik",
		"Manan", "Mansoor", "Marwan", "Mashal", "Mazin", "Mehdi", "Minhaj", "Mirza",
		"Moiz", "Momin", "Muaaz", "Mubashir", "Mudassir", "Muhammad", "Muneeb", "Munir",
		"Mustafa", "Mutahir", "Nabeel", "Nadeem", "Nadir", "Naeem", "Nafees", "Najeeb",
		"Najib", "Naseem", "Nashit", "Nasir", "Naveed", "Nawaz", "Nazim", "Noman",
		"Nuaman", "Obaid", "Omar", "Osama", "Osaid", "Owais", "Qadir", "Qais",
		"Qasim", "Qazi", "Raad", "Raafay", "Raahim", "Raayan", "Rabi", "Rafay",
		"Rafeh", "Rafey", "Rafi", "Rafiq", "Raghib", "Rahil", "Rahman", "Raihan",
		"Rais", "Raja", "Rakan", "Rameez", "Ramiz", "Rana", "Rashad", "Rashid",
		"Rayan", "Rayyan", "Rehan", "Rehman", "Riaz", "Rida", "Ridhaan", "Ridwan",
		"Rifaat", "Rifat", "Rishabh", "Rizwan", "Rohaan", "Rohan", "Rumaan", "Rushaan",
		"Saad", "Saahil", "Saalik", "Saamir", "Saarim", "Saavir", "Sabah", "Sabeel",
		"Sabir", "Sachal", "Sadan", "Sadeed", "Sadiq", "Sadman", "Saeed", "Safdar",
		"Safwan", "Sahal", "Sahban", "Sahil", "Sahir", "Saif", "Saifullah", "Saifur",
		"Saim", "Sajad", "Sajid", "Sajjad", "Sakib", "Salar", "Saleem", "Salik",
		"Salim", "Salman", "Samad", "Sameer", "Samir", "Samiullah", "Sanaullah", "Saqib",
		"Sarim", "Sarmad", "Saud", "Sawal", "Sayyid", "Shadab", "Shafeeq", "Shafiq",
		"Shah", "Shahbaz", "Shahid", "Shahmir", "Shahrukh", "Shahzad", "Shaikh", "Shakeel",
		"Shakir", "Shamil", "Shamir", "Shams", "Shan", "Shariq", "Sharjeel", "Sharukh",
		"Shayan", "Shazain", "Shazeb", "Shehryar", "Shehzad", "Sheraz", "Shiraz", "Shirazi",
		"Shuaib", "Shujaat", "Shujat", "Shukat", "Siddiq", "Sikander", "Siraj", "Sohaib",
		"Sohail", "Sufyan", "Suhail", "Sulaiman", "Sultan", "Suraj", "Suroor", "Syed",
		"Taha", "Tahir", "Taimoor", "Talal", "Talha", "Tameem", "Taneem", "Tanveer",
		"Tariq", "Tasawwar", "Taseen", "Tashfeen", "Taufeeq", "Tayyab", "Tayyib", "Tazeem",
		"Tehreem", "Thaqib", "Tufail", "Ubaid", "Ubaidullah", "Umar", "Umer", "Umair",
		"Uzair", "Uzayr", "Wadee", "Wadood", "Wahaj", "Wahid", "Wajahat", "Wajdan",
		"Wajid", "Wajih", "Waleed", "Wali", "Waliullah", "Waqar", "Waqas", "Waseem",
		"Wasif", "Wasiq", "Wassam", "Yahya", "Yamin", "Yaqoob", "Yaseen", "Yasir",
		"Yawar", "Yazan", "Yousaf", "Younus", "Yousuf", "Yusuf", "Yusufzai", "Zaahir",
		"Zabih", "Zachariah", "Zack", "Zade", "Zaheer", "Zahid", "Zahir", "Zaid",
		"Zaigham", "Zain", "Zainul", "Zakariya", "Zaki", "Zakir", "Zaman", "Zameer",
		"Zarar", "Zaryab", "Zaryan", "Zavan", "Zayan", "Zayd", "Zaydan", "Zeeshan",
		"Zia", "Ziad", "Zikrullah", "Zohaib", "Zohair", "Zohayb", "Zubair", "Zubayr",
		"Zulfiqar", "Zunair", "Zuraiz", "Zurwa",
		// Maharashtra Hindu names
		"Shivam", "Shiv", "Shiva", "Shivraj", "Shivansh", "Shivendra", "Shivang", "Shivang",
		"Ganesh", "Ganpat", "Gaurav", "Girish", "Gopal", "Gururaj", "Harshad", "Hemant",
		"Jayesh", "Jitendra", "Kiran", "Kishor", "Madhav", "Mangesh", "Milind", "Nilesh",
		"Pankaj", "Pradeep", "Prakash", "Pranav", "Prasad", "Pratik", "Pravin", "Rajesh",
		"Ramesh", "Rohit", "Sachin", "Sandeep", "Sanjay", "Sanket", "Santosh", "Satish",
		"Saurabh", "Shailesh", "Sham", "Shantanu", "Shashank", "Shrikant", "Siddhesh", "Siddharth",
		"Soham", "Somesh", "Sujay", "Sumit", "Sunil", "Suraj", "Suresh", "Swapnil",
		"Tejas", "Umesh", "Vaibhav", "Vijay", "Vikram", "Vinay", "Vishal", "Vishwas",
		"Yash", "Yashwant", "Yogesh", "Yuvraj",
		// Maharashtra Muslim names
		"Azam", "Azhar", "Badar", "Barkat", "Basit", "Bilal", "Danish", "Fahad",
		"Faizan", "Faraz", "Fardeen", "Farhan", "Faris", "Fawad", "Fazal", "Hamid",
		"Haris", "Hasnain", "Husain", "Ibad", "Ibrahim", "Idris", "Ijaz", "Imad",
		"Imran", "Irfan", "Ismail", "Javed", "Jawad", "Junaid", "Kamran", "Kashif",
		"Khalid", "Khalil", "Luqman", "Maaz", "Mahad", "Mahir", "Malik", "Mansoor",
		"Marwan", "Mehdi", "Minhaj", "Moiz", "Momin", "Mubashir", "Mudassir", "Muhammad",
		"Muneeb", "Munir", "Mustafa", "Nabeel", "Nadeem", "Naeem", "Nafees", "Najeeb",
		"Nasir", "Naveed", "Nawaz", "Noman", "Omar", "Owais", "Qadir", "Qasim",
		"Raad", "Raafay", "Raahim", "Rafay", "Rafi", "Rafiq", "Rahil", "Rahman",
		"Raihan", "Rameez", "Ramiz", "Rana", "Rashad", "Rashid", "Rayan", "Rayyan",
		"Rehan", "Rehman", "Riaz", "Rizwan", "Rohan", "Saad", "Saahil", "Saif",
		"Sameer", "Samir", "Saqib", "Sarim", "Sarmad", "Shadab", "Shafeeq", "Shafiq",
		"Shah", "Shahbaz", "Shahid", "Shahrukh", "Shahzad", "Shakeel", "Shakir", "Shamil",
		"Shamir", "Shams", "Shariq", "Sharjeel", "Shayan", "Shehryar", "Shehzad", "Shiraz",
		"Shuaib", "Siddiq", "Sikander", "Siraj", "Sohaib", "Sohail", "Sufyan", "Suhail",
		"Sulaiman", "Sultan", "Syed", "Taha", "Tahir", "Taimoor", "Talha", "Tanveer",
		"Tariq", "Taufeeq", "Tayyab", "Tayyib", "Tazeem", "Ubaid", "Umar", "Umer",
		"Umair", "Uzair", "Wahaj", "Wahid", "Wajahat", "Wajid", "Waleed", "Wali",
		"Waqar", "Waqas", "Waseem", "Wasif", "Yahya", "Yamin", "Yaqoob", "Yaseen",
		"Yasir", "Yawar", "Yousaf", "Younus", "Yousuf", "Yusuf", "Zaahir", "Zaheer",
		"Zahid", "Zahir", "Zaid", "Zaigham", "Zain", "Zakariya", "Zaki", "Zakir",
		"Zaman", "Zameer", "Zaryan", "Zayan", "Zayd", "Zeeshan", "Zia", "Ziad",
		"Zohaib", "Zohair", "Zubair", "Zubayr", "Zulfiqar",
		// Hyderabad-specific names (Hindu & Muslim mix)
		"Abhinav", "Adarsh", "Aditya", "Akshay", "Anirudh", "Ankit", "Arjun", "Arnav",
		"Aryan", "Atharva", "Ayush", "Bhargav", "Chaitanya", "Daksh", "Dev", "Dhruv",
		"Dishant", "Gaurav", "Harsh", "Harshit", "Himanshu", "Ishaan", "Jay", "Jayant",
		"Karan", "Kartik", "Krishna", "Manav", "Mayank", "Mohit", "Naman", "Nikhil",
		"Nishant", "Parth", "Pranav", "Prateek", "Raghav", "Rahul", "Raj", "Rajat",
		"Rishabh", "Rohan", "Rohit", "Sahil", "Samarth", "Sarthak", "Shivam", "Shlok",
		"Siddharth", "Tanish", "Tanmay", "Vansh", "Varun", "Ved", "Vedant", "Vihaan",
		"Vikram", "Vishal", "Vivaan", "Yash", "Yatharth", "Yug", "Aarav", "Aarush",
		"Aayush", "Advait", "Ansh", "Armaan", "Ayaan", "Azaan", "Azhar", "Badar",
		"Bilal", "Danish", "Fahad", "Faizan", "Faraz", "Farhan", "Hamza", "Haris",
		"Hassan", "Husain", "Ibrahim", "Idris", "Imran", "Irfan", "Ismail", "Javed",
		"Jawad", "Junaid", "Kaif", "Kamran", "Kashif", "Khalid", "Luqman", "Maaz",
		"Mahad", "Mahir", "Malik", "Mansoor", "Marwan", "Mehdi", "Minhaj", "Moiz",
		"Momin", "Mubashir", "Mudassir", "Muhammad", "Muneeb", "Mustafa", "Nabeel",
		"Nadeem", "Naeem", "Nasir", "Naveed", "Nawaz", "Omar", "Owais", "Qadir",
		"Qasim", "Raad", "Raafay", "Rafi", "Rahil", "Rahman", "Rameez", "Rashad",
		"Rashid", "Rayan", "Rehan", "Rehman", "Riaz", "Rizwan", "Saad", "Saif",
		"Sameer", "Samir", "Saqib", "Shadab", "Shahid", "Shahrukh", "Shahzad", "Shakeel",
		"Shakir", "Shariq", "Shayan", "Shehzad", "Shiraz", "Shuaib", "Siraj", "Sohaib",
		"Sohail", "Sufyan", "Suhail", "Sulaiman", "Sultan", "Syed", "Taha", "Tahir",
		"Talha", "Tanveer", "Tariq", "Tayyab", "Umar", "Umair", "Uzair", "Wahaj",
		"Wahid", "Wajid", "Waleed", "Waqar", "Waseem", "Yahya", "Yaseen", "Yasir",
		"Yousuf", "Yusuf", "Zaheer", "Zahid", "Zain", "Zakariya", "Zaki", "Zeeshan",
		"Zia", "Zohaib", "Zubair"
	};

	// Checkmark overlays and card content views for premium selection states
	// Note: Checkmarks are now FrameLayout containers (not ImageView) for premium badge design
	View checkPhonePe, checkPaytm, checkOtherUpi;
	View phonepeCardContent, paytmCardContent, upiCardContent;
	TextView phonepeTitle, phonepeSubtitle, paytmTitle, paytmSubtitle, upiTitle, upiSubtitle;

	RadioGroup radiogropPaymetMode;

	/**
	 * Premium UI update: Handles visual state changes for payment method selection
	 * - Updates card backgrounds (selected gradient vs unselected light)
	 * - Shows/hides checkmark badges
	 * - Updates text colors (white for selected, dark for unselected)
	 * - Adds smooth scale animation on selection
	 */
	private void updateSelectionUI() {
		// Reset all cards to unselected state first
		resetCardToUnselected(phonepeCardContent, checkPhonePe, phonepeTitle, phonepeSubtitle, 
			R.drawable.payment_card_phonepe_unselected);
		resetCardToUnselected(paytmCardContent, checkPaytm, paytmTitle, paytmSubtitle, 
			R.drawable.payment_card_paytm_unselected);
		resetCardToUnselected(upiCardContent, checkOtherUpi, upiTitle, upiSubtitle, 
			R.drawable.payment_card_upi_unselected);

		// Apply selected state to chosen payment method
		switch (type) {
			case 1:
				setCardToSelected(phonepeCardContent, checkPhonePe, phonepeTitle, phonepeSubtitle, 
					R.drawable.payment_card_phonepe_selected);
				paymenttype = "PhonePe";
				break;
			case 2:
				setCardToSelected(paytmCardContent, checkPaytm, paytmTitle, paytmSubtitle, 
					R.drawable.payment_card_paytm_selected);
				paymenttype = "Paytm";
				break;
			case 3:
				setCardToSelected(upiCardContent, checkOtherUpi, upiTitle, upiSubtitle, 
					R.drawable.payment_card_upi_selected);
				paymenttype = "Other UPI";
				break;
			default:
				paymenttype = "";
		}
	}

	/**
	 * Sets a payment card to selected state with premium visual feedback
	 */
	private void setCardToSelected(View cardContent, View checkmark, TextView title, TextView subtitle, int selectedBgRes) {
		if (cardContent == null) return;
		
		// Update background to selected gradient
		cardContent.setBackgroundResource(selectedBgRes);
		
		// Show checkmark with animation
		if (checkmark != null) {
			checkmark.setVisibility(View.VISIBLE);
			checkmark.setAlpha(0f);
			checkmark.setScaleX(0.5f);
			checkmark.setScaleY(0.5f);
			checkmark.animate()
				.alpha(1f)
				.scaleX(1f)
				.scaleY(1f)
				.setDuration(250)
				.setInterpolator(new android.view.animation.DecelerateInterpolator())
				.start();
		}
		
		// Update text colors to white for selected state
		if (title != null) {
			title.setTextColor(getResources().getColor(android.R.color.white));
		}
		if (subtitle != null) {
			subtitle.setTextColor(getResources().getColor(android.R.color.white));
		}
		
		// Add subtle scale animation to card
		cardContent.animate()
			.scaleX(1.02f)
			.scaleY(1.02f)
			.setDuration(200)
			.setInterpolator(new android.view.animation.DecelerateInterpolator())
			.start();
	}

	/**
	 * Resets a payment card to unselected state
	 */
	private void resetCardToUnselected(View cardContent, View checkmark, TextView title, TextView subtitle, int unselectedBgRes) {
		if (cardContent == null) return;
		
		// Update background to unselected light
		cardContent.setBackgroundResource(unselectedBgRes);
		
		// Hide checkmark
		if (checkmark != null) {
			checkmark.setVisibility(View.GONE);
			checkmark.setAlpha(0f);
			checkmark.setScaleX(0.5f);
			checkmark.setScaleY(0.5f);
		}
		
		// Update text colors to dark for unselected state
		if (title != null) {
			title.setTextColor(0xFF333333); // #333333
		}
		if (subtitle != null) {
			subtitle.setTextColor(0xFF666666); // #666666
		}
		
		// Reset scale
		cardContent.setScaleX(1f);
		cardContent.setScaleY(1f);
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
		
		// Initialize notification views
		transactionNotificationBanner = view.findViewById(R.id.transactionNotificationBanner);
		notificationText = view.findViewById(R.id.notificationText);
		btnCloseNotification = view.findViewById(R.id.btnCloseNotification);
		
		if (btnCloseNotification != null) {
			btnCloseNotification.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					hideNotification();
				}
			});
		}
		
		// Start showing periodic notifications
		startPeriodicNotifications();

		progressBar = new ProgressBar(getActivity());
		payButton = view.findViewById(R.id.addmoney);
		fieldAmount = view.findViewById(R.id.wallet_amount_add);
		quick500 = view.findViewById(R.id.quick_500);
		quick1000 = view.findViewById(R.id.quick_1000);
		quick2000 = view.findViewById(R.id.quick_2000);
		quick5000 = view.findViewById(R.id.quick_5000);

		// Add TextWatcher to always keep a single proper rupee symbol (₹) before digits
		TextWatcher rupeeTextWatcher = new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) { }

			@Override
			public void afterTextChanged(Editable s) {
				String text = s.toString();

				// If field is empty, do nothing
				if (text.isEmpty()) {
					return;
				}

				// Keep only digits from the whole text
				String digits = text.replaceAll("[^0-9]", "");

				// If no digits, clear field completely
				if (digits.isEmpty()) {
					fieldAmount.removeTextChangedListener(this);
					fieldAmount.setText("");
					fieldAmount.addTextChangedListener(this);
					return;
				}

				String formatted = "₹" + digits;

				// Avoid infinite loop by only updating when needed
				if (!formatted.equals(text)) {
					fieldAmount.removeTextChangedListener(this);
					fieldAmount.setText(formatted);
					fieldAmount.setSelection(formatted.length());
					fieldAmount.addTextChangedListener(this);
				}
			}
		};
		fieldAmount.addTextChangedListener(rupeeTextWatcher);
		success = view.findViewById(R.id.successAddmoneyCard);
		btnSuccess = view.findViewById(R.id.successAddMoneyBtn);
		btnSuccess.setOnClickListener(this::onClick);
		txt_minamount=view.findViewById(R.id.txt_minamount);
        txt_maxamount=view.findViewById(R.id.txt_maxamount);
		layout=view.findViewById(R.id.layout_addFunds);
		success.setVisibility(View.GONE);
		payButton.setOnClickListener(this::onClick);
		// Quick amount buttons – fill numeric value; TextWatcher will add ₹
		View.OnClickListener quickFill = new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				String valueWithSymbol = ((TextView) v).getText().toString();
				// Strip everything except digits so EditText contains clean number
				String numericValue = valueWithSymbol.replaceAll("[^0-9]", "");
				fieldAmount.setText(numericValue);
				fieldAmount.setSelection(fieldAmount.getText().length());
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

		layoutOtherUpi=view.findViewById(R.id.layoutOtherUpi);
		layoutOtherUpi.setOnClickListener(this);

		layoutPhonepe=view.findViewById(R.id.layoutPhonepe);
		layoutPhonepe.setOnClickListener(this);

		layoutPaytm=view.findViewById(R.id.layoutPaytm);
		layoutPaytm.setOnClickListener(this);

		// Cache checkmark overlays
		// Cache checkmark overlays and card content views for premium selection
		checkPhonePe = view.findViewById(R.id.check_phonepe);
		checkPaytm = view.findViewById(R.id.check_paytm);
		checkOtherUpi = view.findViewById(R.id.check_otherupi);
		
		// Cache card content views for background updates
		phonepeCardContent = view.findViewById(R.id.phonepeCardContent);
		paytmCardContent = view.findViewById(R.id.paytmCardContent);
		upiCardContent = view.findViewById(R.id.upiCardContent);
		
		// Cache text views for color updates
		phonepeTitle = view.findViewById(R.id.phonepeTitle);
		phonepeSubtitle = view.findViewById(R.id.phonepeSubtitle);
		paytmTitle = view.findViewById(R.id.paytmTitle);
		paytmSubtitle = view.findViewById(R.id.paytmSubtitle);
		upiTitle = view.findViewById(R.id.upiTitle);
		upiSubtitle = view.findViewById(R.id.upiSubtitle);

		payButton.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				amount = fieldAmount.getText().toString().trim();
				if (!amount.isEmpty()) {
					// Clean the amount string by keeping only digits
					String cleanAmount = amount.replaceAll("[^0-9]", "");
					try {
						int amountValue = Integer.parseInt(cleanAmount);
						if (amountValue < minimumdepositamount) {
							Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
						}
						else if (maximumdepositamount > 0 && amountValue > maximumdepositamount) {
							Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
						}
						// Ensure user selected a payment app before proceeding
						else if (paymenttype == null || paymenttype.trim().isEmpty() || type == 0) {
							Toast.makeText(getContext(), "Please select any payment app", Toast.LENGTH_SHORT).show();
						}
						else {
							tranId();
						}
					} catch (NumberFormatException e) {
						Toast.makeText(getContext(), "Please enter a valid amount", Toast.LENGTH_SHORT).show();
					}
				} else {
					fieldAmount.setError("enter amount");
				}
			}
		});
	}

	public void mutablelivedata() {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        // Fresh fetch so Min/Max reflect latest server values after refresh
        mainViewModel.fetchadmindetailmodel().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
			@Override
			public void onChanged(List<AdminDetaisModel> adminDetaisModels) {
				if(adminDetaisModels!=null) {
					if(adminDetaisModels.size()>0) {
						try {
							minimumdepositamount=Integer.parseInt(adminDetaisModels.get(0).getMin_deposit_rate());
							maximumdepositamount=Integer.parseInt(adminDetaisModels.get(0).getMax_deposite_rate());
							paytm_upi=adminDetaisModels.get(0).getPaytm_upiid();
							phonpe_upi=adminDetaisModels.get(0).getPhonpe_upiid();
							other_upi=adminDetaisModels.get(0).getOtherupi_id();

							if (txt_paytmnote != null) {
								txt_paytmnote.setText(adminDetaisModels.get(0).getPaytm_upinote());
							}
							if (txt_phonepenote != null) {
								txt_phonepenote.setText(adminDetaisModels.get(0).getPhonepe_upinote());
							}
							if (txt_othernote != null) {
								txt_othernote.setText(adminDetaisModels.get(0).getOther_paynote());
							}

						txt_minamount.setText("Min: " + formatINR(minimumdepositamount));
						if(txt_maxamount!=null){
							if(maximumdepositamount > 0) {
								txt_maxamount.setText("Max: " + formatINR(maximumdepositamount));
							} else {
								txt_maxamount.setText("Max: No Limit");
							}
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
						txtWalletBalance.setText("\u20B9" + HomePageActivity.wallet_amt);
					}
				}
			}
		});
	}

	// New UPI payment method replacing all EasyUpiPayment methods
private void makeUpiPayment(String upiId, String name, String paymentType) {
    try {
        Log.d("Payment", "makeUpiPayment called with: " + paymentType + ", UPI: " + upiId);

        // Check if UPI ID is null or empty
        if (upiId == null || upiId.trim().isEmpty()) {
            toast("UPI ID not configured for " + paymentType + ". Please contact admin.");
            Log.e("Payment", "UPI ID is null or empty for " + paymentType);
            return;
        }

        amount = fieldAmount.getText().toString().trim();
        // Clean the amount string by keeping only digits
        String cleanAmount = amount.replaceAll("[^0-9]", "");
        try {
            i = Double.parseDouble(cleanAmount);
        } catch (NumberFormatException e) {
            toast("Please enter a valid amount");
            Log.e("Payment", "Invalid amount format: " + amount, e);
            return;
        }
        String amt = String.valueOf(i);

        this.paymenttype = paymentType;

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

        // Handle "Other UPI" - show system chooser
        if ("Other UPI".equalsIgnoreCase(paymentType)) {
            try {
                Intent chooser = Intent.createChooser(upiPayIntent, "Choose UPI App");
                startActivityForResult(chooser, 1);
                Log.d("Payment", "Launched UPI chooser for Other UPI");
                return;
            } catch (ActivityNotFoundException e) {
                Log.e("Payment", "No UPI apps found: " + e.getMessage());
                Toast.makeText(getActivity(), "No UPI apps found. Please install any UPI app.", Toast.LENGTH_LONG).show();
                return;
            }
        }

        // Check if selected payment app is installed first
        String packageName = getPackageNameForPaymentType(paymentType);
        if (packageName != null && !isAppInstalled(packageName)) {
            // Keep original behavior: ask user to install selected app
            toast(paymentType + " app not installed. Please install it first.");
            Log.d("Payment", paymentType + " app not installed");
            return; // Don't start intent
        }

        // Try specific app packages first
        String[] candidatePackages = new String[0];
        if ("PhonePe".equalsIgnoreCase(paymentType)) {
            candidatePackages = new String[] {
                    "com.phonepe.app",
                    "com.phonepe.simapp",
                    "com.phonepe.apps"
            };
        } else if ("Paytm".equalsIgnoreCase(paymentType)) {
            candidatePackages = new String[] {
                    "net.one97.paytm",
                    "com.paytm.paytm",
                    "com.paytm.android"
            };
        }

        // Try each package with proper UPI intent but only if installed
        for (String pkg : candidatePackages) {
            try {
                if (!isAppInstalled(pkg)) {
                    Log.d("Payment", "Package not installed, skipping: " + pkg);
                    continue;
                }
                Log.i("Payment", "=== LAUNCHING PAYMENT APP ===");
                Log.i("Payment", "Package: " + pkg);
                Log.i("Payment", "PaymentType: " + paymentType);
                Log.i("Payment", "TransactionId: " + transactionId);
                Log.i("Payment", "Amount: " + amt);
                Log.i("Payment", "UPI ID: " + upiId);

                upiPayIntent.setPackage(pkg);
                Log.d("Payment", "Starting activity for package: " + pkg);
                startActivityForResult(upiPayIntent, 1);
                Log.i("Payment", "Payment app launched successfully. Waiting for user action...");
                return;
            } catch (ActivityNotFoundException e) {
                Log.e("Payment", "Failed to start activity for package " + pkg + ": " + e.getMessage());
            } catch (Exception e) {
                Log.e("Payment", "Error launching package " + pkg + ": " + e.getMessage());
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
                    try {
                        Intent chooser = Intent.createChooser(upiPayIntent, "Choose UPI app");
                        startActivityForResult(chooser, 1);
                        Log.d("Payment", "Paytm fallback to UPI chooser");
                    } catch (ActivityNotFoundException afn) {
                        Log.e("Payment", "No UPI apps found for Paytm fallback: " + afn.getMessage());
                        Toast.makeText(getActivity(), "No UPI apps found. Please install Paytm or any UPI app.", Toast.LENGTH_LONG).show();
                    }
                    return;
                }
            }
        }

        // Fallback: show UPI chooser
        try {
            upiPayIntent.setPackage(null);
            String chooserTitle = "Select " + paymentType + " or any UPI App";
            Intent chooser = Intent.createChooser(upiPayIntent, chooserTitle);
            startActivityForResult(chooser, 1);
            Log.d("Payment", "Launched UPI chooser as fallback");
        } catch (ActivityNotFoundException e) {
            Log.e("Payment", "UPI chooser failed: " + e.getMessage());
            Toast.makeText(getActivity(), "No UPI apps found. Please install " + paymentType + " or any UPI app.", Toast.LENGTH_LONG).show();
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
            Log.d("Payment", "=== PAYMENT RESULT RECEIVED ===");
            Log.d("Payment", "RequestCode: " + requestCode + ", ResultCode: " + resultCode);
            Log.d("Payment", "PaymentType: " + paymenttype);
            Log.d("Payment", "TransactionId: " + transactionId);

            // Log all intent data for debugging
            if (data != null) {
                Log.d("Payment", "Intent data present");
                if (data.getExtras() != null) {
                    Log.d("Payment", "Intent extras: " + data.getExtras().toString());
                }
                String response = data.getStringExtra("response");
                String status = data.getStringExtra("Status");
                String txnId = data.getStringExtra("txnId");
                String responseCode = data.getStringExtra("responseCode");
                Log.d("Payment", "Response: " + response);
                Log.d("Payment", "Status: " + status);
                Log.d("Payment", "TxnId: " + txnId);
                Log.d("Payment", "ResponseCode: " + responseCode);
            } else {
                Log.d("Payment", "Intent data is NULL - User likely pressed Back or cancelled");
            }

            // CRITICAL: Check for cancellation FIRST - before any success checks
            // User pressing Back in PhonePe/Paytm typically returns RESULT_CANCELED or resultCode 0 with null/empty data
            if (resultCode == RESULT_CANCELED) {
                Log.w("Payment", "Payment CANCELLED by user (RESULT_CANCELED)");
                toast("Payment Cancelled");
                return; // DO NOT credit wallet
            }

            // For PhonePe/Paytm: Handle cancellation when data is null or empty
            if ("PhonePe".equalsIgnoreCase(paymenttype) || "Paytm".equalsIgnoreCase(paymenttype)) {
                // If data is null, user likely pressed Back - DO NOT credit
                if (data == null) {
                    Log.w("Payment", "PhonePe/Paytm: data is null - User pressed Back. DO NOT credit wallet.");
                    toast("Payment Cancelled");
                    return; // DO NOT credit wallet
                }

                // Check response string
                String response = data.getStringExtra("response");
                if (response == null || response.trim().isEmpty()) {
                    Log.w("Payment", "PhonePe/Paytm: response is null/empty - User likely cancelled. DO NOT credit wallet.");
                    toast("Payment Cancelled");
                    return; // DO NOT credit wallet
                }

                // Only proceed if we have a valid response
                String responseLower = response.toLowerCase();
                
                // STRICT: Only credit on EXPLICIT success - NO "submitted" or "pending"
                // Payment must be COMPLETED, not just initiated
                if (responseLower.contains("success") && (response.contains("00") || responseLower.contains("completed"))) {
                    Log.i("Payment", "PhonePe/Paytm: Payment SUCCESS confirmed. Proceeding to verify with backend.");
                    toast("Payment Successful! Verifying with server...");
                    verifyAndCreditWallet();
                    return;
                } 
                // STRICT: Submitted/Pending - DO NOT credit automatically
                // These mean payment is still in progress, not completed
                else if (responseLower.contains("submitted") || responseLower.contains("pending") || 
                         responseLower.contains("initiated") || responseLower.contains("processing")) {
                    Log.w("Payment", "PhonePe/Paytm: Payment SUBMITTED/PENDING - NOT completed. DO NOT credit wallet.");
                    toast("Payment is still processing. Please complete payment and try again.");
                    return; // DO NOT credit wallet - payment not completed
                }
                // Explicit failure
                else if (responseLower.contains("failed") || responseLower.contains("fail") || 
                         responseLower.contains("cancel") || responseLower.contains("error")) {
                    Log.w("Payment", "PhonePe/Paytm: Payment FAILED/CANCELLED. Response: " + response);
                    toast("Payment Failed or Cancelled");
                    return; // DO NOT credit wallet
                }
                // Unknown response - DO NOT assume success
                else {
                    Log.e("Payment", "PhonePe/Paytm: UNKNOWN response - DO NOT credit wallet. Response: " + response);
                    toast("Payment status unknown. Please verify transaction manually or contact support.");
                    return; // DO NOT credit wallet - be conservative
                }
            }

            // For "Other UPI" - handle cancellation
            if ("Other UPI".equalsIgnoreCase(paymenttype)) {
                if (resultCode == RESULT_CANCELED) {
                    Log.w("Payment", "Other UPI: User cancelled chooser");
                    toast("Payment Cancelled");
                    return;
                } else if (resultCode == RESULT_OK || resultCode == 0) {
                    // UPI app selected - payment may or may not be completed
                    // DO NOT credit immediately - user needs to complete payment in UPI app
                    Log.i("Payment", "Other UPI: App selected, payment may be in progress");
                    toast("Payment initiated. Please complete payment in the selected UPI app and verify manually.");
                    return; // DO NOT credit wallet - wait for manual verification
                }
            }

            // For result code 0 (not RESULT_OK) - likely app launch failure or cancellation
            if (resultCode == 0) {
                Log.w("Payment", "Result code 0 - App launch may have failed or user cancelled");
                // Check if data is null - if so, definitely cancelled
                if (data == null) {
                    Log.w("Payment", "Result code 0 with null data - User cancelled. DO NOT credit wallet.");
                    toast("Payment Cancelled");
                    return;
                }
                // If data exists, might be app-specific response, but be conservative
                Log.w("Payment", "Result code 0 with data - Uncertain status. DO NOT credit wallet without verification.");
                toast("Payment status uncertain. Please verify transaction manually.");
                return;
            }

            // For RESULT_OK or other success codes - verify response before crediting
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

                    if (response != null && !response.trim().isEmpty()) {
                        String responseLower = response.toLowerCase();
                        
                        // STRICT: Only credit on EXPLICIT success - NO "submitted" or "pending"
                        // Payment must be COMPLETED, not just initiated
                        if (responseLower.contains("success") && (response.contains("00") || responseLower.contains("completed"))) {
                            Log.i("Payment", "UPI: Payment SUCCESS confirmed. Verifying with backend.");
                            toast("Payment Successful! Verifying with server...");
                            verifyAndCreditWallet();
                        } 
                        // STRICT: Submitted/Pending - DO NOT credit automatically
                        // These mean payment is still in progress, not completed
                        else if (responseLower.contains("submitted") || responseLower.contains("pending") || 
                                 responseLower.contains("initiated") || responseLower.contains("processing")) {
                            Log.w("Payment", "UPI: Payment SUBMITTED/PENDING - NOT completed. DO NOT credit wallet.");
                            toast("Payment is still processing. Please complete payment and try again.");
                            // DO NOT credit wallet - payment not completed
                        } 
                        // Explicit failure
                        else if (responseLower.contains("failed") || responseLower.contains("fail") || 
                                 responseLower.contains("cancel") || responseLower.contains("error")) {
                            Log.w("Payment", "UPI: Payment FAILED. Response: " + response);
                            toast("Payment Failed");
                        } 
                        // Unknown response - DO NOT assume success
                        else {
                            Log.e("Payment", "UPI: UNKNOWN response - DO NOT credit wallet. Response: " + response);
                            toast("Payment status unknown. Please verify transaction manually or contact support.");
                        }
                    } else {
                        // No response data - DO NOT credit
                        Log.w("Payment", "UPI: No response data - DO NOT credit wallet");
                        toast("Payment status not received. Please verify transaction manually or contact support.");
                    }
                } else {
                    // No data returned - DO NOT credit
                    Log.w("Payment", "UPI: No data returned - DO NOT credit wallet");
                    toast("Payment status not received. Please verify transaction manually or contact support.");
                }
            } else {
                // Unknown result code - DO NOT credit
                Log.e("Payment", "Unknown result code: " + resultCode + " - DO NOT credit wallet");
                toast("Payment status uncertain. Please verify transaction manually or contact support.");
            }
            
            Log.d("Payment", "=== PAYMENT RESULT HANDLING COMPLETE ===");
        }
    }

    /**
     * Verify payment with backend before crediting wallet.
     * STRICT: Only call this when payment is EXPLICITLY confirmed as successful.
     * This ensures we never credit wallet based solely on client-side response.
     */
    private void verifyAndCreditWallet() {
        // STRICT: Validate transaction ID before sending to backend
        if (transactionId == null || transactionId.trim().isEmpty()) {
            Log.e("Payment", "verifyAndCreditWallet: Transaction ID is null/empty. Cannot verify payment.");
            toast("Transaction ID missing. Payment cannot be verified.");
            return;
        }
        
        // STRICT: Validate amount before sending to backend
        if (amount == null || amount.trim().isEmpty()) {
            Log.e("Payment", "verifyAndCreditWallet: Amount is null/empty. Cannot verify payment.");
            toast("Amount missing. Payment cannot be verified.");
            return;
        }
        
        Log.i("Payment", "verifyAndCreditWallet: Starting STRICT backend verification for transaction: " + transactionId);
        Log.i("Payment", "Amount: " + amount + ", PaymentType: " + paymenttype);
        
        // Backend addMoney.php MUST verify the actual payment status before crediting
        // Backend should check with payment gateway/bank to confirm payment was actually received
        addMoney();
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
			case "other upi":
				return null; // No specific package for Other UPI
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
			} else if ("Other UPI".equalsIgnoreCase(paymenttype)) {
				// For Other UPI, show chooser again
				toast("Please select a UPI app from the chooser");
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
						Log.d("Payment", "Other UPI: " + other_upi);
						Log.d("Payment", "PhonePe UPI: " + phonpe_upi);
						Log.d("Payment", "Paytm UPI: " + paytm_upi);

						if (type==1) {
							if (phonpe_upi != null && !phonpe_upi.trim().isEmpty()) {
								makeUpiPayment(phonpe_upi, HomePageActivity.adminName, "PhonePe");
							} else {
								// Use fallback UPI ID if server data is not loaded
								String fallbackUpi = "0793731a0244391.bqr@kotak";
								Log.d("Payment", "Using fallback UPI ID: " + fallbackUpi);
								makeUpiPayment(fallbackUpi, HomePageActivity.adminName, "PhonePe");
							}
						}
						else if (type==2) {
							if (paytm_upi != null && !paytm_upi.trim().isEmpty()) {
								makeUpiPayment(paytm_upi, HomePageActivity.adminName, "Paytm");
							} else {
								// Use fallback UPI ID if server data is not loaded
								String fallbackUpi = "0793731a0244391.bqr@kotak";
								Log.d("Payment", "Using fallback UPI ID: " + fallbackUpi);
								makeUpiPayment(fallbackUpi, HomePageActivity.adminName, "Paytm");
							}
						}
						else if (type==3) {
							if (other_upi != null && !other_upi.trim().isEmpty()) {
								makeUpiPayment(other_upi, HomePageActivity.adminName, "Other UPI");
							} else {
								// Use fallback UPI ID if server data is not loaded
								String fallbackUpi = "0793731a0244391.bqr@kotak";
								Log.d("Payment", "Using fallback UPI ID: " + fallbackUpi);
								makeUpiPayment(fallbackUpi, HomePageActivity.adminName, "Other UPI");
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

	/**
	 * Sends payment verification request to backend.
	 * Backend MUST verify payment status with payment gateway before crediting wallet.
	 * This method includes guards to prevent duplicate requests.
	 */
	public void addMoney() {
		// Guard: Prevent duplicate wallet credit requests for same transaction
		if (isWalletCreditInProgress) {
			Log.w("Payment", "addMoney: Wallet credit already in progress. Ignoring duplicate request.");
			toast("Payment verification already in progress. Please wait...");
			return;
		}
		
		if (transactionId == null || transactionId.trim().isEmpty()) {
			Log.e("Payment", "addMoney: Transaction ID is null/empty. Cannot proceed.");
			toast("Transaction ID missing. Please try again.");
			return;
		}
		
		// Guard: Prevent duplicate credit for same transaction ID
		if (lastCreditedTransactionId != null && lastCreditedTransactionId.equals(transactionId)) {
			Log.w("Payment", "addMoney: Transaction " + transactionId + " already processed. Ignoring duplicate request.");
			toast("This transaction has already been processed.");
			return;
		}
		
		Log.i("Payment", "=== STARTING WALLET CREDIT REQUEST ===");
		Log.i("Payment", "TransactionId: " + transactionId);
		Log.i("Payment", "Amount: " + amount);
		Log.i("Payment", "PaymentType: " + paymenttype);
		Log.i("Payment", "MemberId: " + memberId);
		
		isWalletCreditInProgress = true;
		progressBar.showDialog();
		
		ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
		// Sanitize amount to numeric string (keep only digits)
		try {
			String cleanAmount = amount == null ? "" : amount.replaceAll("[^0-9]", "");
			int amountValue = Integer.parseInt(cleanAmount);
			amount = String.valueOf(amountValue);
			Log.d("Payment", "Sanitized amount for API: " + amount);
		} catch (Exception e) {
			Log.e("Payment", "Amount sanitize/parse failed: raw='" + amount + "' error=" + e.getMessage());
			isWalletCreditInProgress = false;
			progressBar.hideDiaolg();
			toast("Invalid amount. Please try again.");
			return;
		}
		
		Call<DataResponse> call = apiConfig.addMoneyInfo(memberId, amount, transactionId, paymenttype);
		Log.d("Payment", "Calling addMoney.php API: memberId=" + memberId + ", amount=" + amount + ", txnId=" + transactionId + ", type=" + paymenttype);
		
		call.enqueue(new Callback<DataResponse>() {
			@Override
			public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
				isWalletCreditInProgress = false;
				progressBar.hideDiaolg();
				
				Log.d("Payment", "addMoney.php API Response received. HTTP Code: " + response.code());
				
				if (response.isSuccessful() && response.body() != null) {
					String status = response.body().getStatus();
					String message = response.body().getMessage();
					
					Log.i("Payment", "addMoney.php API Response - Status: " + status + ", Message: " + message);

					// STRICT: Only show success screen if backend EXPLICITLY confirms payment verification
					// Backend should only return "success" if payment was ACTUALLY verified and wallet credited
					if (status != null && status.equalsIgnoreCase("success")) {
						// Backend confirmed payment verification - show success screen
						layout.setVisibility(View.GONE);
						success.setVisibility(View.VISIBLE);

						btnSuccess.setOnClickListener(new View.OnClickListener() {
							@Override
							public void onClick(View v) {
								success.setVisibility(View.GONE);
								startActivity(new Intent(getActivity(), HomePageActivity.class));
							}
						});
						// Mark this transaction as processed to prevent duplicates
						lastCreditedTransactionId = transactionId;
						
						Log.i("Payment", "=== WALLET CREDIT SUCCESS ===");
						Log.i("Payment", "TransactionId: " + transactionId + " - Wallet credited successfully");
						
						android.content.Context ctx = getContext();
						if (ctx != null) {
							Toast.makeText(ctx, "Add Money Request has been successfully sent", Toast.LENGTH_SHORT).show();
						}
						
						// Refresh wallet balance
						try { 
							com.sanwariya999.Mvvm.FetchDataRepository.profileDetails(); 
							Log.d("Payment", "Wallet balance refresh requested");
						} catch (Exception e) {
							Log.e("Payment", "Failed to refresh wallet balance: " + e.getMessage());
						}
					} else {
						// STRICT: Backend did not confirm success - payment NOT verified
						// DO NOT show success screen, DO NOT credit wallet
						Log.w("Payment", "=== WALLET CREDIT NOT CONFIRMED ===");
						Log.w("Payment", "Backend status: " + status + " - Wallet NOT credited");
						
						// Keep payment screen visible - user needs to retry or contact support
						layout.setVisibility(View.VISIBLE);
						success.setVisibility(View.GONE);
						
						android.content.Context ctx = getContext();
						String displayMessage = (message == null || message.trim().isEmpty()) ? 
							"Payment verification failed. Please check transaction or contact support." : message;
						if (ctx != null) {
							Toast.makeText(ctx, displayMessage, Toast.LENGTH_LONG).show();
						}
					}
				} else {
					Log.e("Payment", "addMoney.php API Error - Response not successful or body is null");
					android.content.Context ctx = getContext();
					if (ctx != null) {
						Toast.makeText(ctx, "Server error. Please verify transaction manually.", Toast.LENGTH_SHORT).show();
					}
				}
				
				Log.d("Payment", "=== WALLET CREDIT REQUEST COMPLETE ===");
			}

			@Override
			public void onFailure(Call<DataResponse> call, Throwable t) {
				isWalletCreditInProgress = false;
				progressBar.hideDiaolg();
				
				Log.e("Payment", "=== WALLET CREDIT REQUEST FAILED ===");
				Log.e("Payment", "addMoney.php API Failure - URL: " + (call.request() != null ? call.request().url() : "unknown"));
				Log.e("Payment", "Error: " + t.getMessage());
				if (t.getCause() != null) {
					Log.e("Payment", "Cause: " + t.getCause().getMessage());
				}
				
				android.content.Context ctx = getContext();
				if (ctx != null) {
					Toast.makeText(ctx, "Connection Failure. Please verify transaction manually or try again.", Toast.LENGTH_SHORT).show();
				}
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
				// Clean the amount string by keeping only digits
				String cleanAmount = amount.replaceAll("[^0-9]", "");
				try {
					int amountValue = Integer.parseInt(cleanAmount);
					if (amountValue < minimumdepositamount) {
						Toast.makeText(getContext(), "Minimum Deposit Amount is \u20B9"+minimumdepositamount, Toast.LENGTH_SHORT).show();
					}
					else if (maximumdepositamount > 0 && amountValue > maximumdepositamount) {
						Toast.makeText(getContext(), "Maximum Deposit Amount is \u20B9"+maximumdepositamount, Toast.LENGTH_SHORT).show();
					}
					// Ensure user selected a payment app before proceeding
					else if (paymenttype == null || paymenttype.trim().isEmpty() || type == 0) {
						Toast.makeText(getContext(), "Please select any payment app", Toast.LENGTH_SHORT).show();
					}
					else {
						// Ensure amount sent to API is numeric without currency symbols
						amount = String.valueOf(amountValue);
						tranId();
					}
				} catch (NumberFormatException e) {
					Toast.makeText(getContext(), "Please enter a valid amount", Toast.LENGTH_SHORT).show();
				}
			} else {
				fieldAmount.setError("enter amount");
			}
		} else if (v.getId() == R.id.layoutPhonepe) {
			Log.d("Payment", "PhonePe icon clicked");
			type = 1;
			updateSelectionUI();
		} else if (v.getId() == R.id.layoutPaytm) {
			Log.d("Payment", "Paytm icon clicked");
			type = 2;
			updateSelectionUI();
		} else if (v.getId() == R.id.layoutOtherUpi) {
			Log.d("Payment", "Other UPI icon clicked");
			type = 3;
			updateSelectionUI();
		}
	}

	private String formatINR(int amount) {
		java.text.NumberFormat nf = java.text.NumberFormat.getInstance(new java.util.Locale("en", "IN"));
		nf.setGroupingUsed(true);
		return "\u20B9" + nf.format(amount);
	}
	
	// Transaction notification methods
	private void startPeriodicNotifications() {
		if (transactionNotificationBanner == null || notificationText == null) {
			return;
		}
		
		notificationHandler = new Handler();
		notificationRunnable = new Runnable() {
			@Override
			public void run() {
				showRandomNotification();
				// Schedule next notification after 8-15 seconds
				long delay = (long)(8000 + Math.random() * 7000); // Random between 8-15 seconds
				notificationHandler.postDelayed(this, delay);
			}
		};
		
		// Show first notification after 3 seconds
		notificationHandler.postDelayed(notificationRunnable, 3000);
	}
	
	private void showRandomNotification() {
		if (transactionNotificationBanner == null || notificationText == null || getActivity() == null) {
			return;
		}
		
		// Get random name
		String randomName = indianNames[(int)(Math.random() * indianNames.length)];
		
        // Get random amount with varied ranges and ensure it ends with "0" (multiple of 10)
        // Common: 500-5000 (60%), Medium: 5000-10000 (25%), Large: 10000-20000 (15%)
        double rand = Math.random();
        int baseAmount;
        if (rand < 0.60) {
            baseAmount = 500 + (int)(Math.random() * 4500);
        } else if (rand < 0.85) {
            baseAmount = 5000 + (int)(Math.random() * 5000);
        } else {
            baseAmount = 10000 + (int)(Math.random() * 10000);
        }
        // Round to nearest lower multiple of 10 to ensure last digit is 0
        int randomAmount = (baseAmount / 10) * 10;
        if (randomAmount < 10) { randomAmount = 10; }

        // Format amount with Indian number format
        String formattedAmount = formatINR(randomAmount);
		
		// Set notification text
		String notificationMessage = randomName + " added " + formattedAmount + " successfully.";
		notificationText.setText(notificationMessage);
		
		// Show notification with slide-in animation from top
		transactionNotificationBanner.setVisibility(View.VISIBLE);
		TranslateAnimation slideIn = new TranslateAnimation(
			TranslateAnimation.RELATIVE_TO_PARENT, 0.0f,
			TranslateAnimation.RELATIVE_TO_PARENT, 0.0f,
			TranslateAnimation.RELATIVE_TO_PARENT, -1.0f,
			TranslateAnimation.RELATIVE_TO_PARENT, 0.0f
		);
		slideIn.setDuration(300);
		transactionNotificationBanner.startAnimation(slideIn);
		
		// Auto-hide after 4 seconds
		notificationHandler.postDelayed(new Runnable() {
			@Override
			public void run() {
				hideNotification();
			}
		}, 4000);
	}
	
	private void hideNotification() {
		if (transactionNotificationBanner == null || transactionNotificationBanner.getVisibility() != View.VISIBLE) {
			return;
		}
		
		// Slide out animation to top
		TranslateAnimation slideOut = new TranslateAnimation(
			TranslateAnimation.RELATIVE_TO_PARENT, 0.0f,
			TranslateAnimation.RELATIVE_TO_PARENT, 0.0f,
			TranslateAnimation.RELATIVE_TO_PARENT, 0.0f,
			TranslateAnimation.RELATIVE_TO_PARENT, -1.0f
		);
		slideOut.setDuration(300);
		slideOut.setAnimationListener(new Animation.AnimationListener() {
			@Override
			public void onAnimationStart(Animation animation) {}
			
			@Override
			public void onAnimationEnd(Animation animation) {
				if (transactionNotificationBanner != null) {
					transactionNotificationBanner.setVisibility(View.GONE);
				}
			}
			
			@Override
			public void onAnimationRepeat(Animation animation) {}
		});
		transactionNotificationBanner.startAnimation(slideOut);
	}
	
	@Override
	public void onDestroyView() {
		super.onDestroyView();
		// Stop notifications when fragment is destroyed
		if (notificationHandler != null && notificationRunnable != null) {
			notificationHandler.removeCallbacks(notificationRunnable);
		}
	}
	
	@Override
	public void onPause() {
		super.onPause();
		// Pause notifications when fragment is paused
		if (notificationHandler != null && notificationRunnable != null) {
			notificationHandler.removeCallbacks(notificationRunnable);
		}
	}
	
	@Override
	public void onResume() {
		super.onResume();
		// Resume notifications when fragment is resumed
		if (view != null && transactionNotificationBanner != null) {
			startPeriodicNotifications();
		}
	}
}

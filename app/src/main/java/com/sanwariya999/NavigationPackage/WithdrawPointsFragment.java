package com.sanwariya999.NavigationPackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import android.widget.Toast;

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
import com.sanwariya999.Mvvm.FetchDataRepository;
import com.sanwariya999.R;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WithdrawPointsFragment extends Fragment implements View.OnClickListener
{
    View view;
    EditText edt_withdrawPoints;
    String withdrawAmountString;
    String memberId;
    MaterialButton withdrawBtn;
    RelativeLayout parentRelativeLayout;
    LinearLayout childRelativeLayout;
    Button okay;
    ProgressBar progressBar;
    DataViewModel mainViewModel;
    TextView txt_minamount;
    RelativeLayout layout;
    int minimumwithdrwalamt=0,maximumwithdrawalamount=0;
    boolean iswithdrawalenabled=false;
    TextView withdrawTxttime;
    TextView marqueeWithdrawText;
    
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

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState)
    {
        view = inflater.inflate(R.layout.fragment_withdraw_points, container, false);
        SharedPreferences sharedPreferences = getActivity().getSharedPreferences("CustomerDetails", Context.MODE_PRIVATE);
        memberId = sharedPreferences.getString("CustomerId", "");
        init();
        mutablelivedata();
        return view;
    }

    private void init()
    {
        HomePageActivity.isHomeFragment = false;
        progressBar = new ProgressBar(getActivity());
        edt_withdrawPoints = view.findViewById(R.id.edt_withdrawPoints);
        txt_minamount = view.findViewById(R.id.txt_minamount);

        withdrawBtn = view.findViewById(R.id.withdrawBtn);
        withdrawTxttime = view.findViewById(R.id.withdrawTxttime);
        marqueeWithdrawText = view.findViewById(R.id.marqueeWithdrawText);
        withdrawBtn.setOnClickListener(this);
        childRelativeLayout = view.findViewById(R.id.childRelativeLayout);
        parentRelativeLayout = view.findViewById(R.id.parentRelativeLayout);
        okay = view.findViewById(R.id.succesBtnWithdraw);
        layout = view.findViewById(R.id.layout);
        layout.setOnClickListener(this);
        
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
    }

    public void mutablelivedata()
    {
        mainViewModel = new ViewModelProvider(this).get(DataViewModel.class);
        
        // Trigger API call to get admin details
        FetchDataRepository.getAdminDetailsall();
        
        mainViewModel.getAdminDetailsall().observe(getActivity(), new Observer<List<AdminDetaisModel>>() {
            @Override
            public void onChanged(List<AdminDetaisModel> adminDetaisModels)
            {
                if(adminDetaisModels!=null)
                {
                    if(adminDetaisModels.size()>0)
                    {
                        try
                        {
                            minimumwithdrwalamt=Integer.parseInt(adminDetaisModels.get(0).getMin_withdreal_rate());
                            maximumwithdrawalamount=Integer.parseInt(adminDetaisModels.get(0).getMax_withdrawal_rate());
                            txt_minamount.setText("Minimum Withdrawal Amount \u20B9"+minimumwithdrwalamt);
                            iswithdrawalenabled=adminDetaisModels.get(0).isIswithdrwaltenable();
                            withdrawTxttime.setText("Withdrawal time: "+adminDetaisModels.get(0).getWithdrwalOpenTime()+" to "+adminDetaisModels.get(0).getWithdrwalCloseTime());
                            
                            // Get time from API
                            String openTime = adminDetaisModels.get(0).getWithdrwalOpenTime();
                            String closeTime = adminDetaisModels.get(0).getWithdrwalCloseTime();
                            
                            // Set only English text
                            if (marqueeWithdrawText != null) {
                                String text = "Note: Withdrawals are allowed only between " + openTime + " and " + closeTime;
                                marqueeWithdrawText.setText(text);
                            }
                            
                            // Start marquee animation
                            marqueeWithdrawText.setSelected(true);
                        }
                        catch (Exception e)
                        {
                            // Set default text if there's an error
                            marqueeWithdrawText.setText("Note: Withdrawal time information is not available");
                            withdrawTxttime.setText("Withdrawal time: Not available");
                        }
                    }
                    else
                    {
                        // Set default text if no data
                        marqueeWithdrawText.setText("Note: Withdrawal time information is not available");
                        withdrawTxttime.setText("Withdrawal time: Not available");
                    }
                }
                else
                {
                    // Set default text if null data
                    marqueeWithdrawText.setText("Note: Withdrawal time information is not available");
                    withdrawTxttime.setText("Withdrawal time: Not available");
                }
            }
        });
    }

    private void sendRequest()
    {
        withdrawAmountString = edt_withdrawPoints.getText().toString().trim();
        if (withdrawAmountString.isEmpty()) {
            edt_withdrawPoints.setError("Please Enter Points");
        }
        else if (!iswithdrawalenabled) {
            Toast.makeText(getActivity(),"You can not withdrawal this time.Please try on withdrawal time",Toast.LENGTH_LONG).show();
        }
       else if (Integer.parseInt(withdrawAmountString)<minimumwithdrwalamt) {
            edt_withdrawPoints.setError("Minimum Withdrawal points "+minimumwithdrwalamt);
        }
        else if (Integer.parseInt(withdrawAmountString)>maximumwithdrawalamount) {
            edt_withdrawPoints.setError("Maximum Withdrawal points "+maximumwithdrawalamount);
        }
        else {
            // CRITICAL: Check wallet balance before sending withdrawal request
            try {
                int withdrawAmount = Integer.parseInt(withdrawAmountString);
                int currentWalletBalance = 0;
                
                // Get current wallet balance
                if (HomePageActivity.wallet_amt != null && !HomePageActivity.wallet_amt.trim().isEmpty()) {
                    currentWalletBalance = Integer.parseInt(HomePageActivity.wallet_amt);
                } else {
                    Toast.makeText(getContext(), "Unable to fetch wallet balance. Please try again.", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                // Validate: Withdrawal amount should not exceed wallet balance
                if (withdrawAmount > currentWalletBalance) {
                    edt_withdrawPoints.setError("Insufficient balance. Available: ₹" + currentWalletBalance);
                    Toast.makeText(getContext(), "Insufficient wallet balance. Available: ₹" + currentWalletBalance, Toast.LENGTH_LONG).show();
                    return;
                }
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Invalid amount format. Please enter a valid number.", Toast.LENGTH_SHORT).show();
                return;
            } catch (Exception e) {
                Toast.makeText(getContext(), "Error checking wallet balance. Please try again.", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Proceed with withdrawal request only if balance is sufficient
            progressBar.showDialog();
            ApiConfig apiConfig = AppConfig.getRetrofit().create(ApiConfig.class);
            Call<DataResponse> call = apiConfig.withdrawPointRequest(memberId, withdrawAmountString);
            call.enqueue(new Callback<DataResponse>() {
                @Override
                public void onResponse(Call<DataResponse> call, Response<DataResponse> response) {
                    if (response.isSuccessful()) {
                        String status = response.body().getStatus();
                        String newAmount = response.body().getNewWalletAmount();
                        if (status.equalsIgnoreCase("Processing")) {
                            Toast.makeText(getContext(), "Request Successfully Send", Toast.LENGTH_SHORT).show();
                            childRelativeLayout.setVisibility(View.GONE);
                            parentRelativeLayout.setVisibility(View.VISIBLE);
                            okay.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    startActivity(new Intent(getContext(), HomePageActivity.class));

//                                    parentRelativeLayout.setVisibility(View.GONE);
//                                    edt_withdrawPoints.setText("");
//                                    childRelativeLayout.setVisibility(View.VISIBLE);
                                }
                            });
                        } else if (status.equalsIgnoreCase("Low Wallet Balance")) {
                            Toast.makeText(getContext(), "Insufficient Fund In Wallet", Toast.LENGTH_LONG).show();
                        } else {
                            Toast.makeText(getContext(), "Can't Not Send Request", Toast.LENGTH_SHORT).show();
                        }
                    }
                    progressBar.hideDiaolg();
                }

                @Override
                public void onFailure(Call<DataResponse> call, Throwable t) {
                    Toast.makeText(getContext(), "Network Connection Failure", Toast.LENGTH_SHORT).show();
                    progressBar.hideDiaolg();
                }
            });
        }
    }

    private void hideInputMethod() {
        InputMethodManager imm = (InputMethodManager) getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.findViewById(android.R.id.content).getWindowToken(), 0);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.withdrawBtn) {
//                withdrawAmountString = edt_withdrawPoints.getEditText().getText().toString().trim();
//                int enteredAmount = 0;
//                enteredAmount = Integer.parseInt(withdrawAmountString);
//                if (enteredAmount >= 500) {
            sendRequest();
            closeKeyboard();
//                } else {
//                    Toast.makeText(getContext(), "You Can Withdraw minimum 500", Toast.LENGTH_SHORT).show();
//                }
        } else if (v.getId() == R.id.layout) {
            // Do nothing
        }
    }

    private void closeKeyboard()
    {
        InputMethodManager imm = (InputMethodManager)getActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(),0);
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
        
        // Generate random amount for withdrawal notifications with constraints:
        // - Minimum must be at least 1000
        // - Respect configured maximum if available
        // - Amount must end with "00" (multiple of 100) e.g., 1000, 2500, 3300, 5500
        int minAmt = Math.max(1000, minimumwithdrwalamt > 0 ? minimumwithdrwalamt : 1000);
        int maxAmt = (maximumwithdrawalamount > 0 ? maximumwithdrawalamount : Math.max(minAmt, 20000));
        if (maxAmt < minAmt) { maxAmt = minAmt; }
        // Pick a raw value in range, then round down to nearest 100 to ensure trailing "00"
        int raw = minAmt + (int)(Math.random() * Math.max(1, (maxAmt - minAmt + 1)));
        int randomAmount = (raw / 100) * 100;
        if (randomAmount < minAmt) { randomAmount = minAmt + (100 - (minAmt % 100)) % 100; }
        if (randomAmount > maxAmt) { randomAmount = (maxAmt / 100) * 100; }

        // Format amount with Indian number format
        String formattedAmount = formatINR(randomAmount);
        
        // Set notification text - changed "added" to "withdraw"
        String notificationMessage = randomName + " withdraw " + formattedAmount + " successfully.";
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


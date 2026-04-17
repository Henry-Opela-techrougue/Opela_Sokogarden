package com.example.opela_sokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import java.net.InetAddress

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // code hapa

                // initialize mobile ads
                MobileAds.initialize(applicationContext)

        //variable for the Request ad
        val adRequest = AdRequest.Builder().build()

        //variable for the view
        val adView : AdView = findViewById(R.id.adview)

        //show the ad
        adView.loadAd(adRequest)

        //sign in
        val signInBtn : Button = findViewById(R.id.signin)
        signInBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignInActivity::class.java)
            startActivity(intent)
        }

        //sign up
        val signUpBtn : Button = findViewById(R.id.signup)
        signUpBtn.setOnClickListener {
            val intent = Intent(applicationContext, SignUpActivity::class.java)
            startActivity(intent)
        }
        // end of sign in

        //about us
        val aboutBtn : Button = findViewById(R.id.about_us)
        aboutBtn.setOnClickListener {
            startActivity(Intent(applicationContext, AboutUsActivity::class.java))
        }
        //end of about us btn

        //contact us btn
        val contactUsBtn : Button = findViewById(R.id.contact_us)
        contactUsBtn.setOnClickListener {
            startActivity(Intent(applicationContext, ContactUsActivity::class.java))
        }

        //logout btn
        val logoutBtn : Button = findViewById(R.id.logout)
        logoutBtn.setOnClickListener{
            getSharedPreferences("user_session", MODE_PRIVATE).edit().clear().apply()
            recreate()
        }

        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        val username = prefs.getString("username", "")

        val usernameTxt : TextView = findViewById(R.id.username_txt)

        if (username == "") {
            logoutBtn.visibility = View.GONE
            usernameTxt.visibility = View.GONE
        }else{
            signInBtn.visibility = View.GONE
            signUpBtn.visibility = View.GONE
            logoutBtn.visibility = View.VISIBLE
            usernameTxt.visibility = View.VISIBLE
            usernameTxt.text = "Welcome $username"


        }

        //find the views for progress bar and recyclerview
        val progressBar : ProgressBar = findViewById(R.id.progress_bar)
        val recyclerView : RecyclerView = findViewById(R.id.recycler_view)

        //api end point for get products
        val api = "https://kmuturi.alwaysdata.net/api/get_products"

        //Api helper to fetch the products
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerView, progressBar)
    }




}
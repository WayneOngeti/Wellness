package com.example.tembowayne

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    var mInterstitialAd: InterstitialAd?=null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Banner ad
        MobileAds.initialize(this)
        val adview=findViewById<AdView>(R.id.adview)
        val adRequest= AdRequest.Builder().build()
        adview.loadAd(adRequest)
        LoadInterstitialAd()







        val health_recipe=findViewById<Button>(R.id.healthy_recipes)
        val nutrition=findViewById<Button>(R.id.nutrition)
        val meditation=findViewById<Button>(R.id.meditation)
        val hydrationAlert=findViewById<Button>(R.id.hydration)
        val startexercise=findViewById<Button>(R.id.start)
        val dailyMotivation=findViewById<Button>(R.id.motivation)
        val dailyGoals=findViewById<Button>(R.id.goals)
        val checkProgress=findViewById<Button>(R.id.check_progress)

        health_recipe.setOnClickListener {
            val intent= Intent(this, HealthyRecipes::class.java)
            startActivity(intent)
            showinterstitialAd()

        }

        nutrition.setOnClickListener {
            val intent= Intent(this, Nutrition::class.java)
            startActivity(intent)
        }
        meditation.setOnClickListener {
            val intent= Intent(this, Meditation::class.java)
            startActivity(intent)
        }
        hydrationAlert.setOnClickListener {
            val intent= Intent(this, HydrationAlert::class.java)
            startActivity(intent)
        }
        startexercise.setOnClickListener {
            val intent= Intent(this, Startexercise::class.java)
            startActivity(intent)
        }
        dailyMotivation.setOnClickListener {
            val intent= Intent(this, DailyMotivation::class.java)
            startActivity(intent)
        }
        dailyGoals.setOnClickListener {
            val intent= Intent(this, DailyGoals::class.java)
            startActivity(intent)
        }
        checkProgress.setOnClickListener {
            val intent= Intent(this, CheckProgress::class.java)
            startActivity(intent)
        }


    }

//    function to load the interstitial  ad
fun LoadInterstitialAd(){
    val adRequest= AdRequest.Builder().build()
    InterstitialAd.load(this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                mInterstitialAd=null
            }
        })
}
//    function to load the ad
fun showinterstitialAd(){
    if(mInterstitialAd!=null){
        mInterstitialAd?.show(this)
    }

}
}
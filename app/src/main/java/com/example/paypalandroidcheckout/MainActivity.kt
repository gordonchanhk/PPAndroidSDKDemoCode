package com.example.paypalandroidcheckout

import android.content.Intent
import android.os.Bundle
import android.os.StrictMode
import android.os.StrictMode.ThreadPolicy
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.paypal.android.corepayments.CoreConfig
import com.paypal.android.corepayments.Environment
import com.paypal.android.corepayments.PayPalSDKError
import com.paypal.android.paypalwebpayments.PayPalWebCheckoutClient
import com.paypal.android.paypalwebpayments.PayPalWebCheckoutFundingSource
import com.paypal.android.paypalwebpayments.PayPalWebCheckoutListener
import com.paypal.android.paypalwebpayments.PayPalWebCheckoutRequest
import com.paypal.android.paypalwebpayments.PayPalWebCheckoutResult
import java.net.URL


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val policy = ThreadPolicy.Builder().permitAll().build()
        StrictMode.setThreadPolicy(policy)
        super.onCreate(savedInstanceState)
        lateinit var btn : Button
        Log.i("Result","onCreate")

        val clientId:String = "AVEqQeTgMa-pKO-upUk9sU4_PueNV--iHF9thVXl1ubGR4mF7t8x5E730ry8-wA7cyz4iVt4w_7VWIHi";
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        btn = findViewById(R.id.launchPayPalBtn)
        Log.i("Result","Apply click event to button")
        btn.setOnClickListener {
            Log.i("Result", "Clicked")
            val config = CoreConfig(clientId, environment = Environment.SANDBOX)
            val returnUrl: String = "paypalandroidsdk"
            val payPalWebCheckoutClient = PayPalWebCheckoutClient(this@MainActivity, config, returnUrl)
            Log.i("create success?",payPalWebCheckoutClient.toString())

            payPalWebCheckoutClient.listener = object : PayPalWebCheckoutListener {
                override fun onPayPalWebSuccess(result: PayPalWebCheckoutResult) {
                    Log.i("Result","onPayPalWebSuccess")
                    // order was approved and is ready to be captured/authorized (see step 7)
                }
                override fun onPayPalWebFailure(error: PayPalSDKError) {
                    // handle the error
                    Log.i("Result","onPayPalWebFailure")
                }
                override fun onPayPalWebCanceled() {
                    // the user canceled the flow
                    Log.i("Result","onPayPalWebCanceled")
                }
            }


            lateinit var txtField : EditText
            txtField = findViewById(R.id.payPalOrderId)

            val ppOrderId = txtField.getText().toString()
            Log.i("Log", "ppOrderId:"+ppOrderId)
            val payPalWebCheckoutRequest = PayPalWebCheckoutRequest(ppOrderId, fundingSource = PayPalWebCheckoutFundingSource.PAYPAL)
            payPalWebCheckoutClient.start(payPalWebCheckoutRequest)
        }



    }
    override fun onNewIntent(newIntent: Intent?) {
        super.onNewIntent(intent)
        intent = newIntent
    }
}
package com.example.training_individual

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AlertDialogActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_alert_dialog)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        findViewById<Button>(R.id.show_dialog_button).setOnClickListener {
            showAlertDialog()
        }
    }


    fun showAlertDialog(){
        val view = LayoutInflater.from(this).inflate(R.layout.my_dialog,null)
         val builder = AlertDialog.Builder(this)
        builder.setView(view)
        val dialog = builder.create()

        view.findViewById<TextView>(R.id.dialog_title).text = "Admins"
        view.findViewById<TextView>(R.id.dialog_content).text = "there is must be little admin number"
        view.findViewById<Button>(R.id.cancel_button).setOnClickListener {
            dialog.dismiss()
        }
        view.findViewById<Button>(R.id.confirm_button).setOnClickListener {
            Toast.makeText(this,"dialog done successfully",Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }
        dialog.show()
        }


}
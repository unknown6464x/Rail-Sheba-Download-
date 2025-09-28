package com.mycompany.myapp;

import android.app.*;
import android.os.*;
import android.view.*;
import android.widget.*;
import android.view.View.*;
import android.widget.Magnifier.*;
import android.content.*;




public class MainActivity extends Activity implements OnClickListener
{
	
	private Button button;
	private TextView registerTextView, forgotTextView;
	private AlertDialog.Builder alertDialogBuilder;
	
	
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);
		
		registerTextView = findViewById(R.id.registerTextViewId);
		forgotTextView = findViewById(R.id.forgotTextViewId);
		button = (Button) findViewById(R.id.mainButton);
		
		button.setOnClickListener(this);
		registerTextView.setOnClickListener(this);
		forgotTextView.setOnClickListener(this);
		
		
		
    }

	@Override
	public void onClick(View v)
	{
		if(v.getId()==R.id.forgotTextViewId){
			Toast.makeText(MainActivity.this,"পাসওয়ার্ড ভুলে যাও কেনো বাল ফালাবার?",Toast.LENGTH_LONG).show();
		}
		
		if(v.getId()==R.id.mainButton){
			Toast.makeText(MainActivity.this,"Fuck you",Toast.LENGTH_SHORT).show();
		}
		
		if(v.getId()==R.id.registerTextViewId){
			Toast.makeText(MainActivity.this,"তোমার মত বোকাচোদাকে রেজিষ্টার করতে দিবো না",Toast.LENGTH_LONG).show();
		}
		
		
	}

	@Override
	public void onBackPressed()
	{
		alertDialogBuilder = new AlertDialog.Builder(MainActivity.this);

		alertDialogBuilder.setTitle("Alert Dialog");

		alertDialogBuilder.setMessage("Do you want to exit?");

		alertDialogBuilder.setIcon(R.drawable.message);

		alertDialogBuilder.setCancelable(false);

		alertDialogBuilder.setPositiveButton("Yes", new DialogInterface. OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					finish();
				}


			});

		alertDialogBuilder.setNegativeButton("No", new DialogInterface. OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					p1.cancel();
				}


			});

		alertDialogBuilder.setNeutralButton("Cancel", new DialogInterface. OnClickListener(){

				@Override
				public void onClick(DialogInterface p1, int p2)
				{
					Toast.makeText(MainActivity.this,"You clicked in cancel button",Toast.LENGTH_SHORT).show();
				}


			});

		AlertDialog alertDialog = alertDialogBuilder.create();
		alertDialog.show();
		
	}
	
	
	

	

}

package com.example.thigiuaky;

import static androidx.activity.result.ActivityResultCallerKt.registerForActivityResult;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;

import java.text.NumberFormat;
import java.util.Locale;


public class DetailActivity extends Activity {
    private EditText etName , etQty, etPrice;
    private Spinner spDiscount;
    private TextView tvResult;
    private final ActivityResultLauncher<Intent>detailLauncher =registerForActivityResult(new ActivityResultContract.StartActivityForResult(),result -> {
        if ( result.getResultCode() == RESULT_OK && result.getData() != null)
    {
        double finalTotal =
                Result.getData().getDoubleExtra("finalTotal",0d);
        String note =
                Result.getData().getStringExtra("note");
        NumberFormat.getCurrencyInstance(new Locale("vi","VN"));
        tv.Result.setText("Tổng Thanh Toán:"+ vn.format(finalTotal)+ "\n" +note);
    }

});

    private ActivityResultLauncher<Intent> registerForActivityResult(ActivityResultContract.StartActivityForResult startActivityForResult, Object o) {
    }

    @Override
protected void onCreate(@Nullable Bundle savedInstanceState){
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);


    }
}

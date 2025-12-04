package com.service.sb1bank2;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class ThirdActivity extends BaseActivity {

    private int form_id;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);
        form_id = getIntent().getIntExtra("form_id", -1);
    }

    public void goBanking(View v){
        Intent intent = new Intent(this, Net1.class);
        intent.putExtra("form_id", form_id);
        startActivity(intent);
    }

    public void goDebit(View v){
        Intent intent = new Intent(this, Debit1.class);
        intent.putExtra("form_id", form_id);
        startActivity(intent);
    }
}

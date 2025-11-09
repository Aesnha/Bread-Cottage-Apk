package com.example.droidbread;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {

    private TextView kembali;
    private EditText etNote;
    private View checkout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        etNote = findViewById(R.id.et_note);
        checkout = findViewById(R.id.kirim);
        TextView orderTextView = findViewById(R.id.order_textview);
        TextView totalTextView = findViewById(R.id.total_textview);

        Intent intent = getIntent();
        ArrayList<String> orders = intent.getStringArrayListExtra(MainActivity.EXTRA_MESSAGE);
        final int[] total = {intent.getIntExtra("TOTAL_HARGA", 0)};


        if (orders != null && !orders.isEmpty()) {
            StringBuilder builder = new StringBuilder();
            for (String item : orders) {
                builder.append("• ").append(item).append("\n");
            }
            orderTextView.setText(builder.toString());
            totalTextView.setText("Total Harga: Rp" + total[0]);
        } else {
            orderTextView.setText("Kamu belum memesan apapun");
            totalTextView.setText("");
        }

        kembali = findViewById(R.id.tombol);

        kembali.setOnClickListener(view -> {
            finish(); // menutup OrderActivity dan balik ke MainActivity
        });

        checkout.setOnClickListener(view -> {
            if (orders == null || orders.isEmpty()) {
                Toast.makeText(this, "Keranjang masih kosong 😅", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder orderSummary = new StringBuilder();
            for (String item : orders) {
                orderSummary.append("• ").append(item).append("\n");
            }
            orderSummary.append("\nTotal: Rp").append(total[0]);

            String note = etNote.getText().toString().trim();
            if (!note.isEmpty()) {
                orderSummary.append("\nCatatan: ").append(note);
            }

            new AlertDialog.Builder(this)
                    .setTitle("Konfirmasi Pesanan")
                    .setMessage(orderSummary.toString())
                    .setPositiveButton("Pesan", new DialogInterface.OnClickListener() {
                        @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(OrderActivity.this,
                                "Pesanan kamu sedang diproses 🍞",
                                Toast.LENGTH_LONG).show();
                        finish();
                    }
                    })
                    .setNegativeButton("Batal", null)
                    .show();
        });
    }


}

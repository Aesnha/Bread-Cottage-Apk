package com.example.droidbread;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.droidbread.databinding.ActivityMainBinding;

import java.nio.Buffer;
import java.util.ArrayList;


public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_MESSAGE = "com.example.android.droidbread.extra.MESSAGE";
    private  ArrayList<String> orderList = new ArrayList<>();
    private int totalHarga = 0;
    private AppBarConfiguration appBarConfiguration;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("");
        }

        androidx.navigation.fragment.NavHostFragment navHostFragment =(androidx.navigation.fragment.NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment_content_main);
        this.navController = navHostFragment.getNavController();


        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, OrderActivity.class);
                intent.putExtra(EXTRA_MESSAGE, orderList);
                intent.putExtra("TOTAL_HARGA", totalHarga);
                startActivity(intent);
            }
        });
        }

    private Buffer ordersList;
    private final ActivityResultLauncher<Intent> orderLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            // reset daftar pesanan & total harga
                            ordersList.clear();
                            totalHarga = 0;
                            Toast.makeText(this, "Keranjang telah dikosongkan 🧺", Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onSupportNavigateUp() {
        if (navController == null) {
            return super.onSupportNavigateUp();
        }
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }

    public void displayToast(String message) {
        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
}


    public void Roti_panjang_order_message(View view) {
        displayToast(getString(R.string.Roti_panjang_order_message));
        totalHarga += 10000;
        orderList.add(getString(R.string.cart_panjang));
    }
    public void Roti_tawar_order_message(View view) {
        displayToast(getString(R.string.Roti_tawar_order_message));
        totalHarga += 15000;
        orderList.add(getString(R.string.cart_tawar));
    }

    public void Roti_isi_order_message(View view) {
        displayToast(getString(R.string.Roti_isi_order_message));
        totalHarga += 20000;
        orderList.add(getString(R.string.cart_isi));
    }

}

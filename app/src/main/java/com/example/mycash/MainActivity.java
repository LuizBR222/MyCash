package com.example.mycash;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private TextView tvBalance, tvIncome, tvExpense;
    private RecyclerView recyclerView;
    private TransactionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        tvBalance = findViewById(R.id.tvBalance);
        tvIncome = findViewById(R.id.tvIncome);
        tvExpense = findViewById(R.id.tvExpense);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        updateSummary();
        loadTransactions();

        findViewById(R.id.fabAdd).setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddTransactionActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateSummary();
        loadTransactions();
    }

    private void updateSummary() {
        double income = db.getTotalIncome();
        double expense = db.getTotalExpense();
        double balance = income - expense;

        tvIncome.setText(String.format("R$ %.2f", income));
        tvExpense.setText(String.format("R$ %.2f", expense));
        tvBalance.setText(String.format("R$ %.2f", balance));
    }

    private void loadTransactions() {
        List<Transaction> transactions = db.getAllTransactions();
        adapter = new TransactionAdapter(transactions, this);
        recyclerView.setAdapter(adapter);
    }
}
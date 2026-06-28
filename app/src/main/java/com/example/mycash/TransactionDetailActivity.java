package com.example.mycash;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class TransactionDetailActivity extends AppCompatActivity {
    private DatabaseHelper db;
    private Transaction transaction;
    private int transactionId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_detail);

        db = new DatabaseHelper(this);
        transactionId = getIntent().getIntExtra("transaction_id", -1);

        if (transactionId == -1) {
            Toast.makeText(this, "Transação não encontrada", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadTransactionData();
        setupButtons();
    }

    private void loadTransactionData() {

        List<Transaction> transactions = db.getAllTransactions();
        for (Transaction t : transactions) {
            if (t.getId() == transactionId) {
                transaction = t;
                break;
            }
        }

        if (transaction == null) {
            Toast.makeText(this, "Transação não encontrada", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        TextView tvDescription = findViewById(R.id.tvDetailDescription);
        TextView tvAmount = findViewById(R.id.tvDetailAmount);
        TextView tvType = findViewById(R.id.tvDetailType);
        TextView tvDate = findViewById(R.id.tvDetailDate);

        tvDescription.setText(transaction.getDescription());
        tvDate.setText(transaction.getDate());

        if (transaction.getType().equals("income")) {
            tvType.setText("Receita");
            tvAmount.setText(String.format("+ R$ %.2f", transaction.getAmount()));
            tvAmount.setTextColor(getResources().getColor(R.color.green));
        } else {
            tvType.setText("Despesa");
            tvAmount.setText(String.format("- R$ %.2f", transaction.getAmount()));
            tvAmount.setTextColor(getResources().getColor(R.color.red));
        }
    }

    private void setupButtons() {
        Button btnDelete = findViewById(R.id.btnDelete);
        btnDelete.setOnClickListener(v -> {
            db.deleteTransaction(transactionId);
            Toast.makeText(this, "Transação removida", Toast.LENGTH_SHORT).show();
            finish();
        });

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
    }
}
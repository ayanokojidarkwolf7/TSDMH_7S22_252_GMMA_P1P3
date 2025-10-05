package mx.edu.tesoem.isc.tsdmh_7s22_252_gmma_p1p3;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

public class PrincipalActivity extends AppCompatActivity {

    Spinner spinnerOps;
    Button btnIr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        spinnerOps = findViewById(R.id.spinnerOps);
        btnIr = findViewById(R.id.btnIr);

        String[] operaciones = {"Suma", "Resta", "Multiplicación", "División"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, operaciones);
        spinnerOps.setAdapter(adapter);

        btnIr.setOnClickListener(v -> {
            String op = spinnerOps.getSelectedItem().toString();
            Intent intent = new Intent(PrincipalActivity.this, SegundoActivity.class);
            intent.putExtra("operacion", op);
            startActivity(intent);
        });
    }
}

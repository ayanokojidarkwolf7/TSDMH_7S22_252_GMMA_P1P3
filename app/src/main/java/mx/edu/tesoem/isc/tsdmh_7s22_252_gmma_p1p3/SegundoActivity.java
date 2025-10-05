package mx.edu.tesoem.isc.tsdmh_7s22_252_gmma_p1p3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class SegundoActivity extends AppCompatActivity {

    EditText num1, num2;
    TextView textOperacion, textResultado;
    Button btnCalcular;
    String operacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segundo);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        textOperacion = findViewById(R.id.textOperacion);
        textResultado = findViewById(R.id.textResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        operacion = getIntent().getStringExtra("operacion");
        textOperacion.setText("Operación seleccionada: " + operacion);

        btnCalcular.setOnClickListener(v -> calcular());
    }

    private void calcular() {
        try {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num2.getText().toString());
            double r = 0;

            switch (operacion) {
                case "Suma": r = a + b; break;
                case "Resta": r = a - b; break;
                case "Multiplicación": r = a * b; break;
                case "División":
                    if (b == 0) {
                        textResultado.setText("Error: División entre 0");
                        return;
                    }
                    r = a / b; break;
            }
            textResultado.setText("Resultado: " + r);
        } catch (Exception e) {
            textResultado.setText("Datos inválidos");
        }
    }
}

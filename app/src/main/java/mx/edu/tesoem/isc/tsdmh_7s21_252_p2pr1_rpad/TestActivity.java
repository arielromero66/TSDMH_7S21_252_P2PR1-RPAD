package mx.edu.tesoem.isc.tsdmh_7s21_252_p2pr1_rpad;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TestActivity extends AppCompatActivity {
    RadioButton  rbtnpreg1r3, rbtnpreg2r3, rbtnpreg3r2, rbtnpreg4r2, rbtnpreg5r2, rbtnpreg6r3, rbtnpreg7r1, rbtnpreg8r1, rbtnpreg9r2, rbtnpreg10r2, rbtnpreg11r1, rbtnpreg12r2, rbtnpreg13r1, rbtnpreg14r3, rbtnpreg15r1;
    RadioButton rbtnpreg16r2, rbtnpreg17r3,rbtnpreg18r1, rbtnpreg19r3, rbtnpreg20r2;

    Button button;
    TextView text2;
    int totalPreguntas = 20;

    int porce = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rbtnpreg1r3 = findViewById(R.id.rbtnpreg1r3);
        rbtnpreg2r3 = findViewById(R.id.rbtnpreg2r3);
        rbtnpreg3r2 = findViewById(R.id.rbtnpreg3r2);
        rbtnpreg4r2 = findViewById(R.id.rbtnpreg4r2);
        rbtnpreg5r2 = findViewById(R.id.rbtnpreg5r2);
        rbtnpreg6r3 = findViewById(R.id.rbtnpreg6r3);
        rbtnpreg7r1 = findViewById(R.id.rbtnpreg7r1);
        rbtnpreg8r1 = findViewById(R.id.rbtnpreg8r1);
        rbtnpreg9r2 = findViewById(R.id.rbtnpreg9r2);
        rbtnpreg10r2 = findViewById(R.id.rbtnpreg10r2);
        rbtnpreg11r1 = findViewById(R.id.rbtnpreg11r1);
        rbtnpreg12r2 = findViewById(R.id.rbtnpreg12r2);
        rbtnpreg13r1 = findViewById(R.id.rbtnpreg13r1);
        rbtnpreg14r3 = findViewById(R.id.rbtnpreg14r3);
        rbtnpreg15r1 = findViewById(R.id.rbtnpreg15r1);
        rbtnpreg16r2 = findViewById(R.id.rbtnpreg16r2);
        rbtnpreg17r3 = findViewById(R.id.rbtnpreg17r3);
        rbtnpreg18r1 = findViewById(R.id.rbtnpreg18r1);
        rbtnpreg19r3 = findViewById(R.id.rbtnpreg19r3);
        rbtnpreg20r2 = findViewById(R.id.rbtnpreg20r2);


        button = findViewById(R.id.button);

        text2 = findViewById(R.id.text2);



        rbtnpreg1r3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg1r3.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg2r3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg2r3.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg3r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg3r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg4r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg4r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg5r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg5r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg6r3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg6r3.isChecked()) {
                    porce += 1;
                }
            }
        });


        rbtnpreg7r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg7r1.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg8r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg8r1.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg9r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg9r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg10r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg10r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg11r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg11r1.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg12r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg12r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg13r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg13r1.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg14r3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg14r3.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg15r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg15r1.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg16r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg16r2.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg17r3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg17r3.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg18r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg18r1.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg19r3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg19r3.isChecked()) {
                    porce += 1;
                }
            }
        });

        rbtnpreg20r2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (rbtnpreg20r2.isChecked()) {
                    porce += 1;
                }
            }
        });



        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int porcentaje = (porce * 100) / totalPreguntas;

                text2.setText("Tu porcentaje es: " + porcentaje + "%");
                button.setEnabled(false);
                Toast.makeText(TestActivity.this, "Test completado ", Toast.LENGTH_SHORT).show();
            }
        });



    }
}
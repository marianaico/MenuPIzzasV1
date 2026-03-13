package fesa.mariana.menudominos;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageButton pizza, especialidades, entradas, pollo, postres, bebidas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pizza = findViewById(R.id.btnPizza);
        especialidades = findViewById(R.id.btnEspecialidades);
        entradas = findViewById(R.id.btnEntradas);
        pollo = findViewById(R.id.btnPollo);
        postres = findViewById(R.id.btnPostres);
        bebidas = findViewById(R.id.btnBebidas);

        pizza.setOnClickListener(v ->
                Toast.makeText(this,"Pizza",Toast.LENGTH_SHORT).show());

        especialidades.setOnClickListener(v ->
                Toast.makeText(this,"Especialidades",Toast.LENGTH_SHORT).show());

        entradas.setOnClickListener(v ->
                Toast.makeText(this,"Entradas",Toast.LENGTH_SHORT).show());

        pollo.setOnClickListener(v ->
                Toast.makeText(this,"Pollo",Toast.LENGTH_SHORT).show());

        postres.setOnClickListener(v ->
                Toast.makeText(this,"Postres",Toast.LENGTH_SHORT).show());

        bebidas.setOnClickListener(v ->
                Toast.makeText(this,"Bebidas",Toast.LENGTH_SHORT).show());
    }
}
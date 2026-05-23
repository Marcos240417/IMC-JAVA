package com.example.avajavaimc;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // Componentes da interface
    EditText editNome;
    EditText editPeso;
    EditText editAltura;

    Button btnCalcular;

    TextView txtResultado;

    // ==================================================
    // ARRAYLIST
    // ==================================================
    // Em Kotlin seria:
    // mutableListOf<Pessoa>()
    //
    // Responsável por armazenar pessoas.
    // ==================================================

    ArrayList<Pessoa> pessoas = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        // Ligando componentes da tela
        editNome = findViewById(R.id.editNome);

        editPeso = findViewById(R.id.editPeso);

        editAltura = findViewById(R.id.editAltura);

        btnCalcular = findViewById(R.id.btnCalcular);

        txtResultado = findViewById(R.id.txtResultado);


        // Clique do botão
        btnCalcular.setOnClickListener(v -> {

            try {

                // Pegando valores digitados
                String nome =
                        editNome.getText().toString();

                double peso =
                        Double.parseDouble(
                                editPeso.getText().toString()
                        );

                double altura =
                        Double.parseDouble(
                                editAltura.getText().toString()
                        );

                // Tratamento de exceção
                if (peso <= 0 || altura <= 0) {

                    throw new ValorInvalidoException(
                            "Peso e altura devem ser maiores que zero."
                    );
                }

                // Criando objeto Pessoa
                Pessoa pessoa = new Pessoa(
                        nome,
                        peso,
                        altura
                );

                // Adicionando no ArrayList
                pessoas.add(pessoa);

                // Criando calculadora
                CalculadoraIMC calculadora =
                        new CalculadoraIMC(pessoa);

                // Resultado
                String resultado =
                        "Nome: " + pessoa.getNome()
                                + "\nIMC: "
                                + String.format(
                                "%.2f",
                                calculadora.calcularIMC()
                        )
                                + "\nClassificação: "
                                + calculadora.classificarIMC();

                // Exibindo resultado
                txtResultado.setText(resultado);

            } catch (ValorInvalidoException e) {

                txtResultado.setText(
                        e.getMessage()
                );

            } catch (Exception e) {

                txtResultado.setText(
                        "Preencha todos os campos corretamente."
                );
            }
        });
    }
}
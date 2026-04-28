package br.edu.ifsuldeminas.mch.calc;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import de.congrace.exp4j.Calculable;
import de.congrace.exp4j.ExpressionBuilder;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "ifsuldeminas.mch.calc";
    private Button buttonZero, buttonUm, buttonDois, buttonTres, buttonQuatro, 
                   buttonCinco, buttonSeis, buttonSete, buttonOito, buttonNove;
    private Button buttonVirgula, buttonSoma, buttonSubtracao, buttonMultiplicacao, 
                   buttonDivisao, buttonPorcento, buttonIgual, buttonDelete, buttonReset;
    private TextView textViewResultado;
    private TextView textViewUltimaExpressao;
    
    private String currentExpression = "";
    private String lastResult = "";
    private boolean justCalculated = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewResultado = findViewById(R.id.textViewResultadoID);
        textViewUltimaExpressao = findViewById(R.id.textViewUltimaExpressaoID);

        buttonZero = findViewById(R.id.buttonZeroID);
        buttonUm = findViewById(R.id.buttonUmID);
        buttonDois = findViewById(R.id.buttonDoisID);
        buttonTres = findViewById(R.id.buttonTresID);
        buttonQuatro = findViewById(R.id.buttonQuatroID);
        buttonCinco = findViewById(R.id.buttonCincoID);
        buttonSeis = findViewById(R.id.buttonSeisID);
        buttonSete = findViewById(R.id.buttonSeteID);
        buttonOito = findViewById(R.id.buttonOitoID);
        buttonNove = findViewById(R.id.buttonNoveID);
        
        buttonVirgula = findViewById(R.id.buttonVirgulaID);
        buttonSoma = findViewById(R.id.buttonSomaID);
        buttonSubtracao = findViewById(R.id.buttonSubtracaoID);
        buttonMultiplicacao = findViewById(R.id.buttonMultiplicacaoID);
        buttonDivisao = findViewById(R.id.buttonDivisaoID);
        buttonPorcento = findViewById(R.id.buttonPorcentoID);
        
        buttonIgual = findViewById(R.id.buttonIgualID);
        buttonDelete = findViewById(R.id.buttonDeleteID);
        buttonReset = findViewById(R.id.buttonResetID);

        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Button b = (Button) view;
                String text = b.getText().toString();
                if (justCalculated) {
                    currentExpression = "";
                    justCalculated = false;
                }
                currentExpression += text;
                textViewResultado.setText(currentExpression);
            }
        };

        buttonZero.setOnClickListener(numberClickListener);
        buttonUm.setOnClickListener(numberClickListener);
        buttonDois.setOnClickListener(numberClickListener);
        buttonTres.setOnClickListener(numberClickListener);
        buttonQuatro.setOnClickListener(numberClickListener);
        buttonCinco.setOnClickListener(numberClickListener);
        buttonSeis.setOnClickListener(numberClickListener);
        buttonSete.setOnClickListener(numberClickListener);
        buttonOito.setOnClickListener(numberClickListener);
        buttonNove.setOnClickListener(numberClickListener);
        buttonVirgula.setOnClickListener(numberClickListener);
        buttonPorcento.setOnClickListener(numberClickListener);

        View.OnClickListener operatorClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Button b = (Button) view;
                String op = b.getText().toString();
                if (justCalculated) {
                    currentExpression = lastResult.equals("Erro") ? "" : lastResult;
                    justCalculated = false;
                }
                currentExpression += op;
                textViewResultado.setText(currentExpression);
            }
        };

        buttonSoma.setOnClickListener(operatorClickListener);
        buttonSubtracao.setOnClickListener(operatorClickListener);
        buttonMultiplicacao.setOnClickListener(operatorClickListener);
        buttonDivisao.setOnClickListener(operatorClickListener);

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (justCalculated) {
                    currentExpression = lastResult.equals("Erro") ? "" : lastResult;
                    justCalculated = false;
                }
                if (!currentExpression.isEmpty()) {
                    currentExpression = currentExpression.substring(0, currentExpression.length() - 1);
                    if (currentExpression.isEmpty()) {
                        textViewResultado.setText("0");
                    } else {
                        textViewResultado.setText(currentExpression);
                    }
                }
            }
        });

        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentExpression = "";
                lastResult = "";
                textViewResultado.setText("0");
                textViewUltimaExpressao.setText("");
                justCalculated = false;
            }
        });

        buttonIgual.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentExpression.isEmpty()) return;
                
                Calculable avaliadorExpressao = null;
                try {
                    String exp = currentExpression;
                    exp = exp.replace("÷", "/");
                    exp = exp.replace(",", ".");
                    exp = exp.replace("%", "/100.0");
                    
                    avaliadorExpressao = new ExpressionBuilder(exp).build();
                    Double resultado = avaliadorExpressao.calculate();

                    textViewUltimaExpressao.setText(currentExpression);
                    
                    String resStr = resultado.toString();
                    if (resStr.endsWith(".0")) {
                        resStr = resStr.substring(0, resStr.length() - 2);
                    } else {
                       resStr = resStr.replace(".", ",");
                    }
                    
                    textViewResultado.setText(resStr);
                    lastResult = resStr;
                    justCalculated = true;
                } catch (Exception e) {
                    Log.d(TAG, "Erro: " + e.getMessage());
                    textViewUltimaExpressao.setText(currentExpression);
                    textViewResultado.setText("Erro");
                    lastResult = "Erro";
                    justCalculated = true;
                }
            }
        });
    }
}
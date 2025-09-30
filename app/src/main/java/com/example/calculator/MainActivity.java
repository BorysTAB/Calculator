package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{
    TextView textView;
    double wynik;
    double firstNumber = 0;
    double secondNumber = 0;
    String znak = "";
    boolean nowaLiczba = false;
    int[] buttonIds = {
            R.id.buttonAddition, R.id.buttonClear, R.id.buttonDivide, R.id.buttonMultiply,
            R.id.buttonSubtraction,  R.id.buttonSeven, R.id.buttonEight, R.id.buttonNine,
            R.id.buttonFour, R.id.buttonFive, R.id.buttonSix, R.id.buttonOne,
            R.id.buttonTwo, R.id.buttonThree, R.id.buttonZero, R.id.buttonEquals
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.pole);
        for (int id : buttonIds) {
            Button b = findViewById(id);
            if (b != null) {
                b.setOnClickListener(this);
            }
        }
    }
    public void onClick(View v) {
        int id = v.getId();

        //Klikniecie przycisku C
        if (id == R.id.buttonClear) {
            textView.setText("");
            firstNumber = 0;
            znak = "";
        }
        //Klikniecie przycisków 0-9
        else if (id == R.id.buttonOne) {
            textView.append("1");
        }
        else if (id == R.id.buttonTwo) {
            textView.append("2");
        }
        else if (id == R.id.buttonThree) {
            textView.append("3");
        }
        else if (id == R.id.buttonFour) {
            textView.append("4");
        }
        else if (id == R.id.buttonFive) {
            textView.append("5");
        }
        else if (id == R.id.buttonSix) {
            textView.append("6");
        }
        else if (id == R.id.buttonSeven) {
            textView.append("7");
        }
        else if (id == R.id.buttonEight) {
            textView.append("8");
        }
        else if (id == R.id.buttonNine) {
            textView.append("9");
        }
        else if (id == R.id.buttonZero) {
            textView.append("0");
        }
        //Klikniecie przycisku +, -, x, /
        else if(id == R.id.buttonAddition || id == R.id.buttonSubtraction || id == R.id.buttonMultiply
                || id == R.id.buttonDivide) {
            firstNumber = Integer.parseInt(textView.getText().toString());

            if (id == R.id.buttonAddition) { znak = "+"; }
            else if (id == R.id.buttonSubtraction) { znak = "-";}
            else if (id == R.id.buttonMultiply) { znak = "*"; }
            else if (id == R.id.buttonDivide) { znak = "/"; }

            textView.setText("");
        }
        //Klikniecie przycisku równania
        else if(id == R.id.buttonEquals) {
            secondNumber = Integer.parseInt(textView.getText().toString());
            if (znak == "+") {
                wynik = firstNumber + secondNumber;
            }
            else if (znak == "-") {
                wynik = firstNumber - secondNumber;
            }
            else if (znak == "/") {
                wynik = firstNumber / secondNumber;
            }
            else if (znak == "*") {
                wynik = firstNumber * secondNumber;
            }
            textView.setText(String.valueOf(wynik));
        }
    }


}
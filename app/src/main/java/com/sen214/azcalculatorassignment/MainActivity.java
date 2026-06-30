package com.sen214.azcalculatorassignment;
/* Mini Scientific calculator application
*Developed by Akintola Azeez Abimbola. CSC/2025/454
* Developed using Java and android
 */
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    TextView tvResult;
    String currentInput = "";
    double firstNumber = 0;
    String operator = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        //Displays the calculator output on the screen
            tvResult =
            findViewById(R.id.tvResult);
            //Declaring all my number variables
            Button btn0 =
                findViewById(R.id.btn0);
            Button btn1 =
                findViewById(R.id.btn1);
            Button btn2 =
                findViewById(R.id.btn2);
            Button btn3 =
                findViewById(R.id.btn3);
            Button btn4 =
                findViewById(R.id.btn4);
            Button btn5 =
                findViewById(R.id.btn5);
            Button btn6 =
                findViewById(R.id.btn6);
            Button btn7 =
                findViewById(R.id.btn7);
            Button btn8 =
                findViewById(R.id.btn8);
            Button btn9 =
                findViewById(R.id.btn9);
            //Declaring  Clear, backspace and scientific operations
            Button btnClear =
                    findViewById(R.id.btnClear);
            Button btnBackspace =
                    findViewById(R.id.btnBackspace);
            Button btnAdd =
                    findViewById(R.id.btnAdd);
            Button btnSubtract =
                findViewById(R.id.btnSubtract);
            Button btnMultiply =
                    findViewById(R.id.btnMultiply);
            Button btnDivide =
                    findViewById(R.id.btnDivide);
            Button btnEqual =
                    findViewById(R.id.btnEqual);
            Button btnDot =
                    findViewById(R.id.btnDot);
            Button btnSqrt =
                    findViewById(R.id.btnSqrt);
            Button btnSquare =
                    findViewById(R.id.btnSquare);
            Button btnSin =
                    findViewById(R.id.btnSin);
            Button btnCos =
                    findViewById(R.id.btnCos);
            Button btnTan =
                    findViewById(R.id.btnTan);
            Button btnLog =
                    findViewById(R.id.btnLog);
            Button btnPi =
                    findViewById(R.id.btnPi);
            Button btnPercent =
                findViewById(R.id.btnPercent);
//Setting up click listener for all my numbers
            btn7.setOnClickListener(v -> {
            currentInput += "7";
            tvResult.setText(currentInput); });
            btn8.setOnClickListener(v -> {
            currentInput += "8";
            tvResult.setText(currentInput); });
            btn9.setOnClickListener(v -> {
            currentInput += "9";
            tvResult.setText(currentInput); });
            btn0.setOnClickListener(v -> {
            currentInput += "0";
            tvResult.setText(currentInput); });
            btn1.setOnClickListener(v -> {
            currentInput += "1";
            tvResult.setText(currentInput); });
            btn2.setOnClickListener(v -> {
            currentInput += "2";
            tvResult.setText(currentInput); });
            btn3.setOnClickListener(v -> {
            currentInput += "3";
            tvResult.setText(currentInput); });
            btn4.setOnClickListener(v -> {
            currentInput += "4";
            tvResult.setText(currentInput); });
            btn5.setOnClickListener(v -> {
            currentInput += "5";
            tvResult.setText(currentInput); });
            btn6.setOnClickListener(v -> {
            currentInput += "6";
            tvResult.setText(currentInput); });
            //setting up click listener for DEL, clear and my scientific operations
            btnClear.setOnClickListener(v -> {
                        currentInput = "";
                        firstNumber = 0;
                        operator = "";
                        tvResult.setText("0");});
            btnBackspace.setOnClickListener(v -> {
                if (!currentInput.isEmpty()){
                    currentInput = currentInput.substring(0,currentInput.length() - 1);
                    if (currentInput.isEmpty()) {
                        tvResult.setText("0");
                    } else {
                        tvResult.setText(currentInput);
                    }
                }
            });
            btnAdd.setOnClickListener(v -> {
                if (!currentInput.isEmpty()) {
                    firstNumber =
                            Double.parseDouble(currentInput);
                    operator = "+";
                    currentInput = "";
                }
            });
        btnSubtract.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber =
                        Double.parseDouble(currentInput);
                operator = "-";
                currentInput = "";
            }
        });
        btnMultiply.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber =
                        Double.parseDouble(currentInput);
                operator = "*";
                currentInput = "";
            }
        });
        btnDivide.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                firstNumber =
                        Double.parseDouble(currentInput);
                operator = "/";
                currentInput = "";
            }
        });
        btnEqual.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {

                double secondNumber = Double.parseDouble(currentInput);
                double answer = 0;

                switch (operator) {
                    case "+":
                        answer = firstNumber + secondNumber;
                        break;

                    case "-":
                        answer = firstNumber - secondNumber;
                        break;

                    case "*":
                        answer = firstNumber * secondNumber;
                        break;

                    case "/":
                        if (secondNumber != 0) {
                            answer = firstNumber / secondNumber;
                        } else {
                            tvResult.setText("Cannot divide by zero");
                            return;
                        }
                        break;
                }

                if (answer == (long) answer) {
                    currentInput =
                            String.valueOf((long) answer);
                } else { currentInput =
                        String.valueOf(answer);}
                        tvResult.setText(currentInput);
            }
        });
        btnDot.setOnClickListener(v -> {
            if (!currentInput.contains(".")) {

                if (currentInput.isEmpty()) {
                    currentInput = "0.";
                } else {
                    currentInput += ".";
                }

                tvResult.setText(currentInput);
            }
        });
        btnSqrt.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = Math.sqrt(number);

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        btnSquare.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = number * number;

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        btnSin.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = Math.sin(Math.toRadians(number));

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        btnCos.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = Math.cos(Math.toRadians(number));

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        btnTan.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = Math.tan(Math.toRadians(number));

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        btnLog.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = Math.log10(number);

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        btnPi.setOnClickListener(v -> {
            double answer = Math.PI;

            currentInput = String.format("%.6f", answer)
                    .replaceAll("0+$", "")
                    .replaceAll("\\.$", "");

            tvResult.setText(currentInput);
        });
        btnPercent.setOnClickListener(v -> {
            if (!currentInput.isEmpty()) {
                double number = Double.parseDouble(currentInput);
                double answer = number / 100;

                if (answer == (long) answer) {
                    currentInput = String.valueOf((long) answer);
                } else {
                    currentInput = String.format("%.6f", answer)
                            .replaceAll("0+$", "")
                            .replaceAll("\\.$", "");
                }

                tvResult.setText(currentInput);
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
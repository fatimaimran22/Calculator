package com.example.myfirstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView ED01;
    Button BTN_seven;   //7
    Button BTN_eight;   //8
    Button BTN_nine;   //9
    Button BTN_four;   //4
    Button BTN_five;   //5
    Button BTN_six;   //6
    Button BTN_one;   //1
    Button BTN_two;   //2
    Button BTN_three;   //3
    Button BTN_zero;   //0
    Button BTN_divide;   //÷
    Button BTN_mul;   //X
    Button BTN_sub;   //-
    Button BTN_add;   //+
    Button BTN_equal;   //=
    ImageButton BTN_clear;
    Button BTN_CE;
    Button BTN_C;
    Button BTN_dot;
    Button BTN_1overx;
    Button BTN_x2;
    Button BTN_sqrtx;
    Button BTN_percent;
    String num1;
    int flag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ED01 = findViewById(R.id.et01);
        BTN_seven = findViewById(R.id.btn15);
        BTN_eight = findViewById(R.id.btn16);
        BTN_nine = findViewById(R.id.btn17);
        BTN_four = findViewById(R.id.btn19);
        BTN_five = findViewById(R.id.btn20);
        BTN_six = findViewById(R.id.btn21);
        BTN_one = findViewById(R.id.btn23);
        BTN_two = findViewById(R.id.btn24);
        BTN_three = findViewById(R.id.btn25);
        BTN_zero = findViewById(R.id.btn28);
        BTN_divide = findViewById(R.id.btn14);
        BTN_mul = findViewById(R.id.btn18);
        BTN_sub = findViewById(R.id.btn22);
        BTN_add = findViewById(R.id.btn26);
        BTN_equal = findViewById(R.id.btn30);
        BTN_clear=findViewById(R.id.btn10);
        BTN_CE=findViewById(R.id.btn08);
        BTN_C=findViewById(R.id.btn09);
        BTN_dot=findViewById(R.id.btn29);
        BTN_1overx=findViewById(R.id.btn11);
        BTN_x2=findViewById(R.id.btn12);
        BTN_sqrtx=findViewById(R.id.btn13);
        BTN_percent=findViewById(R.id.btn07);

        BTN_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data=ED01.getText().toString();
                data+="1";
                ED01.setText(data);

            }
        });

        BTN_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "2";
                ED01.setText(data);

            }
        });

        BTN_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "3";
                ED01.setText(data);
            }
        });

        BTN_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "4";
                ED01.setText(data);
            }
        });

        BTN_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "5";
                ED01.setText(data);
            }
        });

        BTN_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "6";
                ED01.setText(data);
            }
        });

        BTN_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "7";
                ED01.setText(data);
            }
        });

        BTN_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "8";
                ED01.setText(data);
            }
        });

        BTN_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "9";
                ED01.setText(data);
            }
        });

        BTN_zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += "0";
                ED01.setText(data);
            }
        });

        BTN_dot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                data += ".";
                ED01.setText(data);
            }
        });

        BTN_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = ED01.getText().toString();
                ED01.setText("");
                flag=1;
            }
        });

        BTN_sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = ED01.getText().toString();
                ED01.setText("");
                flag=2;
            }
        });

        BTN_mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = ED01.getText().toString();
                ED01.setText("");
                flag=3;
            }
        });

        BTN_divide.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num1 = ED01.getText().toString();
                ED01.setText("");
                flag=4;
            }
        });


        BTN_equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String num2 = ED01.getText().toString();
                if(flag==1){
                    float num3=Float.parseFloat(num1)+Float.parseFloat(num2);
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    } else {
                        ED01.setText(String.valueOf(num3));
                    }
                    num1="";
                    flag=0;
                }
                else if(flag==2){
                    float num3=Float.parseFloat(num1)-Float.parseFloat(num2);
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    } else {
                        ED01.setText(String.valueOf(num3));
                    }
                    num1="";
                    flag=0;
                }
                else if (flag==3) {
                    float num3=Float.parseFloat(num1)*Float.parseFloat(num2);
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    } else {
                        ED01.setText(String.valueOf(num3));
                    }
                    num1="";
                    flag=0;
                }
                else if(flag==4){
                    float num3=Float.parseFloat(num1)/Float.parseFloat(num2);
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    } else {
                        ED01.setText(String.valueOf(num3));
                    }
                    num1="";
                    flag=0;
                }
                else{

                }
            }
        });

        BTN_1overx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                  String data = ED01.getText().toString();
                  if(!data.isEmpty()) {
                      float num3 = 1 / Float.parseFloat(data);
                      if (num3 == (int) num3) {
                          ED01.setText(String.valueOf((int) num3));
                      } else {
                          ED01.setText(String.valueOf(num3));
                      }
                  }
            }
        });

        BTN_x2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                if(!data.isEmpty()){
                    float num3 = Float.parseFloat(data) * Float.parseFloat(data);
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    }
                    else {
                        ED01.setText(String.valueOf(num3));
                    }
                }
            }
        });

        BTN_sqrtx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                if(!data.isEmpty()){
                    float num3 = (float) Math.sqrt(Float.parseFloat(data));
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    }
                    else {
                        ED01.setText(String.valueOf(num3));
                    }
                }
            }
        });

        BTN_percent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                if(!data.isEmpty()) {
                    float num3 = Float.parseFloat(data) / 100;
                    if (num3 == (int) num3) {
                        ED01.setText(String.valueOf((int) num3));
                    } else {
                        ED01.setText(String.valueOf(num3));
                    }
                }
            }
        });

        BTN_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                if(!data.isEmpty()){
                    data=data.substring(0,data.length()-1);
                    ED01.setText(data);
                }

            }
        });

        BTN_CE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                if(!data.isEmpty()){
                    ED01.setText("");
                }

            }
        });

        BTN_C.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String data = ED01.getText().toString();
                if(!data.isEmpty()){
                    ED01.setText("");
                }
            }
        });

    }
}
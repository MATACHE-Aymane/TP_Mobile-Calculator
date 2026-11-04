package com.ensa.calculator;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;


public class MainActivity extends AppCompatActivity {
    boolean newNumber =  false;
    double secondNumber;
    String LastOperator="";
    double firstNumber;
    String operator="";
    TextView minDisplay;
    EditText display;
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        drawerLayout = findViewById(R.id.drawer_layout);
        ViewCompat.setOnApplyWindowInsetsListener(drawerLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        minDisplay = findViewById(R.id.minDisplay);
        display = findViewById(R.id.display);
        navigationView=findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                int id = menuItem.getItemId();

                if (id==R.id.standard){
                    Toast.makeText(MainActivity.this, "Standard Calculatrice", Toast.LENGTH_SHORT).show();
                } else if(id==R.id.scientifique){
                    Toast.makeText(MainActivity.this, "Scientifique Calculatrice", Toast.LENGTH_SHORT).show();
                } else if(id==R.id.Volume) {
                    Toast.makeText(MainActivity.this, "Volume", Toast.LENGTH_SHORT).show();
                } else if(id==R.id.temperature) {
                    Toast.makeText(MainActivity.this, "Température", Toast.LENGTH_SHORT).show();
                } else if(id==R.id.Weight) {
                    Toast.makeText(MainActivity.this, "Weight", Toast.LENGTH_SHORT).show();
                }
                drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
        ImageButton btn_open=findViewById(R.id.btn_open);
        btn_open.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });
    }

    //add number in EditText
    public void addToDisplay(View view){
        String number=((Button)view).getText().toString();
        if (display.getText().toString().equals("Error")){
            display.setText(number);
            newNumber=false;
            operator="";
            firstNumber=0;
            secondNumber=0;
            LastOperator="";
            minDisplay.setText("");
            return;
        }
        if(newNumber&&operator.isEmpty()){
            LastOperator="";
        }
        if(display.getText().toString().equals("0")||newNumber){
            display.setText(number);
            newNumber=false;}
        else
            display.setText(display.getText().toString() + number);
    }

    //delete one number
    public void deleteDisplay(View view){
        String Text= display.getText().toString();
        String minText= minDisplay.getText().toString();
        if (Text.equals("Error")){
            clearDisplay(view);
            return;
        }
        if (minText.contains("=")){
            minDisplay.setText("");
            return;
        }
        if(!Text.isEmpty()){
            Text=Text.substring(0,Text.length()-1);
            if(Text.isEmpty()){
                display.setText("0");
            }else{
                display.setText(Text);
            }
        }
    }

    //Clean the text
    public void clearDisplay(View view){
        display.setText("0");
        minDisplay.setText("");
        operator = "";
        firstNumber = 0;
        newNumber = false;
        LastOperator="";
        secondNumber=0;
    }
    //formatNumber
    public String formatNumber(double number){
        number=Math.round(number*1e10)/1e10;
        String result= String.valueOf(number);
        if (result.contains(".")){
            while (result.endsWith("0")){
            result=result.substring(0,result.length()-1);
            }
            if (result.endsWith(".")){
                result=result.substring(0,result.length()-1);
            }
        }
        return result;
    }
    //add Plus
    public void addPlus(View view) {
        if (display.getText().toString().equals("Error")) {
            return;}
        if (!operator.isEmpty()) {
            calcul();
            if (display.getText().toString().equals("Error")) {
                return;}
        }
            firstNumber = Double.parseDouble(display.getText().toString());
            minDisplay.setText(formatNumber(firstNumber) + "+");
            operator = "+";
            newNumber = true;

    }
    //add Minus
    public void addMinus(View view){
        if (display.getText().toString().equals("Error")) {
            return;}
        if (!operator.isEmpty()) {
            calcul();
            if (display.getText().toString().equals("Error")) {
                return;}
        }
        firstNumber = Double.parseDouble(display.getText().toString());
        minDisplay.setText(formatNumber(firstNumber) + "-");
        operator = "-";
        newNumber = true;
    }

    //add Multip
    public void addMultip(View view){
        if (display.getText().toString().equals("Error")) {
            return;}
        if (!operator.isEmpty()) {
            calcul();
            if (display.getText().toString().equals("Error")) {
                return;}
        }

        firstNumber = Double.parseDouble(display.getText().toString());
        minDisplay.setText(formatNumber(firstNumber) + "×");
        operator = "*";
        newNumber = true;
    }
    //add Division
    public void addDivision(View view){
        if (display.getText().toString().equals("Error")) {
            return;}
        if (!operator.isEmpty()) {
            calcul();
            if (display.getText().toString().equals("Error")) {
                return;}
        }

        firstNumber = Double.parseDouble(display.getText().toString());
        minDisplay.setText(formatNumber(firstNumber) + "÷");
        operator = "/";
        newNumber = true;
    }
    //L'opposer
    public void addOppos(View view){
        firstNumber= Double.parseDouble(display.getText().toString());
        display.setText(formatNumber(firstNumber*(-1)));
    }
    //Percent
    public void addModulo(View view){
        if (display.getText().toString().equals("Error")) {
            return;}
        if (!operator.isEmpty()) {
            calcul();
            if (display.getText().toString().equals("Error")) {
                return;}
        }
        firstNumber= Double.parseDouble(display.getText().toString());
        minDisplay.setText(formatNumber(firstNumber)+"mod");
        operator="mod";
        newNumber=true;
    }
    //add Decimal
    public void addDecimal(View view){
        if(newNumber){
            display.setText("0.");
            newNumber=false;
        }
        String text=display.getText().toString();
        if(!text.contains(".")){
            display.setText(text+ ".");
        }
    }

    //Calcul
    public void calcul() {
        if (operator.isEmpty()) {
            return;}
        if (!newNumber){
            secondNumber = Double.parseDouble(display.getText().toString());
        }
        double oldfirstNumber=firstNumber;
        double result = 0;
            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber!=0){
                        result = firstNumber / secondNumber;
                    }else{
                        display.setText("Error");
                        return;}
                    break;
                case "mod":
                    if (secondNumber!=0){
                        result = firstNumber % secondNumber;
                    }else{
                        display.setText("Error");
                        return;}
                    break;

            }
            minDisplay.setText(formatNumber(oldfirstNumber) + operator + formatNumber(secondNumber));
            LastOperator=operator;
            display.setText(formatNumber(result));
            firstNumber=result;
            newNumber = true;
            operator = "";

    }
    public void addEqual(View view) {
        String currentText = display.getText().toString();

        if (display.getText().toString().equals("Error")) {
            clearDisplay(view);
            return;
        }
        if (!operator.isEmpty()) {
            if (newNumber) {
                secondNumber=firstNumber;
            }
            calcul();
            if (display.getText().toString().equals("Error")) {
                return;
            }
            minDisplay.setText(minDisplay.getText().toString() + "=");
        } else if (!LastOperator.isEmpty() && newNumber) {
            operator = LastOperator;
            double result = 0;
            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        display.setText("Error");
                        return;
                    }
                    break;
                case "mod":
                    if (secondNumber != 0) {
                        result = firstNumber % secondNumber;
                    } else {
                        display.setText("Error");
                        return;
                    }
                    break;
            }
            minDisplay.setText(formatNumber(firstNumber) + operator + formatNumber(secondNumber)+"=");
            display.setText(formatNumber(result));
            firstNumber = result;
            newNumber = true;
            operator = "";
        }else {
            try {
                firstNumber=Double.parseDouble(display.getText().toString());
                minDisplay.setText(formatNumber(firstNumber) +"=");
                display.setText(formatNumber(firstNumber));
                newNumber = true;
            }catch (Exception e){

            }
        }
    }
}

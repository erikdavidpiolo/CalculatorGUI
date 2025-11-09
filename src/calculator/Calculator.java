package calculator;
import javafx.application.*;
import javafx.stage.*;
import javafx.scene.*;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import javafx.geometry.*;


/**
 * A basic calculator application built with JavaFX.
 * Provides arithmetic operations, memory functions, and scientific features.
 */

public class Calculator extends Application {
    // Displays the current input or result.
    private TextField textField;
    // Stores the pending arithmetic operator (+, -, *, /, **).
    private String operator = "";
    // Stores the first number entered before an operator is selected.
    private double firstOperand = 0;
    // Flag to determine if the next digit entered should start a new number.
    private boolean startNewNumber = true;
    // Stores the current value in the calculator's memory (M).
    private double memory = 0;

    // Number buttons (1-9)
    private Button oneBtn, twoBtn, threeBtn, fourBtn, fiveBtn, sixBtn, sevenBtn, eightBtn, nineBtn;
    // Zero, decimal point, basic arithmetic, and scientific function buttons.
    private Button zeroBtn, dotBtn, addBtn, subBtn, mulBtn, divBtn, powBtn, sqrtBtn, factBtn, logBtn;
    // Clear, equals, reciprocal, sign change, and memory function buttons.
    private Button clearBtn, equalBtn, recipBtn, signBtn, mAddBtn, mSubBtn, mRecallBtn, mClearBtn;
    /**
     * Initializes and displays the calculator window.
     * Sets up layout, UI controls, and button event handlers.
     *
     * @param stage The main application stage
     */
    public void start(Stage stage) {
        // Method body remains the same...
        textField = new TextField("0");
        textField.setEditable(false);
        textField.setStyle("-fx-font-size: 18px;");
        textField.setPrefHeight(50);
        textField.setAlignment(Pos.CENTER_RIGHT);

        oneBtn = new Button("1");
        twoBtn = new Button("2");
        threeBtn = new Button("3");
        fourBtn = new Button("4");
        fiveBtn = new Button("5");
        sixBtn = new Button("6");
        sevenBtn = new Button("7");
        eightBtn = new Button("8");
        nineBtn = new Button("9");
        zeroBtn = new Button("0");
        sqrtBtn = new Button("√");
        factBtn = new Button("x!");
        logBtn = new Button("ln");
        dotBtn = new Button(".");
        clearBtn = new Button("AC");
        addBtn = new Button("+");
        subBtn = new Button("-");
        mulBtn = new Button("*");
        divBtn = new Button("/");
        powBtn = new Button("x^y");
        equalBtn = new Button("=");
        recipBtn = new Button("1/x");
        signBtn = new Button("+/-");
        mAddBtn = new Button("M+");
        mSubBtn = new Button("M-");
        mRecallBtn = new Button("MR");
        mClearBtn = new Button("MC");

        oneBtn.setPrefSize(70, 50);
        twoBtn.setPrefSize(70, 50);
        threeBtn.setPrefSize(70, 50);
        fourBtn.setPrefSize(70, 50);
        fiveBtn.setPrefSize(70, 50);
        sixBtn.setPrefSize(70, 50);
        sevenBtn.setPrefSize(70, 50);
        eightBtn.setPrefSize(70, 50);
        nineBtn.setPrefSize(70, 50);
        zeroBtn.setPrefSize(70, 50);
        dotBtn.setPrefSize(70, 50);
        addBtn.setPrefSize(70, 50);
        subBtn.setPrefSize(70, 50);
        mulBtn.setPrefSize(70, 50);
        divBtn.setPrefSize(70, 50);
        powBtn.setPrefSize(70, 50);
        sqrtBtn.setPrefSize(70, 50);
        factBtn.setPrefSize(70, 50);
        logBtn.setPrefSize(70, 50);
        clearBtn.setPrefSize(70, 50);
        equalBtn.setPrefSize(70, 50);
        recipBtn.setPrefSize(70, 50);
        signBtn.setPrefSize(70, 50);
        mAddBtn.setPrefSize(70, 50);
        mSubBtn.setPrefSize(70, 50);
        mRecallBtn.setPrefSize(70, 50);
        mClearBtn.setPrefSize(70, 50);

        oneBtn.setOnAction(e -> append("1"));
        twoBtn.setOnAction(e -> append("2"));
        threeBtn.setOnAction(e -> append("3"));
        fourBtn.setOnAction(e -> append("4"));
        fiveBtn.setOnAction(e -> append("5"));
        sixBtn.setOnAction(e -> append("6"));
        sevenBtn.setOnAction(e -> append("7"));
        eightBtn.setOnAction(e -> append("8"));
        nineBtn.setOnAction(e -> append("9"));
        zeroBtn.setOnAction(e -> append("0"));
        dotBtn.setOnAction(e -> append("."));
        addBtn.setOnAction(e -> setOperator("+"));
        subBtn.setOnAction(e -> setOperator("-"));
        mulBtn.setOnAction(e -> setOperator("*"));
        divBtn.setOnAction(e -> setOperator("/"));
        powBtn.setOnAction(e -> setOperator("**"));
        equalBtn.setOnAction(e -> calculate());
        sqrtBtn.setOnAction(e -> handleSqrt());
        logBtn.setOnAction(e -> handleLog());
        factBtn.setOnAction(e -> handleFactorial());
        recipBtn.setOnAction(e -> handleReciprocal());
        signBtn.setOnAction(e -> handleToggleSign());
        mAddBtn.setOnAction(e -> memoryAdd());
        mSubBtn.setOnAction(e -> memorySubtract());
        mRecallBtn.setOnAction(e -> memoryRecall());
        mClearBtn.setOnAction(e -> memoryClear());
        clearBtn.setOnAction(e -> clearAll());

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setPadding(new Insets(10));
        grid.setAlignment(Pos.CENTER);

        grid.add(mClearBtn, 0, 0);
        grid.add(mRecallBtn, 1, 0);
        grid.add(mAddBtn, 2, 0);
        grid.add(mSubBtn, 3, 0);

        grid.add(clearBtn, 0, 1);
        grid.add(signBtn, 1, 1);
        grid.add(sqrtBtn, 2, 1);
        grid.add(divBtn, 3, 1);

        grid.add(sevenBtn, 0, 2);
        grid.add(eightBtn, 1, 2);
        grid.add(nineBtn, 2, 2);
        grid.add(mulBtn, 3, 2);

        grid.add(fourBtn, 0, 3);
        grid.add(fiveBtn, 1, 3);
        grid.add(sixBtn, 2, 3);
        grid.add(subBtn, 3, 3);

        grid.add(oneBtn, 0, 4);
        grid.add(twoBtn, 1, 4);
        grid.add(threeBtn, 2, 4);
        grid.add(addBtn, 3, 4);

        grid.add(zeroBtn, 0, 5);
        grid.add(dotBtn, 1, 5);
        grid.add(equalBtn, 2, 5);
        grid.add(powBtn, 3, 5);

        grid.add(recipBtn, 0, 6);
        grid.add(factBtn, 1, 6);
        grid.add(logBtn, 2, 6);

        BorderPane root = new BorderPane();
        root.setTop(textField);
        root.setCenter(grid);

        Scene scene = new Scene(root, 320, 450);
        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();
    }

    // Appends a digit or decimal point to the current number in the TextField.
    private void append(String value) {
        if (startNewNumber) {
            if (value.equals(".")) {
                textField.setText("0.");
            } else {
                textField.setText(value);
            }
            startNewNumber = false;
        } else {
            if (value.equals(".") && textField.getText().contains(".")) {
                return;
            }
            textField.setText(textField.getText() + value);
        }
    }

    // Sets the arithmetic operator for the next calculation.
    private void setOperator(String op) {
        if (!textField.getText().isEmpty() && !textField.getText().equals("ERROR")) {
            if (!operator.isEmpty() && !startNewNumber) {
                calculate();
            }
            firstOperand = Double.parseDouble(textField.getText());
            operator = op;
            startNewNumber = true;
        }
    }

    // Performs the pending calculation using firstOperand, operator, and the current display value.
    private void calculate() {
        if (operator.isEmpty() || startNewNumber || textField.getText().equals("ERROR")) {
            return;
        }

        try {
            double secondOperand = Double.parseDouble(textField.getText());
            double result = 0;
            boolean error = false;

            switch (operator) {
                case "+":
                    result = add(firstOperand, secondOperand);
                    break;
                case "-":
                    result = subtract(firstOperand, secondOperand);
                    break;
                case "*":
                    result = multiply(firstOperand, secondOperand);
                    break;
                case "/":
                    if (secondOperand == 0) {
                        error = true;
                    } else {
                        result = divide(firstOperand, secondOperand);
                    }
                    break;
                case "**":
                    if (firstOperand < 0 && secondOperand != Math.floor(secondOperand)) {
                        error = true;
                    } else {
                        result = power(firstOperand, secondOperand);
                    }
                    break;
            }

            if (error) {
                textField.setText("ERROR");
            } else {
                textField.setText(formatResult(result));
                firstOperand = result;
            }
            operator = "";
            startNewNumber = true;
        } catch (Exception e) {
            textField.setText("ERROR");
            operator = "";
            startNewNumber = true;
        }
    }

    // Calculates the square root of the current number, handling errors.
    private void handleSqrt() {
        try {
            double value = Double.parseDouble(textField.getText());
            if (value < 0) {
                textField.setText("ERROR");
            } else {
                double result = sqrt(value);
                textField.setText(formatResult(result));
            }
            startNewNumber = true;
        } catch (Exception e) {
            textField.setText("ERROR");
            startNewNumber = true;
        }
    }

    // Calculates the natural logarithm (ln) of the current number, handling errors.
    private void handleLog() {
        try {
            double value = Double.parseDouble(textField.getText());
            if (value <= 0) {
                textField.setText("ERROR");
            } else {
                double result = log(value);
                textField.setText(formatResult(result));
            }
            startNewNumber = true;
        } catch (Exception e) {
            textField.setText("ERROR");
            startNewNumber = true;
        }
    }

    // Calculates the factorial of the current integer number, with range checks.
    private void handleFactorial() {
        double value = Double.parseDouble(textField.getText());
        if (value < 0 || value > 10 || value != Math.floor(value)) {
            textField.setText("ERROR");
        } else {
            double result = factorial((int) value);
            textField.setText(formatResult(result));
        }
        startNewNumber = true;
    }

    // Calculates the reciprocal (1/x) of the current number, handling division by zero.
    private void handleReciprocal() {
        try {
            double value = Double.parseDouble(textField.getText());
            if (value == 0) {
                textField.setText("ERROR");
            } else {
                double result = reciprocal(value);
                textField.setText(formatResult(result));
            }
            startNewNumber = true;
        } catch (Exception e) {
            textField.setText("ERROR");
            startNewNumber = true;
        }
    }

    // Toggles the sign (+/-) of the current number.
    private void handleToggleSign() {
        try {
            double value = Double.parseDouble(textField.getText());
            double result = toggleSign(value);
            textField.setText(formatResult(result));
        } catch (Exception e) {
            textField.setText("ERROR");
            startNewNumber = true;
        }
    }

    // Adds the current display value to the memory register.
    private void memoryAdd() {
        try {
            if (!textField.getText().equals("ERROR")) {
                memory += Double.parseDouble(textField.getText());
            }
        } catch (Exception e) {
        }
    }

    // Subtracts the current display value from the memory register.
    private void memorySubtract() {
        try {
            if (!textField.getText().equals("ERROR")) {
                memory -= Double.parseDouble(textField.getText());
            }
        } catch (Exception e) {
        }
    }

    // Displays the stored memory value in the TextField.
    private void memoryRecall() {
        textField.setText(formatResult(memory));
        startNewNumber = true;
    }

    // Clears the stored memory value to zero.
    private void memoryClear() {
        memory = 0;
    }

    // Resets the calculator's state (display, operator, operands).
    private void clearAll() {
        textField.setText("0");
        operator = "";
        firstOperand = 0;
        startNewNumber = true;
    }

    // Formats a double result to display as an integer if it has no fractional part.
    private String formatResult(double result) {
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            return String.valueOf(result);
        }
    }

    // Performs the addition of two numbers.
    public double add(double a, double b) {
        return a + b;
    }

    // Performs the subtraction of two numbers.
    public double subtract(double a, double b) {
        return a - b;
    }

    // Performs the multiplication of two numbers.
    public double multiply(double a, double b) {
        return a * b;
    }

    // Performs the division of two numbers, checking for division by zero.
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    // Calculates the power (a^b) of the base (a) raised to the exponent (b).
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    // Calculates the square root of a number.
    public double sqrt(double x) {
        return Math.sqrt(x);
    }

    // Calculates the natural logarithm (base e) of a number.
    public double log(double x) {
        return Math.log(x);
    }

    // Calculates the factorial of a non-negative integer (limited to 0-10).
    public double factorial(int x) {
        if (x < 0 || x > 10) {
            throw new IllegalArgumentException("Factorial is only for 0-10");
        }
        double result = 1;
        for (int i = 2; i <= x; i++) {
            result *= i;
        }
        return result;
    }

    // Multiplies the number by -1 to toggle its sign.
    public double toggleSign(double x) {
        return -x;
    }

    // Calculates the reciprocal (1/x) of a number.
    public double reciprocal(double x) {
        if (x == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return 1.0 / x;
    }

    // Main entry point for the JavaFX application.
    public static void main(String[] args) {
        launch(args);
    }
}
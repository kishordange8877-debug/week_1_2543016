import java.awt.*;
import java.awt.event.*;
class CalculatorAWT extends Frame implements ActionListener
{
    TextField t1,t2,t3;
    Label l1,l2,l3;
    Button add,sub,mul,div,clear;
    CalculatorAWT()
    {
        setTitle("AWT Calculator");
        setSize(350, 300);
        setVisible(true);
        setLayout(new GridLayout(5,2,10,10));

         l1 = new Label("First Number:");
         l2 = new Label("Second Number:");
         l3 = new Label("Result:");

         l1.setBackground(Color.green);
         l2.setBackground(Color.green);
         l3.setBackground(Color.green);

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();

        add = new Button("Add");
        sub = new Button("Subtract");
        mul = new Button("Multiply");
        div = new Button("Divide");
        clear = new Button("Clear");

        add.setBackground(Color.blue);
        sub.setBackground(Color.blue);
        mul.setBackground(Color.blue);
        div.setBackground(Color.blue);
        clear.setBackground(Color.blue);

        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);

        add(add); add(sub);
        add(mul); add(div);
        add(clear);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);

    }
    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double result = 0;

            if (e.getSource() == add)
                result = a + b;
            else if (e.getSource() == sub)
                result = a - b;
            else if (e.getSource() == mul)
                result = a * b;
            else if (e.getSource() == div) {
                if (b == 0)
                    throw new ArithmeticException("Cannot divide by zero");
                result = a / b;
            }

            t3.setText(String.valueOf(result));

        } catch (ArithmeticException ex) {
            t3.setText("Error: Divide by Zero");
        } catch (NumberFormatException ex) {
            t3.setText("Invalid Input");
        }

        if (e.getSource() == clear) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculatorAWT();
    }
}

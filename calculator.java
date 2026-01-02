import java.awt.*;
import java.awt.event.*;

class Calculator extends Frame implements ActionListener {

    TextField t1, t2, t3;
    Button b0, b1, b2, b3, b4, b5, b6, b7, b8, b9;
    Button Add, Sub, Mul, Div, Eq, Clr;

    Calculator() {

        setSize(420, 420);
        setLayout(null);
        setVisible(true);

        Label l1 = new Label("Number 1:");
        Label l2 = new Label("Number 2:");
        Label l3 = new Label("Result:");

        t1 = new TextField();
         t2 = new TextField();
        t3 = new TextField();

    
        b0 = new Button("0");
          b1 = new Button("1");
        b2 = new Button("2");
        b3 = new Button("3");
        b4 = new Button("4");
          b5 = new Button("5");
        b6 = new Button("6");
        b7 = new Button("7");
          b8 = new Button("8");
        b9 = new Button("9");

        Add = new Button("+");
        Sub = new Button("-");
        Mul = new Button("*");
        Div = new Button("/");
         Eq  = new Button("=");
        Clr = new Button("C");

        l1.setBounds(50, 40, 80, 25);
          t1.setBounds(150, 40, 200, 25);

        l2.setBounds(50, 80, 80, 25);
          t2.setBounds(150, 80, 200, 25);

        l3.setBounds(50, 120, 80, 25);
        t3.setBounds(150, 120, 200, 25);


        b7.setBounds(80, 170, 50, 40);
        b8.setBounds(140, 170, 50, 40);
        b9.setBounds(200, 170, 50, 40);
        Add.setBounds(260, 170, 50, 40);

        b4.setBounds(80, 220, 50, 40);
        b5.setBounds(140, 220, 50, 40);
        b6.setBounds(200, 220, 50, 40);
        Sub.setBounds(260, 220, 50, 40);

        b1.setBounds(80, 270, 50, 40);
        b2.setBounds(140, 270, 50, 40);
        b3.setBounds(200, 270, 50, 40);
        Mul.setBounds(260, 270, 50, 40);

        b0.setBounds(80, 320, 50, 40);
        Clr.setBounds(140, 320, 50, 40);
        Eq.setBounds(200, 320, 50, 40);
        Div.setBounds(260, 320, 50, 40);

        
        add(l1); 
        add(t1);
        add(l2); 
        add(t2);
        add(l3); 
        add(t3);

        add(b0);
        add(b1);
        add(b2);
        add(b3); 
        add(b4);
        add(b5); 
        add(b6); 
        add(b7); 
        add(b8); 
        add(b9);

        add(Add); 
        add(Sub); 
        add(Mul); 
        add(Div);
        add(Eq); 
        add(Clr);

        b0.addActionListener(this); 
        b1.addActionListener(this);
        b2.addActionListener(this); 
        b3.addActionListener(this);
        b4.addActionListener(this); 
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);

        Add.addActionListener(this);
        Sub.addActionListener(this);
        Mul.addActionListener(this);
        Div.addActionListener(this);
        Eq.addActionListener(this);
        Clr.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            int result = 0;

            if (e.getSource() == Add)
                result = a+b;
            else if (e.getSource() == Sub)
                result = a-b;
            else if (e.getSource() == Mul)
                result = a * b;
            else if (e.getSource() == Div) {
                if (b == 0)
                    throw new ArithmeticException();
                result = a/b;
            }
            else if (e.getSource() == Clr) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return;
            }

            t3.setText(String.valueOf(result));

        } catch (ArithmeticException ex) {
            t3.setText("Divide By Zero Error");
        } catch (Exception ex) {
            t3.setText("Invalid Input");
        }
    }

    public static void main(String args[]) {
        new Calculator();
    }
}

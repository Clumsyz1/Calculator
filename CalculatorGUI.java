import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalculatorGUI {
  private JFrame frame;
  private JTextField display;
  private Stack<Double> stack = new Stack<>();
  private Queue<String> queue = new LinkedList<>();

  public CalculatorGUI() {
    frame = new JFrame("Stack & Queue Calculator");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(400, 600);
    frame.setLayout(new BorderLayout());

    // Display field
    display = new JTextField();
    display.setFont(new Font("Arial", Font.BOLD, 24));
    display.setHorizontalAlignment(JTextField.RIGHT);
    display.setEditable(false);
    frame.add(display, BorderLayout.NORTH);

    // Button panel
    JPanel buttonPanel = new JPanel();
    buttonPanel.setLayout(new GridLayout(5, 4));

    String[] buttons = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", ".", "=", "+",
        "C", "Stack", "Queue", "History"
    };

    for (String text : buttons) {
      JButton button = new JButton(text);
      button.setFont(new Font("Arial", Font.BOLD, 18));
      button.addActionListener(new ButtonClickListener());
      buttonPanel.add(button);
    }

    frame.add(buttonPanel, BorderLayout.CENTER);
    frame.setVisible(true);
  }

  private class ButtonClickListener implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
      String command = ((JButton) e.getSource()).getText();

      switch (command) {
        case "C":
          display.setText("");
          stack.clear();
          queue.clear();
          break;
        case "=":
          try {
            double result = evaluate(display.getText());
            display.setText(String.valueOf(result));
            stack.push(result);
            queue.offer(display.getText() + " = " + result);
          } catch (Exception ex) {
            display.setText("Error");
          }
          break;
        case "Stack":
          JOptionPane.showMessageDialog(frame, "Stack: " + stack.toString());
          break;
        case "Queue":
          JOptionPane.showMessageDialog(frame, "Queue: " + queue.toString());
          break;
        case "History":
          JOptionPane.showMessageDialog(frame, "History: " + queue.toString());
          break;
        default:
          display.setText(display.getText() + command);
          break;
      }
    }

    private double evaluate(String expression) {
      // Simple evaluation logic
      Stack<Double> operandStack = new Stack<>();
      Stack<Character> operatorStack = new Stack<>();

      int i = 0;
      while (i < expression.length()) {
        char ch = expression.charAt(i);
        if (Character.isDigit(ch) || ch == '.') {
          StringBuilder sb = new StringBuilder();
          while (i < expression.length() && (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
            sb.append(expression.charAt(i++));
          }
          operandStack.push(Double.parseDouble(sb.toString()));
          continue;
        } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
          while (!operatorStack.isEmpty() && precedence(ch) <= precedence(operatorStack.peek())) {
            process(operandStack, operatorStack.pop());
          }
          operatorStack.push(ch);
        }
        i++;
      }
      while (!operatorStack.isEmpty()) {
        process(operandStack, operatorStack.pop());
      }
      return operandStack.pop();
    }

    private void process(Stack<Double> stack, char operator) {
      double b = stack.pop();
      double a = stack.pop();
      switch (operator) {
        case '+':
          stack.push(a + b);
          break;
        case '-':
          stack.push(a - b);
          break;
        case '*':
          stack.push(a * b);
          break;
        case '/':
          stack.push(a / b);
          break;
      }
    }

    private int precedence(char operator) {
      return switch (operator) {
        case '+', '-' -> 1;
        case '*', '/' -> 2;
        default -> -1;
      };
    }
  }

  public static void main(String[] args) {
    new CalculatorGUI();
  }
}

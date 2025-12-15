import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Main {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      DataStructureGUI gui = new DataStructureGUI();
      gui.setVisible(true);
    });
  }
}

// DataStructureGUI.java - คลาสสำหรับสร้าง GUI
class DataStructureGUI extends JFrame {
  private JTextArea inputArea;
  private JTextArea outputArea;
  private JTabbedPane tabbedPane;
  private CustomList list;
  private CustomStack stack;
  private CustomQueue queue;

  public DataStructureGUI() {
    // ตั้งค่าหน้าต่างหลัก
    setTitle("Calculate Data Structure");
    setSize(800, 600);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    // สร้างอินสแตนซ์ของโครงสร้างข้อมูล
    list = new CustomList();
    stack = new CustomStack();
    queue = new CustomQueue();

    // สร้าง GUI components
    createComponents();
  }

  private void createComponents() {
    // สร้าง Panel หลัก
    JPanel mainPanel = new JPanel(new BorderLayout());

    // สร้างส่วนนำเข้าข้อมูล
    JPanel inputPanel = createInputPanel();
    mainPanel.add(inputPanel, BorderLayout.WEST);

    // สร้าง Tabbed Pane สำหรับแสดงผล
    tabbedPane = new JTabbedPane();
    tabbedPane.addTab("List", createListPanel());
    tabbedPane.addTab("Stack", createStackPanel());
    tabbedPane.addTab("Queue", createQueuePanel());
    mainPanel.add(tabbedPane, BorderLayout.CENTER);

    add(mainPanel);
  }

  private JPanel createInputPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    panel.setBorder(BorderFactory.createTitledBorder("ข้อมูลนำเข้า"));
    panel.setPreferredSize(new Dimension(200, 0));

    inputArea = new JTextArea();
    JScrollPane scrollPane = new JScrollPane(inputArea);
    panel.add(scrollPane, BorderLayout.CENTER);

    JButton addButton = new JButton("เพิ่มข้อมูล");
    addButton.addActionListener(e -> processInput());
    panel.add(addButton, BorderLayout.SOUTH);

    return panel;
  }

  private JPanel createListPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    JTextArea listOutput = new JTextArea();
    listOutput.setEditable(false);
    panel.add(new JScrollPane(listOutput), BorderLayout.CENTER);

    JPanel buttonPanel = new JPanel();
    JButton calculateButton = new JButton("คำนวณ");
    calculateButton.addActionListener(e -> {
      listOutput.setText(list.analyze());
    });
    buttonPanel.add(calculateButton);

    panel.add(buttonPanel, BorderLayout.SOUTH);
    return panel;
  }

  private JPanel createStackPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    JTextArea stackOutput = new JTextArea();
    stackOutput.setEditable(false);
    panel.add(new JScrollPane(stackOutput), BorderLayout.CENTER);

    JPanel buttonPanel = new JPanel();
    JButton pushButton = new JButton("Push");
    JButton popButton = new JButton("Pop");

    pushButton.addActionListener(e -> {
      stackOutput.setText(stack.display());
    });
    popButton.addActionListener(e -> {
      stack.pop();
      stackOutput.setText(stack.display());
    });

    buttonPanel.add(pushButton);
    buttonPanel.add(popButton);
    panel.add(buttonPanel, BorderLayout.SOUTH);
    return panel;
  }

  private JPanel createQueuePanel() {
    JPanel panel = new JPanel(new BorderLayout());
    JTextArea queueOutput = new JTextArea();
    queueOutput.setEditable(false);
    panel.add(new JScrollPane(queueOutput), BorderLayout.CENTER);

    JPanel buttonPanel = new JPanel();
    JButton enqueueButton = new JButton("Enqueue");
    JButton dequeueButton = new JButton("Dequeue");

    enqueueButton.addActionListener(e -> {
      queueOutput.setText(queue.display());
    });
    dequeueButton.addActionListener(e -> {
      queue.dequeue();
      queueOutput.setText(queue.display());
    });

    buttonPanel.add(enqueueButton);
    buttonPanel.add(dequeueButton);
    panel.add(buttonPanel, BorderLayout.SOUTH);
    return panel;
  }

  private void processInput() {
    String input = inputArea.getText();
    String[] numbers = input.split(",");

    for (String number : numbers) {
      try {
        int value = Integer.parseInt(number.trim());
        list.add(value);
        stack.push(value);
        queue.enqueue(value);
      } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
            "กรุณาป้อนตัวเลขที่ถูกต้อง",
            "Error",
            JOptionPane.ERROR_MESSAGE);
        return;
      }
    }

    updateDisplays();
  }

  private void updateDisplays() {
    // อัพเดทการแสดงผลทุกแท็บ
    for (Component comp : tabbedPane.getComponents()) {
      if (comp instanceof JPanel) {
        JPanel panel = (JPanel) comp;
        for (Component c : panel.getComponents()) {
          if (c instanceof JScrollPane) {
            JScrollPane scrollPane = (JScrollPane) c;
            if (scrollPane.getViewport().getView() instanceof JTextArea) {
              JTextArea textArea = (JTextArea) scrollPane.getViewport().getView();
              if (tabbedPane.getSelectedIndex() == 0) {
                textArea.setText(list.analyze());
              } else if (tabbedPane.getSelectedIndex() == 1) {
                textArea.setText(stack.display());
              } else {
                textArea.setText(queue.display());
              }
            }
          }
        }
      }
    }
  }
}

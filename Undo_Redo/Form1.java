import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Stack;
import java.util.ArrayList;

public class Form1 extends JFrame implements ActionListener , KeyListener {

    JTextArea t;
    JButton b1;
    JButton b2;
    Stack<String> st;
    ArrayList<String> arr; // เปลี่ยนชื่อจาก redoList เป็น arr

    public Form1() {
        st = new Stack<>();
        arr = new ArrayList<>(); // กำหนดค่าให้ arr

        st.push("");
        Container cp = this.getContentPane();
        cp.setLayout(null);

        t = new JTextArea();
        b1 = new JButton("UNDO");
        b2 = new JButton("REDO");
        t.setBounds(10, 10, 160, 80);
        b1.setBounds(10, 110, 70, 40); 
        b2.setBounds(100, 110, 70, 40);

        cp.add(t); cp.add(b1); cp.add(b2);

        t.addKeyListener(this);
        b1.addActionListener(this);
        b2.addActionListener(this);

        setSize(200,200);
        setResizable(false); 
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource()== b1) { // UNDO
            if(!st.isEmpty()){
                String current = t.getText();
                arr.add(current); // เก็บไว้ใน arr
                t.setText(st.pop());
            }       
        }

        if(e.getSource() == b2) { // REDO
            if(!arr.isEmpty()) {
                String lastRedo = arr.remove(arr.size() - 1); // ดึงตัวล่าสุด
                st.push(t.getText()); // เก็บสถานะปัจจุบันไว้ก่อน
                t.setText(lastRedo); // แสดงค่าที่ undo กลับมา
            }
        }
    }

    public void keyTyped(KeyEvent e) {
        if(e.getKeyChar()==' ' || e.getKeyChar()=='\n') {
            st.push(t.getText());
            arr.clear(); // ล้าง arr ถ้ามีการพิมพ์ใหม่
        }
    }

    public void keyPressed(KeyEvent e) {}

    public void keyReleased(KeyEvent e) {}
}

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileOutputStream;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Visible extends JFrame {
    public static JPanel contentPane;
    public static JTextArea textArea=new JTextArea();
    public static JScrollPane scrollPane=new JScrollPane();
    public static JPanel panel;
    static Lock Lock = new ReentrantLock();
    static Condition Condition = Lock.newCondition();
    private JButton btnNewButton_1;
    private JButton btnNewButton_2;
    private JButton btnNewButton_4;
    private JButton btnNewButton_5;
    private JLabel lblNewLabel_6;
    static JTextArea textArea_1 = new JTextArea();
    public static int COUNT=0;
    static JLabel lblNewLabel;
    static JTextField textField =new JTextField();
    static JLabel lblNewLabel_1;
    static JTextField textField_1=new JTextField();
    static JTextField textField_2=new JTextField();
    static JTextField textField_3=new JTextField();
    static JTextField textField_4 = new JTextField();
    static JTextField textField_5 = new JTextField();
    private JLabel lblNewLabel_2;
    static JOptionPane jop=new JOptionPane();

    static JTextField textField_11;
    MemoryGragh p=new MemoryGragh();
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Visible frame=new Visible();
                    frame.setVisible(true);
                } catch (NumberFormatException e) {
                    jop.showMessageDialog(null, "请输入CPU运行速度", "请输入CPU运行速度", JOptionPane.ERROR_MESSAGE);
                    e.printStackTrace();
                }
            }
        });
    }
    public Visible() {
        setResizable(false);
        setForeground(Color.DARK_GRAY);
        setBackground(Color.ORANGE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 780, 442);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        scrollPane.setBounds(403, 0, 353, 393);
        contentPane.add(scrollPane);
        textArea.setColumns(10);

        scrollPane.setViewportView(textArea);

        panel = new JPanel();
        scrollPane.setColumnHeaderView(panel);
        JButton btnNewButton = new JButton("\u5F00\u59CB/\u7EE7\u7EED");//开始进程，或者继续的按钮
        btnNewButton.setFont(new Font("宋体", Font.PLAIN, 10));
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Clock_thread.GO();
                Clock_thread a=new Clock_thread();
                JobInput_thread b=new JobInput_thread();
                ProcessScheduling_thread c=new ProcessScheduling_thread();
                JobScheduling_thread d=new JobScheduling_thread();
                b.start();
                d.start();
                c.start();
                a.start();

            }
        });
        panel.add(btnNewButton);

        btnNewButton_1 = new JButton("\u6682\u505C");//暂停按钮
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {  //暂停当前
                Clock_thread.STOP();
            }
        });
        btnNewButton_1.setFont(new Font("宋体", Font.PLAIN, 10));
        panel.add(btnNewButton_1);

        btnNewButton_2 = new JButton("\u521B\u5EFA\u65B0\u8FDB\u7A0B");//新建作业，指令数目随机生成，优先级生成，指令随机生成
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int id=7;
                id+=COUNT++;

                int InTimes=Clock_thread.GetTime();
                int InsNum=(int)(Math.random()*35)+10;
                new JCB(id,InTimes,InsNum);
            }
        });
        btnNewButton_2.setFont(new Font("宋体", Font.PLAIN, 10));
        panel.add(btnNewButton_2);

        JButton btnNewButton_3 = new JButton("\u4FDD\u5B58");//保存
        btnNewButton_3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {  //保存输出的文件
                SaveResult();
            }
        });
        btnNewButton_3.setFont(new Font("宋体", Font.PLAIN, 10));
        panel.add(btnNewButton_3);

        JScrollPane scrollPane_1 = new JScrollPane();
        scrollPane_1.setBounds(10, 282, 383, 108);
        contentPane.add(scrollPane_1);
        scrollPane_1.setViewportView(textArea_1);

        JLabel lblNewLabel_7 = new JLabel("CPU\u8FD0\u884C\u901F\u5EA6");//CPU运行速度
        lblNewLabel_7.setBounds(135, 156, 108, 29);
        contentPane.add(lblNewLabel_7);
        textField_4.setText("1000");


        textField_4.setBounds(135, 195, 65, 29);
        contentPane.add(textField_4);
        textField_4.setColumns(10);

        lblNewLabel_2 = new JLabel("CPU\u8FD0\u884C\u72B6\u6001");//CPU运行状态
        lblNewLabel_2.setBounds(25, 156, 108, 29);
        contentPane.add(lblNewLabel_2);


        textField_5.setColumns(10);
        textField_5.setBounds(25, 193, 65, 29);
        contentPane.add(textField_5);

        btnNewButton_4 = new JButton("\u4F4D\u793A\u56FE");//位示图
        btnNewButton_4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                p.setVisible(true);
            }
        });
        btnNewButton_4.setBounds(221, 232, 79, 40);
        contentPane.add(btnNewButton_4);

        btnNewButton_5 = new JButton("\u5185\u5B58\u56FE");//内存图
        btnNewButton_5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                MemoryTable t=new MemoryTable();
                t.setVisible(true);
            }
        });
        btnNewButton_5.setBounds(91, 232, 79, 40);
        contentPane.add(btnNewButton_5);

        lblNewLabel_1 = new JLabel("CPU\u65F6\u95F4");//CPU时间
        lblNewLabel_1.setBounds(253, 167, 59, 18);
        contentPane.add(lblNewLabel_1);

        textField_1 = new JTextField();
        textField_1.setBounds(247, 195, 65, 29);
        contentPane.add(textField_1);
        textField_1.setColumns(10);

        JPanel panel_1 = new JPanel();
        panel_1.setBounds(25, 23, 368, 123);
        contentPane.add(panel_1);
        panel_1.setLayout(null);

        lblNewLabel = new JLabel("\u5C31\u7EEA\u961F\u5217");//就绪队列
        lblNewLabel.setBounds(44, 33, 65, 15);
        panel_1.add(lblNewLabel);

        textField = new JTextField();
        textField.setBounds(108, 30, 141, 21);
        panel_1.add(textField);
        textField.setColumns(10);

        lblNewLabel_6 = new JLabel("\u7F13\u51B2\u533A       ");//缓冲区
        lblNewLabel_6.setBounds(44, 74, 78, 15);
        panel_1.add(lblNewLabel_6);

        textField_11 = new JTextField();
        textField_11.setBounds(108, 71, 141, 21);
        textField_11.setColumns(10);
        panel_1.add(textField_11);

    }

    public static void SaveResult() {            //输出文件保存函数
        String temp="./output1/ProcessResults-"+ (Clock_thread.GetTime() - 1) +"-LZ.txt"; //保存文件的名称和路径
        try{
            FileOutputStream out=new FileOutputStream(temp);
            String okk=textArea.getText();
            byte buffer[]=okk.getBytes();
            out.write(buffer,0,buffer.length);
            out.flush();
            out.close();
            System.out.print("保存成功!!!\n");
        }catch(Exception a) {
            a.printStackTrace();}
    }
}



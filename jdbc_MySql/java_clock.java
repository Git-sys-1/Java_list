package jdbc_MySql;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class java_clock extends JFrame {
    private JLabel heading;
    private JLabel clockable;
    private Font font = new Font("",Font.BOLD,35);
    java_clock(){
        super.setTitle("My Clock");
        super.setSize(400,400);
        super.setLocation(300,50);
        this.gui();
        this.timeStart();
        super.setVisible(true);
    }
    public void gui(){
        heading = new JLabel("My Clock");
        clockable = new JLabel("My Clock");
        heading.setFont(font);
        clockable.setFont(font);
        this.setLayout(new GridLayout(2,1));
        this.add(clockable);
        this.add(heading);
    }
    public void timeStart(){
//        Timer timer = new Timer(1000, new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//               // String dateTime = new Date().toString();
//                Date d = new Date();
//                SimpleDateFormat sfd = new SimpleDateFormat("hh : mm : ss");
//                String dateTime = sfd.format(d);
//                clockable.setText(dateTime);
//            }
//        });
//        timer.start();
        //---------------------
        Thread t1 = new Thread(){
            @Override
            public void run() {
                //super.run();
                try{
                    while (true){
                        Date d = new Date();
               SimpleDateFormat sfd = new SimpleDateFormat("hh : mm : ss");
                String dateTime = sfd.format(d);
               clockable.setText(dateTime);
              // Thread.sleep(1000);
               Thread.currentThread().sleep(1000);
                    }

                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };
        t1.start();
    }

}

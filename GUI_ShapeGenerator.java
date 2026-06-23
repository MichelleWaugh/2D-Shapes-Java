import java.awt.*;
import java.applet.*;
import java.awt.event.*;
class GUI_ShapeGenerator extends Applet implements ActionListener
{
    Checkbox o1,o2;
    CheckboxGroup cbg;
    Button b1,b2,b3;
    Frame f;
    int x=0,y,z;
    TextField t1,t2,t3,t4;
    Label l1,l2,l3,l4;
    Choice c1,c2,c3;
    GUI_ShapeGenerator()
    {
        f=new Frame();
        f.setSize(800,800);
       
        f.addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){System.exit(0);}});
         f.setLayout(null);
         cbg=new CheckboxGroup();
         o1=new Checkbox("Filled",cbg,false);
         o2=new Checkbox("Hollow",cbg,false);
        l1=new Label("Enter radius here");
        l2=new Label("Enter Length of rectangle here");
        l3=new Label("Enter breadth of rectangle here");
        l4=new Label("Enter side of square here");
         c1=new Choice();
         c2=new Choice();
         c3=new Choice();
        for(int i=0;i<=255;i++)
        {
            c1.add(i+"");
            c2.add(i+"");
            c3.add(i+"");
        }
                t1=new TextField(12);
          t2=new TextField(12);
           t3=new TextField(12);
            t4=new TextField(12);
        b1=new Button("Circle");
        b2=new Button("Rectangle");
        b3=new Button("Square");
        l1.setBounds(10,50,140,30);
        t1.setBounds(170,50,100,30);
        l2.setBounds(10,100,140,30);
        t2.setBounds(170,100,100,30);
        l3.setBounds(10,150,140,30);
        t3.setBounds(170,150,100,30);
        l4.setBounds(10,200,140,30);
        t4.setBounds(170,200,100,30);
        o1.setBounds(400,50,80,30);
        o2.setBounds(400,90,80,30);
        c1.setBounds(400,170,50,50);
        c2.setBounds(470,170,50,50);
        c3.setBounds(540,170,50,50);
        b1.setBounds(10,400,50,50);
        b2.setBounds(70,400,50,50);
        b3.setBounds(130,400,50,50);

        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(l3);
        f.add(t3);
        f.add(l4);

        f.add(t4);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        f.add(c1);
        f.add(c2);
        f.add(c3);
        f.add(o1);
        f.add(o2);
        f.setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
       
        int a,b,c;
        a=Integer.parseInt(c1.getSelectedItem());
        b=Integer.parseInt(c2.getSelectedItem());
        c=Integer.parseInt(c3.getSelectedItem());
       
        final Color cl=new Color(a,b,c);

        if(e.getSource()==b1)
        {
            Frame f1;
            x=Integer.parseInt(t1.getText());
            if(cbg.getSelectedCheckbox()==o1)
            f1=new Frame(){public void paint(Graphics g){g.setColor(cl);   g.fillOval(100,100,2*x,2*x);}};
           else
             f1=new Frame(){public void paint(Graphics g){g.setColor(cl);   g.drawOval(100,100,2*x,2*x);}};
        f1.setSize(400,400);
        f1.setVisible(true);
        f1.addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){System.exit(0);}});
        f.setVisible(false);
        }
    else if(e.getSource()==b2)
        {
            Frame f1;
            x=Integer.parseInt(t2.getText());
            y=Integer.parseInt(t3.getText());
            if(cbg.getSelectedCheckbox()==o1)
           f1=new Frame(){public void paint(Graphics g){g.setColor(cl);g.fillRect(100,100,x,y);}};
           else
           f1=new Frame(){public void paint(Graphics g){g.setColor(cl);g.drawRect(100,100,x,y);}};
        f1.setSize(400,400);
        f1.setVisible(true);
        f1.addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){System.exit(0);}});
        f.setVisible(false);
        }
       else if(e.getSource()==b3)
        {
            Frame f1;
            x=Integer.parseInt(t4.getText());
            if(cbg.getSelectedCheckbox()==o1)
             f1=new Frame(){public void paint(Graphics g){g.setColor(cl);g.fillRect(100,100,x,x);}};
             else
             f1=new Frame(){public void paint(Graphics g){g.setColor(cl);g.drawRect(100,100,x,x);}};
        f1.setSize(400,400);
        f1.setVisible(true);
        f1.addWindowListener(new WindowAdapter(){public void windowClosing(WindowEvent e){System.exit(0);}});
        f.setVisible(false);
        }
       
    }  
    public static void main(String args[])
    {
        GUI_ShapeGenerator obj=new GUI_ShapeGenerator();
    }
}


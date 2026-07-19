

package notepad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;

public class Notepad extends JFrame implements ActionListener {

    JTextArea area;

    JMenuItem newdoc, open, save, print, exit;
    JMenuItem copy, paste, cut, selectAll, help;

    public Notepad() {
        setTitle("Notepad");
        try {
            java.net.URL url = getClass().getResource("/notepad/icons/notepad.png");
            if (url != null) setIconImage(new ImageIcon(url).getImage());
        } catch (Exception ignored) {}

        JMenuBar menubar = new JMenuBar();

        JMenu file = new JMenu("File");
        file.setFont(new Font("Arial", Font.PLAIN, 14));

        newdoc = new JMenuItem("New");
        open = new JMenuItem("Open");
        save = new JMenuItem("Save");
        print = new JMenuItem("Print");
        exit = new JMenuItem("Exit");

        newdoc.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        open.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        print.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK));
        exit.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));

        JMenuItem[] fileItems={newdoc,open,save,print,exit};
        for(JMenuItem i:fileItems){i.addActionListener(this);file.add(i);}
        menubar.add(file);

        JMenu edit=new JMenu("Edit");
        edit.setFont(new Font("Arial",Font.PLAIN,14));
        copy=new JMenuItem("Copy");
        paste=new JMenuItem("Paste");
        cut=new JMenuItem("Cut");
        selectAll=new JMenuItem("Select All");
        copy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C,InputEvent.CTRL_DOWN_MASK));
        paste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V,InputEvent.CTRL_DOWN_MASK));
        cut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X,InputEvent.CTRL_DOWN_MASK));
        selectAll.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A,InputEvent.CTRL_DOWN_MASK));
        JMenuItem[] editItems={copy,paste,cut,selectAll};
        for(JMenuItem i:editItems){i.addActionListener(this);edit.add(i);}
        menubar.add(edit);

        JMenu hm=new JMenu("Help");
        help=new JMenuItem("Help");
        help.addActionListener(this);
        hm.add(help);
        menubar.add(hm);

        setJMenuBar(menubar);

        area=new JTextArea();
        area.setFont(new Font("SansSerif",Font.PLAIN,18));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        add(new JScrollPane(area));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae){
        String cmd=ae.getActionCommand();
        switch(cmd){
            case "New": area.setText(""); break;
            case "Open":
                JFileChooser oc=new JFileChooser();
                oc.setFileFilter(new FileNameExtensionFilter("Text Files","txt"));
                if(oc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
                    try(BufferedReader r=new BufferedReader(new FileReader(oc.getSelectedFile()))){
                        area.read(r,null);
                    }catch(IOException ex){ex.printStackTrace();}
                } break;
            case "Save":
                JFileChooser sc=new JFileChooser();
                if(sc.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){
                    try(BufferedWriter w=new BufferedWriter(new FileWriter(sc.getSelectedFile()))){
                        area.write(w);
                    }catch(IOException ex){ex.printStackTrace();}
                } break;
            case "Print":
                try{area.print();}catch(Exception ex){ex.printStackTrace();}
                break;
            case "Exit": System.exit(0); break;
            case "Copy": area.copy(); break;
            case "Paste": area.paste(); break;
            case "Cut": area.cut(); break;
            case "Select All": area.selectAll(); break;
            case "Help":
                JOptionPane.showMessageDialog(this,"Simple Java Notepad","Help",JOptionPane.INFORMATION_MESSAGE);
                break;
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(Notepad::new);
    }
}

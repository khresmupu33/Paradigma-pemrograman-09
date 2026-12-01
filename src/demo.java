// Khresna 2572032
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class demo extends JFrame {
    private final JPanel container;
    private final JTextArea txtOuput;
    private final JFileChooser chooser;
    private final JButton button;
    private final JButton button2;
    private final JButton button3;
    private File curentfile;

    public demo()  {
        container=new JPanel();
        txtOuput=new JTextArea();
        chooser=new JFileChooser();
        button=new JButton("Open");
        button2=new JButton("Save");
        button3=new JButton("Save as");
        JScrollPane scrollPane=new JScrollPane(txtOuput);

        button.setBounds(10,10,100,30);
        button2.setBounds(120,10,100,30);
        button3.setBounds(230,10,100,30);
        scrollPane.setBounds(10,45,760,450);

        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        txtOuput.setEditable(true);
        txtOuput.setWrapStyleWord(true);
        txtOuput.setLineWrap(true);
        button.addActionListener(e -> {chooser.showOpenDialog(container);
            File file=chooser.getSelectedFile();
            if(file!=null&&Files.exists(file.toPath())&&Files.isRegularFile(file.toPath())){
                try{
                    txtOuput.setText(Files.readString(file.toPath()));
                } catch (IOException ex) {
                    txtOuput.setText(ex.getMessage());
                }
            }
        });
        button2.addActionListener(e -> {
            if (curentfile!=null){
                try{
                    Files.writeString(curentfile.toPath(),txtOuput.getText());
                }catch (IOException ex)  {
                    txtOuput.setText(ex.getMessage());
                }
            } else{
                int result=chooser.showSaveDialog(container);
                if(result==JFileChooser.APPROVE_OPTION){
                    File targetFile=chooser.getSelectedFile();
                    if(targetFile!=null){
                        curentfile=targetFile;
                        try{
                            Files.writeString(curentfile.toPath(),txtOuput.getText());
                        }catch (IOException ex)  {
                            txtOuput.setText(ex.getMessage());
                        }
                    }
                }
            }
        });
        button3.addActionListener(e -> {
            int result=chooser.showSaveDialog(container);
            if(result==JFileChooser.APPROVE_OPTION){
                File targetFile=chooser.getSelectedFile();
                if(targetFile!=null){
                    curentfile=targetFile;
                    try{
                        Files.writeString(curentfile.toPath(),txtOuput.getText());
                    }catch (IOException ex)  {
                        txtOuput.setText(ex.getMessage());
                    }
                }
            }
        });
        container.setLayout(null);
        container.add(button);
        container.add(button2);
        container.add(button3);
        container.add(scrollPane);
        this.add(container);

    }

    public static void main(String[] args) {
        try{
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (UnsupportedLookAndFeelException | ClassNotFoundException|InstantiationException|IllegalAccessException e) {
            System.out.printf(e.getMessage());
        }
        demo frame=new demo();
        frame.setTitle("file io");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800,550);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }


}

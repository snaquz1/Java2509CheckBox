import javax.swing.*;
import java.awt.event.*;

public class DLG extends JDialog {
    private JPanel contentPane;
    private JCheckBox CHBWord;
    private JCheckBox CHBExcel;
    private JCheckBox CHBPwrPnt;


    public DLG() {
        Runtime rt = Runtime.getRuntime();
        setContentPane(contentPane);
        setModal(true);

        // call onCancel() when cross is clicked
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                onCancel();
            }
        });

        // call onCancel() on ESCAPE
        contentPane.registerKeyboardAction(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                onCancel();
            }
        }, KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), JComponent.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT);
        CHBWord.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    rt.exec("C:/Program Files/Microsoft Office/root/Office16/WINWORD.EXE");
                }catch (Exception exc){}
            }
        });
        CHBExcel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    rt.exec("C:/Program Files/Microsoft Office/root/Office16/EXCEL.EXE");
                }catch (Exception exc){}
            }
        });
        CHBPwrPnt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    rt.exec("C:/Program Files/Microsoft Office/root/Office16/POWERPNT.EXE");
                }catch (Exception exc){}
            }
        });
    }

    private void onOK() {
        // add your code here
        dispose();
    }

    private void onCancel() {
        // add your code here if necessary
        dispose();
    }

    public static void main(String[] args) {
        DLG dialog = new DLG();
        dialog.pack();
        dialog.setVisible(true);
        System.exit(0);
    }
}

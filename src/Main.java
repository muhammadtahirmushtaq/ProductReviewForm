import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class ProductReview extends JFrame implements ActionListener{
    JTextField txtname,txtid;
    JCheckBox chnew,chRefurbished;
    JTextArea txtReview,txtoutput;
    JButton btnclear,btnsubmit;

    ProductReview(){
        setTitle("product review form");
        setSize(500,500);
        setLayout(new FlowLayout());

        txtname=new JTextField(9);
        add(new JLabel(" Name "));
        add(txtname);

        txtid=new JTextField(9);
        add(new JLabel(" ID "));
        add(txtid);

        add(new JLabel("Product Condition:"));
        chnew=new JCheckBox("New");
        chRefurbished=new JCheckBox("Refurbished");
        add(chRefurbished);
        add(chnew);

        add(new JLabel("Customer Review"));
        txtReview=new JTextArea(5,20);
        add(new JScrollPane(txtReview));

        btnsubmit=new JButton("submit");
        btnclear=new JButton("clear");
        add(btnsubmit);
        add(btnclear);

        txtoutput=new JTextArea(8,40);
        txtoutput.setEditable(false);
        add(new JScrollPane(txtoutput));

        btnsubmit.addActionListener(this);
        btnclear.addActionListener(this);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent e) {

        try {
            if (e.getSource() == btnsubmit) {

                if (txtname.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "name is requried");
                    return;
                }
                if (txtid.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "id is requried");
                    return;
                }
                if (!chnew.isSelected() && !chRefurbished.isSelected()) {
                    JOptionPane.showMessageDialog(this, "slect at least one condition");
                    return;
                }
                if (txtReview.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "plese submit your review");
                    return;
                }
                String condition = "";
                if (chnew.isSelected())
                    condition += "new";
                if (chRefurbished.isSelected())
                    condition += "Refurbished";
                txtoutput.setText("Product Name: " + txtname.getText() + "\n" +
                        "Product ID: " + txtid.getText() + "\n" +
                        "Product Condition: " + condition + "\n" +
                        "Customer Review:\n" + txtReview.getText()
                );

            }
            if (e.getSource() == btnclear) {
                txtname.setText("");
                txtid.setText("");
                txtReview.setText("");
                txtoutput.setText("");
                chnew.setSelected(false);
                chnew.setSelected(false);

            }


        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Unexpected Error Occurred: " + ex.getMessage());
        }
    }
    public static void main(String[] args){
        new ProductReview();
    }
}
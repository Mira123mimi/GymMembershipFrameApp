
package za.ac.tut.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.TitledBorder;

public class GymMembershipFrame extends JFrame
{
   //panels
    private JPanel headingPnl;
    private JPanel clientPnl;
    private JPanel namePnl;
    private JPanel surnamePnl;
    private JPanel idnoPnl;
    private JPanel genderPnl;
    private JPanel contractsPnl;
    private JPanel personalTrainerOptionPnl;
    private JPanel membershipPnl;
    private JPanel commentsPnl;
    private JPanel btnPnl;
    private JPanel headingClientCombinedPnl;
    private JPanel membershipCommentsCombinedPnl;
    private JPanel mainPnl;
    
    //labels
    private JLabel headingLbl;
    private JLabel nameLbl;
    private JLabel surnameLbl;
    private JLabel idnoLbl;
    private JLabel genderLbl;
    private JLabel personalTrainerLbl;
    private JLabel cotractTypeLbl;
    
    //textfields
    private JTextField nameTxtFld;
    private JTextField surnameTxtFld;
    private JTextField idnoTxtFld;
    
    //combobox
    private JComboBox genderComboBox;
    
    //radio buttons
    private JRadioButton monthToMonthRadBtn;
    private JRadioButton sixMonthRadBtn;
    private JRadioButton annualRadBtn;
    
    //check box
    private JCheckBox personalTrainerChkBx;
    
    //buttongroup
    private ButtonGroup btnGrp;
    
    //textarea
    private JTextArea commentsArea;
    
    //scrollpane
    private JScrollPane scrollableTxtArea;
    
    //private button
    private JButton applyBtn;
    
    //construct the gui
    public GymMembershipFrame()
    {
        setTitle("Gym membership");
        setSize(500, 550);
        
        //Create panels
        headingPnl = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        clientPnl = new JPanel(new GridLayout(4,1,1,1));
        clientPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1)));
        
        namePnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        surnamePnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        idnoPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        contractsPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        personalTrainerOptionPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        membershipPnl = new JPanel(new GridLayout(2,1,1,1));
        membershipPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1)));
        
        commentsPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        btnPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headingClientCombinedPnl = new JPanel(new BorderLayout());
        membershipCommentsCombinedPnl = new JPanel(new BorderLayout()); 
        mainPnl = new JPanel(new BorderLayout()); 
        
        //create labels
        headingLbl = new JLabel("Membership form");
        headingLbl.setFont(new Font(Font.SANS_SERIF, Font.ITALIC + Font.BOLD,20));
        headingLbl.setForeground(Color.BLUE);
        headingLbl.setBorder(new SoftBevelBorder(SoftBevelBorder.RAISED));
        
        nameLbl = new JLabel("Name:    ");
        surnameLbl = new JLabel("Surnane:    ");
        idnoLbl = new JLabel("Id no:    ");
        genderLbl = new JLabel("Gender:    ");
        cotractTypeLbl = new JLabel("Type of contract:    ");
        personalTrainerLbl = new JLabel("Select the checkbox if you need a personal trainer ");
        
        //create textfields
       nameTxtFld = new JTextField(10);
       surnameTxtFld = new JTextField(10);
       idnoTxtFld = new JTextField(10);
       
       //create combobox
       genderComboBox = new JComboBox();
       genderComboBox.addItem("Male");
       genderComboBox.addItem("Female");
       
       //create radio buttons
       monthToMonthRadBtn = new JRadioButton("Month-to-month");
       sixMonthRadBtn = new JRadioButton("Six months");
       annualRadBtn = new JRadioButton("Annual");
       
       //create check box
       personalTrainerChkBx = new JCheckBox();
       
       //create button group
       btnGrp = new ButtonGroup();
       btnGrp.add(monthToMonthRadBtn);
       btnGrp.add(sixMonthRadBtn);
       btnGrp.add(annualRadBtn);
       
       //create text area
       commentsArea = new JTextArea(20,40);
       commentsArea.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1), "Comments"));
       
       scrollableTxtArea = new JScrollPane(commentsArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
       
       //create button
       applyBtn = new JButton("Apply");
       
       //add components to panel
       headingPnl.add(nameLbl);
       
       namePnl.add(nameLbl);
       namePnl.add(nameTxtFld);
       
       surnamePnl.add(surnameLbl);
       surnamePnl.add(surnameTxtFld);
       
        idnoPnl.add(idnoLbl);
        idnoPnl.add(idnoTxtFld);
        
        genderPnl.add(genderLbl);
        genderPnl.add(genderComboBox);
        
        clientPnl.add(namePnl);
        clientPnl.add(surnamePnl);
        clientPnl.add(idnoPnl);
        clientPnl.add(genderPnl);
        
        headingClientCombinedPnl.add(headingPnl, BorderLayout.NORTH);
        headingClientCombinedPnl.add(clientPnl, BorderLayout.CENTER);
        
        contractsPnl.add(cotractTypeLbl);
        contractsPnl.add(monthToMonthRadBtn);
        contractsPnl.add(sixMonthRadBtn);
        contractsPnl.add(annualRadBtn);
        
        personalTrainerOptionPnl.add(personalTrainerLbl);
        personalTrainerOptionPnl.add(personalTrainerChkBx);
        
        membershipPnl.add(contractsPnl);
        membershipPnl.add(personalTrainerOptionPnl);
        
        commentsPnl.add(scrollableTxtArea);
        
        membershipCommentsCombinedPnl.add(monthToMonthRadBtn, BorderLayout.NORTH);
        membershipCommentsCombinedPnl.add(commentsPnl, BorderLayout.CENTER);
        
        btnPnl.add(applyBtn);
        
        mainPnl.add(headingClientCombinedPnl,BorderLayout.NORTH);
        mainPnl.add(membershipCommentsCombinedPnl,BorderLayout.CENTER);
        mainPnl.add(btnPnl,BorderLayout.SOUTH);
        
        add(mainPnl);
        
        pack();
        setVisible(true);


        
       
       
        
        
    }
    
    
}

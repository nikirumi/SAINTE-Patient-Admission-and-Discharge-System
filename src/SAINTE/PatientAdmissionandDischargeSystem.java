package SAINTE;

import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author VELASCO, Ivan Jethro V.
 * @author CHICO, Ken D.L
 * @author MACABENTA, Laarnie R.
 *
 */

class HeaderColor extends DefaultTableCellRenderer {

    //This class is for jTable Designs
    
    public HeaderColor() {
        setOpaque(true);
    }

    public Component getTableCellRendererComponent(JTable table, Object value, boolean selected, boolean focused, int row, int column) {
        
        super.getTableCellRendererComponent(table, value, selected, focused, row, column);

        setBackground(new java.awt.Color(138, 9, 23));
        setForeground(new java.awt.Color(255, 255, 255));
        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setOpaque(false);

        //You can change the jTable Design by using this method
        return this;
        
    }

}

public class PatientAdmissionandDischargeSystem extends javax.swing.JFrame {

    String readmitPatientID, ra_FName, ra_MName, ra_LName, ra_Sex, ra_ContactNumber, ra_DateOfBirth, ra_Province, ra_CityOrMunicipality, ra_Street, ra_Barangay,
    selectdate;
    Timer t;
    SimpleDateFormat st;
    boolean clearCheck, ecCheck;

    ////////////////////////////////////////////// CONSTRUCTOR //////////////////////////////////////////////
    
    public PatientAdmissionandDischargeSystem() {
        
        initComponents();
        initComponents2();
        
        setIconImage (Toolkit.getDefaultToolkit().getImage(getClass().getResource("sainte logo real.png")));
        curDateTime();           
        
    }
    
    /////////////////////////////////////////////////////////////////////////////////////////////////////////

    private void initComponents2() {
        
        //UI Components
        
        Dashboard.setOpaque(false);
        Admission.setOpaque(false);
        Discharge.setOpaque(false);
        listofDoctors.setOpaque(false);
        Nurses.setOpaque(false);
        Admit_Patient.setOpaque(false);
        listofPatients.setOpaque(false);
        rooms.setOpaque(false);
        jPanel4.setOpaque(false);
        doctorListBG.setOpaque(false);
        jScrollPane1.setVisible(true);
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(20);

        redHoverSetVisibleAllFalse();
        txtHoverSetVisibleAllFalse();
        redHover1.setVisible(true);

        tfSEARCH_Ad.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSEARCH_Ad.setForeground(Color.GRAY);
        tfSEARCH_Ad.setText("Search Admission or Patient ID");

        tfSEARCH_Pat.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSEARCH_Pat.setForeground(Color.GRAY);
        tfSEARCH_Pat.setText("Search Patient ID");
        
        tfSEARCH_EMC.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSEARCH_EMC.setForeground(Color.GRAY);
        tfSEARCH_EMC.setText("Search Patient ID");
        
        tfSEARCH_Ass.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSEARCH_Ass.setForeground(Color.GRAY);
        tfSEARCH_Ass.setText("Search Assistance Code, Nurse, or Patient ID");
        
        clearTf();
        clearDbBtnHover();

        tbNURSES.getTableHeader().setBackground(new Color(138, 9, 23));
        tbNURSES.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbNURSES.setRowHeight(28);
        tbNURSES.setDefaultEditor(Object.class, null);
        
        tbADMISSION.getTableHeader().setBackground(new Color(138, 9, 23));
        tbADMISSION.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbADMISSION.setRowHeight(28);
        tbADMISSION.setDefaultEditor(Object.class, null);
        
        tbASSISTANCE.getTableHeader().setBackground(new Color(138, 9, 23));
        tbASSISTANCE.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbASSISTANCE.setRowHeight(28);
        tbASSISTANCE.setDefaultEditor(Object.class, null);
        
        tbDISCHARGE.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDISCHARGE.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDISCHARGE.setRowHeight(28);
        tbDISCHARGE.setDefaultEditor(Object.class, null);
        
        tbPATIENTS.getTableHeader().setBackground(new Color(138, 9, 23));
        tbPATIENTS.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbPATIENTS.setRowHeight(28);
        tbPATIENTS.setDefaultEditor(Object.class, null);
        
        tbEMCONTACT.getTableHeader().setBackground(new Color(138, 9, 23));
        tbEMCONTACT.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbEMCONTACT.setRowHeight(28);
        tbEMCONTACT.setDefaultEditor(Object.class, null);
        
        tbDR.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDR.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDR.setRowHeight(28);
        tbDR.setDefaultEditor(Object.class, null);
        
        tbDBR.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDBR.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDBR.setRowHeight(28);
        tbDBR.setDefaultEditor(Object.class, null);
        
        tbSR.getTableHeader().setBackground(new Color(138, 9, 23));
        tbSR.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbSR.setRowHeight(28);
        tbSR.setDefaultEditor(Object.class, null);
        
        tbQR.getTableHeader().setBackground(new Color(138, 9, 23));
        tbQR.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbQR.setRowHeight(28);
        tbQR.setDefaultEditor(Object.class, null);
        
        tbDoc1.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc1.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc1.setRowHeight(28);
        tbDoc1.setDefaultEditor(Object.class, null);
        
        tbDoc2.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc2.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc2.setRowHeight(28);
        tbDoc2.setDefaultEditor(Object.class, null);
        
        tbDoc3.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc3.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc3.setRowHeight(28);
        tbDoc3.setDefaultEditor(Object.class, null);
        
        tbDoc4.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc4.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc4.setRowHeight(28);
        tbDoc4.setDefaultEditor(Object.class, null);
        
        tbDoc5.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc5.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc5.setRowHeight(28);
        tbDoc5.setDefaultEditor(Object.class, null);
        
        tbDoc6.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc6.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc6.setRowHeight(28);
        tbDoc6.setDefaultEditor(Object.class, null);
        
        tbDoc7.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc7.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc7.setRowHeight(28);
        tbDoc7.setDefaultEditor(Object.class, null);
        
        tbDoc8.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc8.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc8.setRowHeight(28);
        tbDoc8.setDefaultEditor(Object.class, null);
        
        tbDoc9.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc9.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc9.setRowHeight(28);
        tbDoc9.setDefaultEditor(Object.class, null);
        
        tbDoc10.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc10.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc10.setRowHeight(28);
        tbDoc10.setDefaultEditor(Object.class, null);
        
        tbDoc11.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc11.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc11.setRowHeight(28);
        tbDoc11.setDefaultEditor(Object.class, null);
        
        tbDoc12.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc12.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc12.setRowHeight(28);
        tbDoc12.setDefaultEditor(Object.class, null);
        
        tbDoc13.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc13.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc13.setRowHeight(28);
        tbDoc13.setDefaultEditor(Object.class, null);
        
        tbDoc14.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc14.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc14.setRowHeight(28);
        tbDoc14.setDefaultEditor(Object.class, null);
        
        tbDoc15.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc15.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc15.setRowHeight(28);
        tbDoc15.setDefaultEditor(Object.class, null);
        
        tbDoc16.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc16.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc16.setRowHeight(28);
        tbDoc16.setDefaultEditor(Object.class, null);
        
        tbDoc17.getTableHeader().setBackground(new Color(138, 9, 23));
        tbDoc17.getTableHeader().setDefaultRenderer(new HeaderColor());
        tbDoc17.setRowHeight(28);
        tbDoc17.setDefaultEditor(Object.class, null);
        
        confirmBtnGrayHover.setVisible(false);
        readmitBtnHover.setVisible (false);
        clearBtnHover.setVisible(false);
        confirmBtnHover.setVisible(false);
        dischargeHover.setVisible(false);
        logoutBtnHover.setVisible(false);
        
        tfE_FIRSTNAME.setFocusable(false);
        tfE_MIDDLENAME.setFocusable(false);
        tfE_LASTNAME.setFocusable(false);
        tfE_RELATIONSHIP.setFocusable(false);
        tfE_CONTACTNUMBER.setFocusable(false);
        
        tfE_FIRSTNAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfE_MIDDLENAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfE_LASTNAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfE_RELATIONSHIP.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfE_CONTACTNUMBER.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        
        tfSELECTEDAD.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSELECTEDPID.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSELECTEDFN.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSELECTEDMN.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSELECTEDLN.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        
        spDoc1.setBorder(null);
        spDoc2.setBorder(null);
        spDoc3.setBorder(null);
        spDoc4.setBorder(null);
        spDoc5.setBorder(null);
        spDoc6.setBorder(null);
        spDoc7.setBorder(null);
        spDoc8.setBorder(null);
        spDoc9.setBorder(null);
        spDoc10.setBorder(null);
        spDoc11.setBorder(null);
        spDoc12.setBorder(null);
        spDoc13.setBorder(null);
        spDoc14.setBorder(null);
        spDoc15.setBorder(null);
        spDoc16.setBorder(null);
        spDoc17.setBorder(null);
        
        jScrollPane2.setBorder(null);
        jScrollPane3.setBorder(null);
        jScrollPane4.setBorder(null);
        JScrollPane3.setBorder(null);
        JScrollPane4.setBorder(null);
        JScrollPane5.setBorder(null);
        jScrollPane6.setBorder(null);
        jScrollPane7.setBorder(null);
        jScrollPane8.setBorder(null);
        jScrollPane9.setBorder(null); 
        
    }
    
    private void redHoverSetVisibleAllFalse() {
        
        redHover1.setVisible(false);
        redHover2.setVisible(false);
        redHover3.setVisible(false);
        redHover4.setVisible(false);
        redHover5.setVisible(false);
        redHover6.setVisible(false);
        redHover7.setVisible(false);
        redHover8.setVisible(false);
        
    }

    private void txtHoverSetVisibleAllFalse() {
        
        txtHover1.setVisible(false);
        txtHover2.setVisible(false);
        txtHover3.setVisible(false);
        txtHover4.setVisible(false);
        txtHover5.setVisible(false);
        txtHover6.setVisible(false);
        txtHover7.setVisible(false);
        txtHover8.setVisible(false);
        
    }

    private void clearDbBtnHover() {

        dbAdmitaPatientHover.setVisible(false);
        dbDischargePatientHover.setVisible(false);
        dbDoctorsListsHover.setVisible(false);
        dbPatientRecordsHover.setVisible(false);
        dbNurseListsHover.setVisible(false);
        dbRoomsbtnHover.setVisible(false);
        dbPatientsbtnHover.setVisible(false);

    }

    private void clearTf() {

        tfFIRSTNAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfFIRSTNAME.setForeground(Color.GRAY);
        tfFIRSTNAME.setText("Enter First Name");

        tfMIDDLENAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfMIDDLENAME.setForeground(Color.GRAY);
        tfMIDDLENAME.setText("Enter Middle Name");

        tfLASTNAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfLASTNAME.setForeground(Color.GRAY);
        tfLASTNAME.setText("Enter Last Name");

        tfSEX.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSEX.setForeground(Color.GRAY);
        tfSEX.setText("Enter Sex (M/F)");

        tfCONTACTNUMBER.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfCONTACTNUMBER.setForeground(Color.GRAY);
        tfCONTACTNUMBER.setText("Enter Contact Number");

        tfDATEOFBIRTH.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfDATEOFBIRTH.setForeground(Color.GRAY);
        tfDATEOFBIRTH.setText("Enter Date of Birth");

        tfPROVINCE.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfPROVINCE.setForeground(Color.GRAY);
        tfPROVINCE.setText("Enter Province");

        tfCITYORMUNICIPALITY.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfCITYORMUNICIPALITY.setForeground(Color.GRAY);
        tfCITYORMUNICIPALITY.setText("Enter City or Municipality");

        tfSTREET.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfSTREET.setForeground(Color.GRAY);
        tfSTREET.setText("Enter Street");

        tfBARANGAY.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfBARANGAY.setForeground(Color.GRAY);
        tfBARANGAY.setText("Enter Barangay");  
        
        tfDIAGNOSIS.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
        tfDIAGNOSIS.setForeground(Color.GRAY);
        tfDIAGNOSIS.setText("Enter Diagnosis");

    }

    /*
    
     * Timers were used for the text hover (sidebar buttons) to appear once 
     * the mouse cursor is inside the button for a specific amount of time.
    
     */
    
    Timer timer1 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover1.setVisible(true);
            timer1.stop();
        }
    });
    
    Timer timer2 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover2.setVisible(true);
            timer2.stop();
        }
    });

    Timer timer3 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover3.setVisible(true);
            timer3.stop();
        }
    });

    Timer timer4 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover4.setVisible(true);
            timer4.stop();
        }
    });

    Timer timer5 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover5.setVisible(true);
            timer5.stop();
        }
    });

    Timer timer6 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover6.setVisible(true);
            timer6.stop();
        }
    });

    Timer timer7 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover7.setVisible(true);
            timer7.stop();
        }
    });

    Timer timer8 = new Timer(500, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            txtHover8.setVisible(true);
            timer8.stop();
        }
    });
    
    private void timerStop() {
        
        /*
        
         * This method is used for stopping the timers once
         * they have displayed the text hover for sidebar 
         * buttons.
        
         */
        
        timer1.stop();
        timer2.stop();
        timer3.stop();
        timer4.stop();
        timer5.stop();
        timer6.stop();
        timer7.stop();
        timer8.stop();
        
    }

    ////////////////////////////////////////////////////////////
    
    private boolean maxPatientDisplay() {

        /*
        
         * This method is used for displaying a JOptionPane Error Message if the admin
         * attempts to admit another patient while the Hospital's full capacity is reached. 
        
         */
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            res = st.executeQuery("SELECT COUNT(AdmissionStatus) as 'Total' from dbo.ADMISSION where AdmissionStatus = 'A'");

            int count = 0;

            while (res.next()) {

                count = res.getInt("Total");

            }

            if (count == 50) {

                JOptionPane.showMessageDialog(null, "The Hospital has already reached its maximum capacity.", "ERROR: Max Patient", JOptionPane.ERROR_MESSAGE);
                return true;

            } 
            
            else {
                return false;
            }

        } 
        
        catch (Exception e) {
            System.out.println("Method maxPatientDisplay() problem: \n" + e);
        }

        return false;
        
    }

    private String generatePatientID() {

        /*
        
         * This method auto-generates a Patient ID.
        
         */
        
        int value = 0;
        String generatedPatientID = "";

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            res = st.executeQuery("SELECT TOP 1 Patient_ID from dbo.Patient ORDER BY Patient_ID DESC");

            if (res != null) {

                while (res.next()) {

                    String temp = res.getString("Patient_ID");
                    value = Integer.parseInt(temp.replaceAll("[^0-9]", ""));

                }
                
                value++;
                
                if (value >= 1 && value <= 9) {

                    generatedPatientID = "P-0000" + String.valueOf(value);

                } 
                
                else if (value >= 10 && value <= 99) {

                    generatedPatientID = "P-000" + String.valueOf(value);

                }
                
                else if (value >= 100 && value <= 999) {

                    generatedPatientID = "P-00" + String.valueOf(value);

                }
                
                else if (value >= 1000 && value <= 9999) {

                    generatedPatientID = "P-0" + String.valueOf(value);

                }  
                
                else if (value >= 10000 && value <= 99999) {

                    generatedPatientID = "P-" + String.valueOf(value);

                }
                
            } 
            
            else {

                generatedPatientID = "P-00001"; //First default value

            }

        } 
        
        catch (Exception e) {
            System.out.println("Method generatePatientID problem: \n" + e);
        }

        return generatedPatientID;

    }

    private String generateAdmissionID() {

        /*
        
         * This method auto-generates an Admission ID.
        
         */
        
        int value = 0;
        String generatedAdmissionID = "";

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            res = st.executeQuery("SELECT TOP 1 AdmissionID from dbo.Admission ORDER BY AdmissionID DESC");

            if (res != null) {

                while (res.next()) {

                    String temp = res.getString("AdmissionID");
                    value = Integer.parseInt(temp.replaceAll("[^0-9]", ""));

                }
                
                value++;
                
                if (value >= 1 && value <= 9) {

                    generatedAdmissionID = "A-000" + String.valueOf(value);

                } 
                
                else if (value >= 10 && value <= 99) {

                    generatedAdmissionID = "A-00" + String.valueOf(value);

                } 
                
                else if (value >= 100 && value <= 999) {

                    generatedAdmissionID = "A-0" + String.valueOf(value);

                }
                
                else if (value >= 1000 && value <= 9999) {

                    generatedAdmissionID = "A-" + String.valueOf(value);

                }
                
            } 
            
            else {
                generatedAdmissionID = "A-0001";
            }

        } 
        
        catch (Exception e) {
            System.out.println("Method generateAdmissionID problem: \n" + e);
        }

        return generatedAdmissionID;

    }

    private String bedPicker() {

        /*
        
         * This method assigns an available bed from a room.
        
         */
        
        int value = 0;
        String bedIDPicker = "";

        try {

            bedData bData = new bedData();
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            //res = st.executeQuery ("SELECT TOP 1 AdmissionID from dbo.Admission ORDER BY AdmissionID DESC");
            String room = (String) cbROOMID.getSelectedItem();

            String bedQuery = "SELECT TOP 1 BedID from Bed WHERE RoomID = '" + room + "' and BedStatus = 'A'";
            res = st.executeQuery(bedQuery);
            res.next();
            bedIDPicker = res.getString("BedID");
            
        } 
        
        catch (Exception e) {
            System.out.println("Method bedPicker() problem: \n" + e);
        }

        return bedIDPicker;

    }
    
    private String generateAssistanceCode() {

        /*
        
         * This method auto-generates an Assistance Code.
        
         */
        
        int value = 0;
        String generatedAssistanceCode = "";

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            res = st.executeQuery("SELECT TOP 1 AssistanceCode from dbo.Assistance ORDER BY AssistanceCode DESC");

            if (res != null) {

                while (res.next()) {

                    String temp = res.getString("AssistanceCode");
                    value = Integer.parseInt(temp.replaceAll("[^0-9]", ""));

                }
                
                value++;
                
                if (value >= 1 && value <= 9) {

                    generatedAssistanceCode = "AC-00" + String.valueOf(value);

                } 
                
                else if (value >= 10 && value <= 99) {

                    generatedAssistanceCode = "AC-0" + String.valueOf(value);

                } 
                
                else if (value >= 100 && value <= 999) {

                    generatedAssistanceCode = "AC-" + String.valueOf(value);

                }
                
            } 
            
            else {
                generatedAssistanceCode = "AC-001";
            }

        } 
        
        catch (Exception e) {
            System.out.println("Method generate AssistanceCode problem: \n" + e);
        }

        return generatedAssistanceCode;

    }

    private void formWindowGainedFocus(java.awt.event.WindowEvent evt) {
        this.requestFocusInWindow();
    }
    
    private boolean patientvalueRequired() {
        
        Date currentDate = new Date();
        
        try {
        
        if (dcBIRTHDATE.getDate().after(currentDate) || dcBIRTHDATE.getDate() == null ) {
            
            JOptionPane.showMessageDialog (null, "Please enter a valid Birthdate.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
            
        }
        
        if (tfFIRSTNAME.getText().equals("Enter First Name") || tfLASTNAME.getText().equals("Enter Last Name")
                || tfSEX.getText().equals("Enter Sex (M/F)") || tfCONTACTNUMBER.getText().equals("Enter Contact Number")
                || dcBIRTHDATE.getDate()==null || tfPROVINCE.getText().equals("Enter Province")
                || tfCITYORMUNICIPALITY.getText().equals("Enter City or Municipality") || tfDIAGNOSIS.getText().equals("Enter Diagnosis")) {

            JOptionPane.showMessageDialog(null, "Please enter Patient information on required fields (*)", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
            return false;

        } 

        return true;
        
        }
        
        catch (Exception e) {
            
            JOptionPane.showMessageDialog(null, "Please enter Patient information on required fields (*)", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
            return false;
            
        }
        
    }

    private boolean readmitChecker(String pID) {

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            //
            res = st.executeQuery("SELECT COUNT (AdmissionStatus) as countStatus from dbo.Admission WHERE Patient_ID = '" + readmitPatientID + "'");
            res.next();
            int count1 = res.getInt("countStatus");

            res = st.executeQuery("SELECT AdmissionStatus as countStatus from Admission Where Patient_ID = '" + readmitPatientID + "'");
            List<String> admissionStatus = new ArrayList<String>();

            while (res.next()) {

                admissionStatus.add(res.getString(1));

            }

            for (int x = 0; x < count1; x++) {

                String temp = admissionStatus.get(x);

                if (temp.equals("A")) {

                    return false;

                }

            }
            //

            res = st.executeQuery("SELECT COUNT (Patient_ID ) as countRecord from dbo.Admission WHERE AdmissionStatus = 'D'");
            res.next();
            int count = res.getInt("countRecord");

            res = st.executeQuery("SELECT Patient_ID from dbo.Admission WHERE AdmissionStatus = 'D'");
            List<String> existingPatientList = new ArrayList<String>();

            while (res.next()) {

                existingPatientList.add(res.getString(1));

            }

            for (int x = 0; x < count; x++) {

                String temp = existingPatientList.get(x);

                if (temp.equals(pID)) {

                    return true;

                }

            }

        } 
        
        catch (Exception e) {
            System.out.println("Method readmitChecker() problem: \n"+ e + "\n");
        }
        
        return false;

    }

    private boolean emergencyContactChecker() {

        if (tfE_FIRSTNAME.getText().equalsIgnoreCase("Enter First Name") || (tfE_LASTNAME.getText().equalsIgnoreCase("Enter Last Name"))
                || tfE_CONTACTNUMBER.getText().equalsIgnoreCase("Enter Contact Number") || tfE_RELATIONSHIP.getText().equalsIgnoreCase("Enter Relationship to Patient")) {

            JOptionPane.showMessageDialog(null, "Please complete all the required fields.");
            return false;
        }

        return true;
    }

    
    public void curDateTime() {
        
        /*
        
         * This method is used for displaying current date and time.
        
         */
        
        //DATE
        Date d = new Date();        
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM, yyyy   |");
        
        String dd = sdf.format(d);
        curDate.setText(dd);
        
        //TIME
        
        t = new Timer(0, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody 
            
                Date dt = new Date();
                
                st = new SimpleDateFormat("hh:mm:ss a");
                
                String tt = st.format(dt);
                curTime.setText(tt);
                
            }
        });
        
        t.start();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        dashboard = new javax.swing.JPanel();
        logoutBtnHover = new javax.swing.JLabel();
        logoutBtn = new javax.swing.JButton();
        dashboard_btn = new javax.swing.JButton();
        doctor_btn = new javax.swing.JButton();
        discharge_btn = new javax.swing.JButton();
        a_list_btn = new javax.swing.JButton();
        nurse_btn = new javax.swing.JButton();
        admit_btn = new javax.swing.JButton();
        patient_btn = new javax.swing.JButton();
        room_btn = new javax.swing.JButton();
        txtHover8 = new javax.swing.JLabel();
        txtHover7 = new javax.swing.JLabel();
        txtHover6 = new javax.swing.JLabel();
        txtHover5 = new javax.swing.JLabel();
        txtHover4 = new javax.swing.JLabel();
        txtHover3 = new javax.swing.JLabel();
        txtHover2 = new javax.swing.JLabel();
        txtHover1 = new javax.swing.JLabel();
        redHover8 = new javax.swing.JLabel();
        redHover7 = new javax.swing.JLabel();
        redHover6 = new javax.swing.JLabel();
        redHover5 = new javax.swing.JLabel();
        redHover4 = new javax.swing.JLabel();
        redHover3 = new javax.swing.JLabel();
        redHover2 = new javax.swing.JLabel();
        redHover1 = new javax.swing.JLabel();
        sidebar_img = new javax.swing.JLabel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        Dashboard = new javax.swing.JPanel();
        dbPatientsbtnHover = new javax.swing.JLabel();
        dbRoomsbtnHover = new javax.swing.JLabel();
        dbAdmitaPatientHover = new javax.swing.JLabel();
        dbDischargePatientHover = new javax.swing.JLabel();
        dbDoctorsListsHover = new javax.swing.JLabel();
        dbPatientRecordsHover = new javax.swing.JLabel();
        dbNurseListsHover = new javax.swing.JLabel();
        dbRoomsbtn = new javax.swing.JButton();
        dbPatientsbtn = new javax.swing.JButton();
        DbDoctorsLists = new javax.swing.JButton();
        Db_AddPatientBtn = new javax.swing.JButton();
        DBNursebtn = new javax.swing.JButton();
        Db_DischargePatientbtn = new javax.swing.JButton();
        Db_patientRecordBtn = new javax.swing.JButton();
        DashboardTXT = new javax.swing.JLabel();
        Admission = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbADMISSION = new javax.swing.JTable();
        countPatients = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        searchIcon = new javax.swing.JLabel();
        cbSEARCH_Ad = new javax.swing.JComboBox<>();
        tfSEARCH_Ad = new javax.swing.JTextField();
        admissionCount = new javax.swing.JLabel();
        Discharge = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbDISCHARGE = new javax.swing.JTable();
        cbPATIENT_DISCHARGE = new javax.swing.JComboBox<>();
        dischargeHover = new javax.swing.JLabel();
        btnDISCHARGE = new javax.swing.JButton();
        tfSELECTEDAD = new javax.swing.JTextField();
        tfSELECTEDFN = new javax.swing.JTextField();
        tfSELECTEDMN = new javax.swing.JTextField();
        tfSELECTEDLN = new javax.swing.JTextField();
        dischargePatientInfoCard = new javax.swing.JLabel();
        tfSELECTEDPID = new javax.swing.JTextField();
        dischargeTxt = new javax.swing.JLabel();
        listofDoctors = new javax.swing.JPanel();
        doctorTXT = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel4 = new javax.swing.JPanel();
        spDoc17 = new javax.swing.JScrollPane();
        tbDoc17 = new javax.swing.JTable();
        spDoc16 = new javax.swing.JScrollPane();
        tbDoc16 = new javax.swing.JTable();
        spDoc15 = new javax.swing.JScrollPane();
        tbDoc15 = new javax.swing.JTable();
        spDoc14 = new javax.swing.JScrollPane();
        tbDoc14 = new javax.swing.JTable();
        spDoc13 = new javax.swing.JScrollPane();
        tbDoc13 = new javax.swing.JTable();
        spDoc12 = new javax.swing.JScrollPane();
        tbDoc12 = new javax.swing.JTable();
        spDoc11 = new javax.swing.JScrollPane();
        tbDoc11 = new javax.swing.JTable();
        spDoc10 = new javax.swing.JScrollPane();
        tbDoc10 = new javax.swing.JTable();
        spDoc9 = new javax.swing.JScrollPane();
        tbDoc9 = new javax.swing.JTable();
        spDoc8 = new javax.swing.JScrollPane();
        tbDoc8 = new javax.swing.JTable();
        spDoc7 = new javax.swing.JScrollPane();
        tbDoc7 = new javax.swing.JTable();
        spDoc6 = new javax.swing.JScrollPane();
        tbDoc6 = new javax.swing.JTable();
        spDoc5 = new javax.swing.JScrollPane();
        tbDoc5 = new javax.swing.JTable();
        spDoc4 = new javax.swing.JScrollPane();
        tbDoc4 = new javax.swing.JTable();
        spDoc3 = new javax.swing.JScrollPane();
        tbDoc3 = new javax.swing.JTable();
        spDoc2 = new javax.swing.JScrollPane();
        tbDoc2 = new javax.swing.JTable();
        spDoc1 = new javax.swing.JScrollPane();
        tbDoc1 = new javax.swing.JTable();
        cbDoc17 = new javax.swing.JComboBox<>();
        cbDoc16 = new javax.swing.JComboBox<>();
        cbDoc15 = new javax.swing.JComboBox<>();
        cbDoc14 = new javax.swing.JComboBox<>();
        cbDoc13 = new javax.swing.JComboBox<>();
        cbDoc12 = new javax.swing.JComboBox<>();
        cbDoc11 = new javax.swing.JComboBox<>();
        cbDoc10 = new javax.swing.JComboBox<>();
        cbDoc9 = new javax.swing.JComboBox<>();
        cbDoc8 = new javax.swing.JComboBox<>();
        cbDoc7 = new javax.swing.JComboBox<>();
        cbDoc6 = new javax.swing.JComboBox<>();
        cbDoc5 = new javax.swing.JComboBox<>();
        cbDoc4 = new javax.swing.JComboBox<>();
        cbDoc3 = new javax.swing.JComboBox<>();
        cbDoc2 = new javax.swing.JComboBox<>();
        cbDoc1 = new javax.swing.JComboBox<>();
        doctorListBG = new javax.swing.JLabel();
        Nurses = new javax.swing.JPanel();
        JScrollPane5 = new javax.swing.JScrollPane();
        tbNURSES = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        tbASSISTANCE = new javax.swing.JTable();
        confirmBtnGrayHover = new javax.swing.JLabel();
        ass_btn = new javax.swing.JButton();
        cbNURSEID = new javax.swing.JComboBox<>();
        cbPATIENTID = new javax.swing.JComboBox<>();
        nursesText = new javax.swing.JLabel();
        cbASSTYPE = new javax.swing.JComboBox<>();
        searchIcon1 = new javax.swing.JLabel();
        tfSEARCH_Ass = new javax.swing.JTextField();
        Admit_Patient = new javax.swing.JPanel();
        tfDIAGNOSIS = new javax.swing.JTextField();
        cbADMISSION_TYPE = new javax.swing.JComboBox<>();
        cbROOMID = new javax.swing.JComboBox<>();
        cbDOCTORID = new javax.swing.JComboBox<>();
        tfE_RELATIONSHIP = new javax.swing.JTextField();
        tfE_CONTACTNUMBER = new javax.swing.JTextField();
        tfE_LASTNAME = new javax.swing.JTextField();
        tfE_MIDDLENAME = new javax.swing.JTextField();
        tfE_FIRSTNAME = new javax.swing.JTextField();
        tfBARANGAY = new javax.swing.JTextField();
        tfSTREET = new javax.swing.JTextField();
        tfCITYORMUNICIPALITY = new javax.swing.JTextField();
        jCheckBox1 = new javax.swing.JCheckBox();
        confirmBtnHover = new javax.swing.JLabel();
        confirmBTN = new javax.swing.JButton();
        tfPROVINCE = new javax.swing.JTextField();
        tfDATEOFBIRTH = new javax.swing.JTextField();
        tfCONTACTNUMBER = new javax.swing.JTextField();
        tfSEX = new javax.swing.JTextField();
        tfLASTNAME = new javax.swing.JTextField();
        tfMIDDLENAME = new javax.swing.JTextField();
        tfFIRSTNAME = new javax.swing.JTextField();
        admitBG = new javax.swing.JLabel();
        admitTxtBG = new javax.swing.JLabel();
        readmitBtnHover = new javax.swing.JLabel();
        clearBtnHover = new javax.swing.JLabel();
        readmit_btn = new javax.swing.JButton();
        clear_btn = new javax.swing.JButton();
        listofPatients = new javax.swing.JPanel();
        countPatients2 = new javax.swing.JLabel();
        totalPatients = new javax.swing.JLabel();
        JScrollPane4 = new javax.swing.JScrollPane();
        tbEMCONTACT = new javax.swing.JTable();
        JScrollPane3 = new javax.swing.JScrollPane();
        tbPATIENTS = new javax.swing.JTable();
        cbSEARCH_Pat = new javax.swing.JComboBox<>();
        searchIcon3 = new javax.swing.JLabel();
        searchIcon2 = new javax.swing.JLabel();
        tfSEARCH_EMC = new javax.swing.JTextField();
        tfSEARCH_Pat = new javax.swing.JTextField();
        patientsText = new javax.swing.JLabel();
        emergencycontactsText = new javax.swing.JLabel();
        rooms = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tbDBR = new javax.swing.JTable();
        jScrollPane7 = new javax.swing.JScrollPane();
        tbSR = new javax.swing.JTable();
        jScrollPane8 = new javax.swing.JScrollPane();
        tbQR = new javax.swing.JTable();
        jScrollPane9 = new javax.swing.JScrollPane();
        tbDR = new javax.swing.JTable();
        cbDBR = new javax.swing.JComboBox<>();
        cbQR = new javax.swing.JComboBox<>();
        roomsText = new javax.swing.JLabel();
        roomCards = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        curTime = new javax.swing.JLabel();
        curDate = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dashboard.setPreferredSize(new java.awt.Dimension(1430, 929));
        dashboard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        logoutBtnHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/singoutBtnHover.png"))); // NOI18N
        dashboard.add(logoutBtnHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(1340, 50, -1, -1));

        logoutBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/signoutBtn.png"))); // NOI18N
        logoutBtn.setBorder(null);
        logoutBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logoutBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logoutBtnMouseExited(evt);
            }
        });
        logoutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutBtnActionPerformed(evt);
            }
        });
        dashboard.add(logoutBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1340, 48, -1, -1));

        dashboard_btn.setBackground(new Color (0,0,0,0));
        dashboard_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/dashboardbtn.png"))); // NOI18N
        dashboard_btn.setBorder(null);
        dashboard_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dashboard_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dashboard_btnMouseExited(evt);
            }
        });
        dashboard_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dashboard_btnActionPerformed(evt);
            }
        });
        dashboard.add(dashboard_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 67, -1, -1));

        doctor_btn.setBackground(new Color (0,0,0,0));
        doctor_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/doctorbtn.png"))); // NOI18N
        doctor_btn.setBorder(null);
        doctor_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                doctor_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                doctor_btnMouseExited(evt);
            }
        });
        doctor_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                doctor_btnActionPerformed(evt);
            }
        });
        dashboard.add(doctor_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 375, -1, -1));

        discharge_btn.setBackground(new Color (0,0,0,0));
        discharge_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/heartBtn.png"))); // NOI18N
        discharge_btn.setBorder(null);
        discharge_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                discharge_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                discharge_btnMouseExited(evt);
            }
        });
        discharge_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                discharge_btnActionPerformed(evt);
            }
        });
        dashboard.add(discharge_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 270, -1, -1));

        a_list_btn.setBackground(new Color (0,0,0,0) );
        a_list_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/admissionListbtn.png"))); // NOI18N
        a_list_btn.setBorder(null);
        a_list_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                a_list_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                a_list_btnMouseExited(evt);
            }
        });
        a_list_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                a_list_btnActionPerformed(evt);
            }
        });
        dashboard.add(a_list_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 166, 50, -1));

        nurse_btn.setBackground(new Color (0,0,0,0));
        nurse_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/nursebtn.png"))); // NOI18N
        nurse_btn.setBorder(null);
        nurse_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                nurse_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                nurse_btnMouseExited(evt);
            }
        });
        nurse_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nurse_btnActionPerformed(evt);
            }
        });
        dashboard.add(nurse_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(24, 486, -1, -1));

        admit_btn.setBackground(new Color (0,0,0,0));
        admit_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/admitbtn.png"))); // NOI18N
        admit_btn.setBorder(null);
        admit_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                admit_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                admit_btnMouseExited(evt);
            }
        });
        admit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admit_btnActionPerformed(evt);
            }
        });
        dashboard.add(admit_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 590, 50, 50));

        patient_btn.setBackground(new Color (0,0,0,0));
        patient_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/patientListbtn.png"))); // NOI18N
        patient_btn.setBorder(null);
        patient_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                patient_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                patient_btnMouseExited(evt);
            }
        });
        patient_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                patient_btnActionPerformed(evt);
            }
        });
        dashboard.add(patient_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 700, 50, -1));

        room_btn.setBackground(new Color (0,0,0,0));
        room_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/roomsbtn.png"))); // NOI18N
        room_btn.setBorder(null);
        room_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                room_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                room_btnMouseExited(evt);
            }
        });
        room_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                room_btnActionPerformed(evt);
            }
        });
        dashboard.add(room_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 806, -1, -1));

        txtHover8.setBackground(new Color (0,0,0,0));
        txtHover8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/roomTxt.png"))); // NOI18N
        dashboard.add(txtHover8, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 803, -1, -1));

        txtHover7.setBackground(new Color (0,0,0,0));
        txtHover7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/patientListTxt.png"))); // NOI18N
        dashboard.add(txtHover7, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 700, -1, -1));

        txtHover6.setBackground(new Color (0,0,0,0));
        txtHover6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/admitTxt.png"))); // NOI18N
        dashboard.add(txtHover6, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 598, -1, -1));

        txtHover5.setBackground(new Color (0,0,0,0));
        txtHover5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/listOfNursesTxt.png"))); // NOI18N
        dashboard.add(txtHover5, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 490, -1, -1));

        txtHover4.setBackground(new Color (0,0,0,0));
        txtHover4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/listOfDoctorsTxt.png"))); // NOI18N
        dashboard.add(txtHover4, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 379, -1, -1));

        txtHover3.setBackground(new Color (0,0,0,0));
        txtHover3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/dischargeTxt.png"))); // NOI18N
        dashboard.add(txtHover3, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 273, -1, -1));

        txtHover2.setBackground(new Color (0,0,0,0));
        txtHover2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/admissionListTxtHover.png"))); // NOI18N
        dashboard.add(txtHover2, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 173, -1, -1));

        txtHover1.setBackground(new Color (0,0,0,0));
        txtHover1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/dashboardTxtHover.png"))); // NOI18N
        dashboard.add(txtHover1, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 77, -1, -1));

        redHover8.setBackground(new Color (0,0,0,0));
        redHover8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover8, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 790, 90, 80));

        redHover7.setBackground(new Color (0,0,0,0));
        redHover7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover7, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 683, 90, 80));

        redHover6.setBackground(new Color (0,0,0,0));
        redHover6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover6, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 578, 90, 80));

        redHover5.setBackground(new Color (0,0,0,0));
        redHover5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover5, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 472, 90, 80));

        redHover4.setBackground(new Color (0,0,0,0));
        redHover4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover4, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 363, 90, 80));

        redHover3.setBackground(new Color (0,0,0,0));
        redHover3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover3, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 259, 90, 80));

        redHover2.setBackground(new Color (0,0,0,0));
        redHover2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover2, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 155, 90, 80));

        redHover1.setBackground(new Color (0,0,0,0));
        redHover1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/redHover.png"))); // NOI18N
        dashboard.add(redHover1, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 54, 90, 80));

        sidebar_img.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/dashboard2.png"))); // NOI18N
        dashboard.add(sidebar_img, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 113, -1));

        Dashboard.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        dbPatientsbtnHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new patients button hover.png"))); // NOI18N
        Dashboard.add(dbPatientsbtnHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 575, 380, 340));

        dbRoomsbtnHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new rooms button hover.png"))); // NOI18N
        Dashboard.add(dbRoomsbtnHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, 290, -1));

        dbAdmitaPatientHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new admit patient button hover.png"))); // NOI18N
        Dashboard.add(dbAdmitaPatientHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 250, -1, -1));

        dbDischargePatientHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new discharge button hover.png"))); // NOI18N
        Dashboard.add(dbDischargePatientHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 245, -1, -1));

        dbDoctorsListsHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new doctorsButton Hover.png"))); // NOI18N
        Dashboard.add(dbDoctorsListsHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 573, -1, -1));

        dbPatientRecordsHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new Admission Records Button Hover.png"))); // NOI18N
        Dashboard.add(dbPatientRecordsHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, -1, 330));

        dbNurseListsHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new nurses button hover.png"))); // NOI18N
        Dashboard.add(dbNurseListsHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 740, -1, -1));

        dbRoomsbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new rooms button.png"))); // NOI18N
        dbRoomsbtn.setBorder(null);
        dbRoomsbtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dbRoomsbtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dbRoomsbtnMouseExited(evt);
            }
        });
        dbRoomsbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dbRoomsbtnActionPerformed(evt);
            }
        });
        Dashboard.add(dbRoomsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, 290, -1));

        dbPatientsbtn.setBackground(new Color (0,0,0,0));
        dbPatientsbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new patients button.png"))); // NOI18N
        dbPatientsbtn.setBorder(null);
        dbPatientsbtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dbPatientsbtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dbPatientsbtnMouseExited(evt);
            }
        });
        dbPatientsbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                dbPatientsbtnActionPerformed(evt);
            }
        });
        Dashboard.add(dbPatientsbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 575, 380, 340));

        DbDoctorsLists.setBackground(new Color(0,0,0,0));
        DbDoctorsLists.setForeground(new Color(0,0,0,0));
        DbDoctorsLists.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new doctors Button.png"))); // NOI18N
        DbDoctorsLists.setBorder(null);
        DbDoctorsLists.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DbDoctorsListsMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DbDoctorsListsMouseExited(evt);
            }
        });
        DbDoctorsLists.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DbDoctorsListsActionPerformed(evt);
            }
        });
        Dashboard.add(DbDoctorsLists, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 573, 600, 170));

        Db_AddPatientBtn.setBackground(new Color(0,0,0,0)
        );
        Db_AddPatientBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new admit patient button.png"))); // NOI18N
        Db_AddPatientBtn.setBorder(null);
        Db_AddPatientBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Db_AddPatientBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Db_AddPatientBtnMouseExited(evt);
            }
        });
        Db_AddPatientBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Db_AddPatientBtnActionPerformed(evt);
            }
        });
        Dashboard.add(Db_AddPatientBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 250, 300, 320));

        DBNursebtn.setBackground(new Color(0,0,0,0));
        DBNursebtn.setForeground(new Color(0,0,0,0));
        DBNursebtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new nurses button.png"))); // NOI18N
        DBNursebtn.setBorder(null);
        DBNursebtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                DBNursebtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                DBNursebtnMouseExited(evt);
            }
        });
        DBNursebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DBNursebtnActionPerformed(evt);
            }
        });
        Dashboard.add(DBNursebtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 743, 580, 160));

        Db_DischargePatientbtn.setBackground(new Color(0,0,0,0));
        Db_DischargePatientbtn.setForeground(new Color (0,0,0,0));
        Db_DischargePatientbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new discharge button.png"))); // NOI18N
        Db_DischargePatientbtn.setBorder(null);
        Db_DischargePatientbtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Db_DischargePatientbtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Db_DischargePatientbtnMouseExited(evt);
            }
        });
        Db_DischargePatientbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Db_DischargePatientbtnActionPerformed(evt);
            }
        });
        Dashboard.add(Db_DischargePatientbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(990, 245, 300, 320));

        Db_patientRecordBtn.setBackground(new Color (0,0,0,0));
        Db_patientRecordBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/buttons/newDBbtns/new Admission Records Button 1.png"))); // NOI18N
        Db_patientRecordBtn.setBorder(null);
        Db_patientRecordBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                Db_patientRecordBtnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                Db_patientRecordBtnMouseExited(evt);
            }
        });
        Db_patientRecordBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Db_patientRecordBtnActionPerformed(evt);
            }
        });
        Dashboard.add(Db_patientRecordBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, 660, 310));

        DashboardTXT.setBackground(new Color(0,0,0,0));
        DashboardTXT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/DashboardTXT_1.png"))); // NOI18N
        Dashboard.add(DashboardTXT, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 180, 250, 50));

        jTabbedPane2.addTab("tab1", Dashboard);

        Admission.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbADMISSION.setBackground(new java.awt.Color(255, 255, 255));
        tbADMISSION.setForeground(new java.awt.Color(0, 0, 0));
        tbADMISSION.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbADMISSION.setFocusable(false);
        tbADMISSION.setGridColor(new java.awt.Color(128, 128, 128));
        tbADMISSION.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbADMISSION.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbADMISSION.getTableHeader().setReorderingAllowed(false);
        jScrollPane2.setViewportView(tbADMISSION);

        Admission.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 1290, 626));

        countPatients.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        countPatients.setForeground(new java.awt.Color(0, 0, 0));
        Admission.add(countPatients, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 231, 60, 20));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/AdmissionListsTXT.png"))); // NOI18N
        jLabel3.setPreferredSize(new java.awt.Dimension(329, 61));
        Admission.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 360, 60));

        searchIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/searchLogo.png"))); // NOI18N
        Admission.add(searchIcon, new org.netbeans.lib.awtextra.AbsoluteConstraints(1270, 190, -1, 30));

        cbSEARCH_Ad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Records", "Currently Admitted Patients", "Discharged Patients" }));
        cbSEARCH_Ad.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbSEARCH_AdItemStateChanged(evt);
            }
        });
        Admission.add(cbSEARCH_Ad, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 190, 140, 30));

        tfSEARCH_Ad.setText("Search Admission ID");
        tfSEARCH_Ad.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSEARCH_AdFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfSEARCH_AdFocusLost(evt);
            }
        });
        tfSEARCH_Ad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfSEARCH_AdKeyReleased(evt);
            }
        });
        Admission.add(tfSEARCH_Ad, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 190, 320, 30));

        admissionCount.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/totalAdmissions.png"))); // NOI18N
        Admission.add(admissionCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 230, -1, -1));

        jTabbedPane2.addTab("tab2", Admission);

        Discharge.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbDISCHARGE.setBackground(new java.awt.Color(255, 255, 255));
        tbDISCHARGE.setForeground(new java.awt.Color(0, 0, 0));
        tbDISCHARGE.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDISCHARGE.setFocusable(false);
        tbDISCHARGE.setGridColor(new java.awt.Color(128, 128, 128));
        tbDISCHARGE.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDISCHARGE.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDISCHARGE.getTableHeader().setReorderingAllowed(false);
        jScrollPane3.setViewportView(tbDISCHARGE);

        Discharge.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 270, 740, 600));

        cbPATIENT_DISCHARGE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select a Patient" }));
        cbPATIENT_DISCHARGE.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbPATIENT_DISCHARGEItemStateChanged(evt);
            }
        });
        Discharge.add(cbPATIENT_DISCHARGE, new org.netbeans.lib.awtextra.AbsoluteConstraints(867, 340, 380, 40));

        dischargeHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/dischargeBtnHover.png"))); // NOI18N
        Discharge.add(dischargeHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 780, -1, 100));

        btnDISCHARGE.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/dischargeBtn.png"))); // NOI18N
        btnDISCHARGE.setBorder(null);
        btnDISCHARGE.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnDISCHARGEMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnDISCHARGEMouseExited(evt);
            }
        });
        btnDISCHARGE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDISCHARGEActionPerformed(evt);
            }
        });
        Discharge.add(btnDISCHARGE, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 780, 300, 100));

        tfSELECTEDAD.setFocusable(false);
        Discharge.add(tfSELECTEDAD, new org.netbeans.lib.awtextra.AbsoluteConstraints(1038, 690, 210, 30));

        tfSELECTEDFN.setFocusable(false);
        Discharge.add(tfSELECTEDFN, new org.netbeans.lib.awtextra.AbsoluteConstraints(1038, 457, 210, 30));

        tfSELECTEDMN.setFocusable(false);
        Discharge.add(tfSELECTEDMN, new org.netbeans.lib.awtextra.AbsoluteConstraints(1038, 535, 210, 30));

        tfSELECTEDLN.setFocusable(false);
        Discharge.add(tfSELECTEDLN, new org.netbeans.lib.awtextra.AbsoluteConstraints(1038, 613, 210, 30));

        dischargePatientInfoCard.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/dischargeP_Info.png"))); // NOI18N
        Discharge.add(dischargePatientInfoCard, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 260, -1, -1));

        tfSELECTEDPID.setFocusable(false);
        Discharge.add(tfSELECTEDPID, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 405, 210, 30));

        dischargeTxt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/dischargeText.png"))); // NOI18N
        Discharge.add(dischargeTxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        jTabbedPane2.addTab("tab3", Discharge);

        listofDoctors.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        doctorTXT.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/doctorsText.png"))); // NOI18N
        listofDoctors.add(doctorTXT, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, 330, 70));

        jScrollPane1.setBackground(new Color (0,0,0,0));
        jScrollPane1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 0, 0), 5, true));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        jScrollPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbDoc17.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc17.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc17.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc17.setFocusable(false);
        tbDoc17.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc17.setRequestFocusEnabled(false);
        tbDoc17.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc17.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc17.getTableHeader().setReorderingAllowed(false);
        spDoc17.setViewportView(tbDoc17);

        jPanel4.add(spDoc17, new org.netbeans.lib.awtextra.AbsoluteConstraints(512, 3939, 250, 215));

        tbDoc16.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc16.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc16.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc16.setFocusable(false);
        tbDoc16.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc16.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc16.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc16.getTableHeader().setReorderingAllowed(false);
        spDoc16.setViewportView(tbDoc16);

        jPanel4.add(spDoc16, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 3939, 250, 220));

        tbDoc15.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc15.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc15.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc15.setFocusable(false);
        tbDoc15.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc15.setRequestFocusEnabled(false);
        tbDoc15.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc15.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc15.getTableHeader().setReorderingAllowed(false);
        spDoc15.setViewportView(tbDoc15);

        jPanel4.add(spDoc15, new org.netbeans.lib.awtextra.AbsoluteConstraints(955, 3247, 250, 215));

        tbDoc14.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc14.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc14.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc14.setFocusable(false);
        tbDoc14.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc14.setRequestFocusEnabled(false);
        tbDoc14.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc14.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc14.getTableHeader().setReorderingAllowed(false);
        spDoc14.setViewportView(tbDoc14);

        jPanel4.add(spDoc14, new org.netbeans.lib.awtextra.AbsoluteConstraints(519, 3247, 250, 215));

        tbDoc13.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc13.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc13.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc13.setFocusable(false);
        tbDoc13.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc13.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc13.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc13.getTableHeader().setReorderingAllowed(false);
        spDoc13.setViewportView(tbDoc13);

        jPanel4.add(spDoc13, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 3247, 250, 220));

        tbDoc12.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc12.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc12.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc12.setFocusable(false);
        tbDoc12.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc12.setRequestFocusEnabled(false);
        tbDoc12.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc12.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc12.getTableHeader().setReorderingAllowed(false);
        spDoc12.setViewportView(tbDoc12);

        jPanel4.add(spDoc12, new org.netbeans.lib.awtextra.AbsoluteConstraints(954, 2547, 250, 215));

        tbDoc11.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc11.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc11.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc11.setFocusable(false);
        tbDoc11.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc11.setRequestFocusEnabled(false);
        tbDoc11.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc11.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc11.getTableHeader().setReorderingAllowed(false);
        spDoc11.setViewportView(tbDoc11);

        jPanel4.add(spDoc11, new org.netbeans.lib.awtextra.AbsoluteConstraints(515, 2547, 250, 215));

        tbDoc10.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc10.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc10.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc10.setFocusable(false);
        tbDoc10.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc10.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc10.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc10.getTableHeader().setReorderingAllowed(false);
        spDoc10.setViewportView(tbDoc10);

        jPanel4.add(spDoc10, new org.netbeans.lib.awtextra.AbsoluteConstraints(74, 2547, 250, 220));

        tbDoc9.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc9.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc9.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc9.setFocusable(false);
        tbDoc9.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc9.setRequestFocusEnabled(false);
        tbDoc9.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc9.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc9.getTableHeader().setReorderingAllowed(false);
        spDoc9.setViewportView(tbDoc9);

        jPanel4.add(spDoc9, new org.netbeans.lib.awtextra.AbsoluteConstraints(953, 1857, 250, 215));

        tbDoc8.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc8.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc8.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc8.setFocusable(false);
        tbDoc8.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc8.setRequestFocusEnabled(false);
        tbDoc8.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc8.setSelectionForeground(new java.awt.Color(0, 0, 0));
        spDoc8.setViewportView(tbDoc8);

        jPanel4.add(spDoc8, new org.netbeans.lib.awtextra.AbsoluteConstraints(513, 1857, 250, 215));

        tbDoc7.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc7.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc7.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc7.setFocusable(false);
        tbDoc7.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc7.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc7.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc7.getTableHeader().setReorderingAllowed(false);
        spDoc7.setViewportView(tbDoc7);

        jPanel4.add(spDoc7, new org.netbeans.lib.awtextra.AbsoluteConstraints(81, 1857, 250, 220));

        tbDoc6.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc6.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc6.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc6.setFocusable(false);
        tbDoc6.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc6.setRequestFocusEnabled(false);
        tbDoc6.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc6.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc6.getTableHeader().setReorderingAllowed(false);
        spDoc6.setViewportView(tbDoc6);

        jPanel4.add(spDoc6, new org.netbeans.lib.awtextra.AbsoluteConstraints(952, 1167, 250, 215));

        tbDoc5.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc5.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc5.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc5.setFocusable(false);
        tbDoc5.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc5.setRequestFocusEnabled(false);
        tbDoc5.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc5.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc5.getTableHeader().setReorderingAllowed(false);
        spDoc5.setViewportView(tbDoc5);

        jPanel4.add(spDoc5, new org.netbeans.lib.awtextra.AbsoluteConstraints(514, 1167, 250, 215));

        tbDoc4.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc4.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc4.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc4.setFocusable(false);
        tbDoc4.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc4.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc4.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc4.getTableHeader().setReorderingAllowed(false);
        spDoc4.setViewportView(tbDoc4);

        jPanel4.add(spDoc4, new org.netbeans.lib.awtextra.AbsoluteConstraints(74, 1167, 250, 220));

        tbDoc3.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc3.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc3.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc3.setFocusable(false);
        tbDoc3.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc3.setRequestFocusEnabled(false);
        tbDoc3.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc3.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc3.getTableHeader().setReorderingAllowed(false);
        spDoc3.setViewportView(tbDoc3);

        jPanel4.add(spDoc3, new org.netbeans.lib.awtextra.AbsoluteConstraints(951, 480, 250, 215));

        tbDoc2.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc2.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbDoc2.setFocusable(false);
        tbDoc2.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc2.setRequestFocusEnabled(false);
        tbDoc2.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc2.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc2.getTableHeader().setReorderingAllowed(false);
        spDoc2.setViewportView(tbDoc2);

        jPanel4.add(spDoc2, new org.netbeans.lib.awtextra.AbsoluteConstraints(512, 480, 250, 215));

        spDoc1.setBorder(null);

        tbDoc1.setBackground(new java.awt.Color(255, 255, 255));
        tbDoc1.setForeground(new java.awt.Color(0, 0, 0));
        tbDoc1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        tbDoc1.setFocusable(false);
        tbDoc1.setGridColor(new java.awt.Color(128, 128, 128));
        tbDoc1.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDoc1.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDoc1.getTableHeader().setReorderingAllowed(false);
        spDoc1.setViewportView(tbDoc1);

        jPanel4.add(spDoc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(71, 480, 250, 220));

        cbDoc17.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc17.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc17ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc17, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 3907, 90, 20));

        cbDoc16.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc16.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc16ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc16, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 3907, 90, 20));

        cbDoc15.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc15.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc15ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc15, new org.netbeans.lib.awtextra.AbsoluteConstraints(1122, 3215, 90, 20));

        cbDoc14.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc14.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc14ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc14, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 3215, 90, 20));

        cbDoc13.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc13.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc13ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc13, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 3215, 90, 20));

        cbDoc12.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc12.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc12ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc12, new org.netbeans.lib.awtextra.AbsoluteConstraints(1122, 2519, 90, 20));

        cbDoc11.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc11.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc11ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc11, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 2519, 90, 20));

        cbDoc10.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc10.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc10ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc10, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 2519, 90, 20));

        cbDoc9.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc9.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc9ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc9, new org.netbeans.lib.awtextra.AbsoluteConstraints(1122, 1825, 90, 20));

        cbDoc8.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc8.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc8ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc8, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 1825, 90, 20));

        cbDoc7.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc7.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc7ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc7, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 1825, 90, 20));

        cbDoc6.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc6.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc6ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1122, 1138, 90, 20));

        cbDoc5.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc5.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc5ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc5, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 1138, 90, 20));

        cbDoc4.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc4.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc4ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc4, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 1138, 90, 20));

        cbDoc3.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc3.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc3ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1122, 450, 90, 20));

        cbDoc2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc2.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc2ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc2, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 450, 90, 20));

        cbDoc1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbDoc1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDoc1ItemStateChanged(evt);
            }
        });
        jPanel4.add(cbDoc1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 450, 90, 20));

        doctorListBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/Doctor List UI 2.png"))); // NOI18N
        doctorListBG.setText("jLabel2");
        jPanel4.add(doctorListBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(-30, 0, 1310, 4300));

        jScrollPane1.setViewportView(jPanel4);

        listofDoctors.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 250, 1300, 650));

        jTabbedPane2.addTab("tab4", listofDoctors);

        Nurses.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbNURSES.setBackground(new java.awt.Color(255, 255, 255));
        tbNURSES.setForeground(new java.awt.Color(0, 0, 0));
        tbNURSES.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbNURSES.setFocusable(false);
        tbNURSES.setGridColor(new java.awt.Color(128, 128, 128));
        tbNURSES.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbNURSES.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbNURSES.setShowGrid(false);
        tbNURSES.getTableHeader().setReorderingAllowed(false);
        JScrollPane5.setViewportView(tbNURSES);

        Nurses.add(JScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 590, 630));

        tbASSISTANCE.setBackground(new java.awt.Color(255, 255, 255));
        tbASSISTANCE.setForeground(new java.awt.Color(0, 0, 0));
        tbASSISTANCE.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbASSISTANCE.setFocusable(false);
        tbASSISTANCE.setGridColor(new java.awt.Color(128, 128, 128));
        tbASSISTANCE.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbASSISTANCE.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbASSISTANCE.setShowGrid(false);
        tbASSISTANCE.getTableHeader().setReorderingAllowed(false);
        jScrollPane4.setViewportView(tbASSISTANCE);

        Nurses.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 260, 660, 490));

        confirmBtnGrayHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/confirmBtnGrayHover.png"))); // NOI18N
        Nurses.add(confirmBtnGrayHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 840, -1, -1));

        ass_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/confirmBtnGray.png"))); // NOI18N
        ass_btn.setBorder(null);
        ass_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ass_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ass_btnMouseExited(evt);
            }
        });
        ass_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ass_btnActionPerformed(evt);
            }
        });
        Nurses.add(ass_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1100, 840, 200, 60));

        cbNURSEID.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Nurses.add(cbNURSEID, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 765, 150, 40));

        cbPATIENTID.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        Nurses.add(cbPATIENTID, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 765, 150, 40));
        cbPATIENTID.getAccessibleContext().setAccessibleName("");

        nursesText.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/nursesText.png"))); // NOI18N
        Nurses.add(nursesText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, 70));

        cbASSTYPE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Medication Handling ", "Patient Observation ", "Emergency Assistance ", "Specialized Care" }));
        Nurses.add(cbASSTYPE, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 765, 330, 40));

        searchIcon1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/searchLogo.png"))); // NOI18N
        Nurses.add(searchIcon1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1270, 200, -1, 30));

        tfSEARCH_Ass.setText("Search Nurse or Patient ID");
        tfSEARCH_Ass.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSEARCH_AssFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfSEARCH_AssFocusLost(evt);
            }
        });
        tfSEARCH_Ass.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfSEARCH_AssKeyReleased(evt);
            }
        });
        Nurses.add(tfSEARCH_Ass, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 200, 320, 30));

        jTabbedPane2.addTab("tab5", Nurses);

        Admit_Patient.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tfDIAGNOSIS.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfDIAGNOSISFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfDIAGNOSISFocusLost(evt);
            }
        });
        Admit_Patient.add(tfDIAGNOSIS, new org.netbeans.lib.awtextra.AbsoluteConstraints(1001, 610, 200, 30));

        cbADMISSION_TYPE.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Direct", "Elective", "Emergency", "Urgent" }));
        cbADMISSION_TYPE.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Admit_Patient.add(cbADMISSION_TYPE, new org.netbeans.lib.awtextra.AbsoluteConstraints(692, 610, 200, 30));

        cbROOMID.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Admit_Patient.add(cbROOMID, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 610, 200, 30));

        cbDOCTORID.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        Admit_Patient.add(cbDOCTORID, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 610, 200, 30));

        tfE_RELATIONSHIP.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfE_RELATIONSHIP.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfE_RELATIONSHIP.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfE_RELATIONSHIPFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfE_RELATIONSHIPFocusLost(evt);
            }
        });
        Admit_Patient.add(tfE_RELATIONSHIP, new org.netbeans.lib.awtextra.AbsoluteConstraints(445, 825, 200, 30));

        tfE_CONTACTNUMBER.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfE_CONTACTNUMBER.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfE_CONTACTNUMBER.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfE_CONTACTNUMBERFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfE_CONTACTNUMBERFocusLost(evt);
            }
        });
        tfE_CONTACTNUMBER.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfE_CONTACTNUMBERKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tfE_CONTACTNUMBERKeyTyped(evt);
            }
        });
        Admit_Patient.add(tfE_CONTACTNUMBER, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 825, 200, 30));

        tfE_LASTNAME.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfE_LASTNAME.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfE_LASTNAME.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfE_LASTNAMEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfE_LASTNAMEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfE_LASTNAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(889, 740, 200, 30));

        tfE_MIDDLENAME.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfE_MIDDLENAME.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfE_MIDDLENAME.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfE_MIDDLENAMEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfE_MIDDLENAMEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfE_MIDDLENAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(445, 740, 200, 30));

        tfE_FIRSTNAME.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfE_FIRSTNAME.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfE_FIRSTNAME.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfE_FIRSTNAMEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfE_FIRSTNAMEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfE_FIRSTNAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 740, 200, 30));

        tfBARANGAY.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfBARANGAY.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfBARANGAY.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfBARANGAYFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfBARANGAYFocusLost(evt);
            }
        });
        Admit_Patient.add(tfBARANGAY, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 530, 200, 30));

        tfSTREET.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfSTREET.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfSTREET.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSTREETFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfSTREETFocusLost(evt);
            }
        });
        Admit_Patient.add(tfSTREET, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 530, 200, 30));

        tfCITYORMUNICIPALITY.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfCITYORMUNICIPALITY.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfCITYORMUNICIPALITY.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfCITYORMUNICIPALITYFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfCITYORMUNICIPALITYFocusLost(evt);
            }
        });
        Admit_Patient.add(tfCITYORMUNICIPALITY, new org.netbeans.lib.awtextra.AbsoluteConstraints(1001, 445, 200, 30));

        jCheckBox1.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jCheckBox1ItemStateChanged(evt);
            }
        });
        Admit_Patient.add(jCheckBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 662, -1, -1));

        confirmBtnHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/confirmBtnHover.png"))); // NOI18N
        Admit_Patient.add(confirmBtnHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 810, -1, -1));

        confirmBTN.setBackground(new Color (0,0,0,0));
        confirmBTN.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/confirmBTN.png"))); // NOI18N
        confirmBTN.setBorder(null);
        confirmBTN.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                confirmBTNMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                confirmBTNMouseExited(evt);
            }
        });
        confirmBTN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                confirmBTNActionPerformed(evt);
            }
        });
        Admit_Patient.add(confirmBTN, new org.netbeans.lib.awtextra.AbsoluteConstraints(1040, 800, -1, -1));

        tfPROVINCE.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfPROVINCE.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfPROVINCE.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfPROVINCEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfPROVINCEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfPROVINCE, new org.netbeans.lib.awtextra.AbsoluteConstraints(693, 445, 200, 30));

        tfDATEOFBIRTH.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfDATEOFBIRTH.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfDATEOFBIRTH.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfDATEOFBIRTHFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfDATEOFBIRTHFocusLost(evt);
            }
        });
        Admit_Patient.add(tfDATEOFBIRTH, new org.netbeans.lib.awtextra.AbsoluteConstraints(369, 445, 200, 30));

        tfCONTACTNUMBER.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfCONTACTNUMBER.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfCONTACTNUMBER.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfCONTACTNUMBERFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfCONTACTNUMBERFocusLost(evt);
            }
        });
        tfCONTACTNUMBER.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfCONTACTNUMBERKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tfCONTACTNUMBERKeyTyped(evt);
            }
        });
        Admit_Patient.add(tfCONTACTNUMBER, new org.netbeans.lib.awtextra.AbsoluteConstraints(72, 445, 200, 30));

        tfSEX.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfSEX.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfSEX.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSEXFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfSEXFocusLost(evt);
            }
        });
        tfSEX.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                tfSEXKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tfSEXKeyTyped(evt);
            }
        });
        Admit_Patient.add(tfSEX, new org.netbeans.lib.awtextra.AbsoluteConstraints(1000, 360, 200, 30));

        tfLASTNAME.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfLASTNAME.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfLASTNAME.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfLASTNAMEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfLASTNAMEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfLASTNAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(693, 360, 200, 30));

        tfMIDDLENAME.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfMIDDLENAME.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfMIDDLENAME.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfMIDDLENAMEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfMIDDLENAMEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfMIDDLENAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 360, 200, 30));

        tfFIRSTNAME.setFont(new java.awt.Font("SansSerif", 0, 12)); // NOI18N
        tfFIRSTNAME.setMargin(new java.awt.Insets(2, 6, 5, 6));
        tfFIRSTNAME.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfFIRSTNAMEFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfFIRSTNAMEFocusLost(evt);
            }
        });
        Admit_Patient.add(tfFIRSTNAME, new org.netbeans.lib.awtextra.AbsoluteConstraints(75, 360, 200, 30));

        admitBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/admitDUPE5.png"))); // NOI18N
        Admit_Patient.add(admitBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 227, -1, -1));

        admitTxtBG.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/admitTXT.png"))); // NOI18N
        Admit_Patient.add(admitTxtBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        readmitBtnHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/readmitBtnHover.png"))); // NOI18N
        Admit_Patient.add(readmitBtnHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 180, -1, 50));

        clearBtnHover.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/clearBtnHover.png"))); // NOI18N
        Admit_Patient.add(clearBtnHover, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 180, -1, 50));

        readmit_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/readmitBtn.png"))); // NOI18N
        readmit_btn.setBorder(null);
        readmit_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                readmit_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                readmit_btnMouseExited(evt);
            }
        });
        readmit_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                readmit_btnActionPerformed(evt);
            }
        });
        Admit_Patient.add(readmit_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 180, 200, 50));

        clear_btn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/clearBtn.png"))); // NOI18N
        clear_btn.setBorder(null);
        clear_btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clear_btnMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clear_btnMouseExited(evt);
            }
        });
        clear_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_btnActionPerformed(evt);
            }
        });
        Admit_Patient.add(clear_btn, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 180, 200, 50));

        jTabbedPane2.addTab("tab6", Admit_Patient);

        listofPatients.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        countPatients2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        listofPatients.add(countPatients2, new org.netbeans.lib.awtextra.AbsoluteConstraints(136, 230, 80, 20));

        totalPatients.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/totalPatients.png"))); // NOI18N
        listofPatients.add(totalPatients, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 230, 230, 20));

        tbEMCONTACT.setBackground(new java.awt.Color(255, 255, 255));
        tbEMCONTACT.setForeground(new java.awt.Color(0, 0, 0));
        tbEMCONTACT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbEMCONTACT.setFocusable(false);
        tbEMCONTACT.setGridColor(new java.awt.Color(128, 128, 128));
        tbEMCONTACT.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbEMCONTACT.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbEMCONTACT.getTableHeader().setReorderingAllowed(false);
        JScrollPane4.setViewportView(tbEMCONTACT);

        listofPatients.add(JScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 680, 1290, 230));

        tbPATIENTS.setBackground(new java.awt.Color(255, 255, 255));
        tbPATIENTS.setForeground(new java.awt.Color(0, 0, 0));
        tbPATIENTS.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbPATIENTS.setFocusable(false);
        tbPATIENTS.setGridColor(new java.awt.Color(128, 128, 128));
        tbPATIENTS.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbPATIENTS.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbPATIENTS.getTableHeader().setReorderingAllowed(false);
        JScrollPane3.setViewportView(tbPATIENTS);

        listofPatients.add(JScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 1290, 310));

        cbSEARCH_Pat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Patients", "Currently Admitted Patients", "Discharged Patients" }));
        cbSEARCH_Pat.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbSEARCH_PatItemStateChanged(evt);
            }
        });
        listofPatients.add(cbSEARCH_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 190, 140, 30));

        searchIcon3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/searchLogo.png"))); // NOI18N
        listofPatients.add(searchIcon3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1270, 610, -1, 30));

        searchIcon2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures.buttons/searchLogo.png"))); // NOI18N
        listofPatients.add(searchIcon2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1270, 190, -1, 30));

        tfSEARCH_EMC.setText("Search Patient ID");
        tfSEARCH_EMC.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSEARCH_EMCFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfSEARCH_EMCFocusLost(evt);
            }
        });
        tfSEARCH_EMC.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfSEARCH_EMCKeyReleased(evt);
            }
        });
        listofPatients.add(tfSEARCH_EMC, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 610, 320, 30));

        tfSEARCH_Pat.setText("Search Patient ID");
        tfSEARCH_Pat.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                tfSEARCH_PatFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                tfSEARCH_PatFocusLost(evt);
            }
        });
        tfSEARCH_Pat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                tfSEARCH_PatKeyReleased(evt);
            }
        });
        listofPatients.add(tfSEARCH_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 190, 320, 30));

        patientsText.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/listofpatientsText.png"))); // NOI18N
        listofPatients.add(patientsText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        emergencycontactsText.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/Frame 2.png"))); // NOI18N
        listofPatients.add(emergencycontactsText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 600, -1, -1));

        jTabbedPane2.addTab("tab7", listofPatients);

        rooms.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbDBR.setBackground(new java.awt.Color(255, 255, 255));
        tbDBR.setForeground(new java.awt.Color(0, 0, 0));
        tbDBR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        tbDBR.setFocusable(false);
        tbDBR.setGridColor(new java.awt.Color(128, 128, 128));
        tbDBR.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDBR.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDBR.getTableHeader().setReorderingAllowed(false);
        jScrollPane6.setViewportView(tbDBR);

        rooms.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 650, 260, 250));

        tbSR.setBackground(new java.awt.Color(255, 255, 255));
        tbSR.setForeground(new java.awt.Color(0, 0, 0));
        tbSR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        tbSR.setFocusable(false);
        tbSR.setGridColor(new java.awt.Color(128, 128, 128));
        tbSR.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbSR.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbSR.getTableHeader().setReorderingAllowed(false);
        jScrollPane7.setViewportView(tbSR);

        rooms.add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 650, 260, 250));

        tbQR.setBackground(new java.awt.Color(255, 255, 255));
        tbQR.setForeground(new java.awt.Color(0, 0, 0));
        tbQR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        tbQR.setFocusable(false);
        tbQR.setGridColor(new java.awt.Color(128, 128, 128));
        tbQR.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbQR.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbQR.getTableHeader().setReorderingAllowed(false);
        jScrollPane8.setViewportView(tbQR);

        rooms.add(jScrollPane8, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 650, 270, 250));

        tbDR.setBackground(new java.awt.Color(255, 255, 255));
        tbDR.setForeground(new java.awt.Color(0, 0, 0));
        tbDR.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3"
            }
        ));
        tbDR.setFocusable(false);
        tbDR.setGridColor(new java.awt.Color(128, 128, 128));
        tbDR.setSelectionBackground(new java.awt.Color(237, 236, 236));
        tbDR.setSelectionForeground(new java.awt.Color(0, 0, 0));
        tbDR.getTableHeader().setReorderingAllowed(false);
        jScrollPane9.setViewportView(tbDR);

        rooms.add(jScrollPane9, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 650, 260, 250));

        cbDBR.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Rooms", "DBR-006", "DBR-007", "DBR-008", "DBR-009", "DBR-010", "" }));
        cbDBR.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbDBRItemStateChanged(evt);
            }
        });
        rooms.add(cbDBR, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 620, 110, -1));

        cbQR.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Rooms", "QR-001", "QR-002", "QR-003", "QR-004", "QR-005", "" }));
        cbQR.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cbQRItemStateChanged(evt);
            }
        });
        rooms.add(cbQR, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 620, 110, -1));

        roomsText.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/roomsText.png"))); // NOI18N
        rooms.add(roomsText, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));

        roomCards.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/roomCards.png"))); // NOI18N
        rooms.add(roomCards, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 220, -1, -1));

        jTabbedPane2.addTab("tab8", rooms);

        dashboard.add(jTabbedPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, -40, 1330, 960));

        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        curTime.setFont(new java.awt.Font("Segoe UI Semilight", 1, 18)); // NOI18N
        curTime.setForeground(new java.awt.Color(153, 0, 0));
        curTime.setText("time");
        jPanel9.add(curTime, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 60, -1, -1));

        curDate.setFont(new java.awt.Font("Segoe UI Semilight", 1, 18)); // NOI18N
        curDate.setForeground(new java.awt.Color(153, 0, 0));
        curDate.setText("date");
        jPanel9.add(curDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(1050, 60, -1, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/SAINTE/pictures/background/super idol.png"))); // NOI18N
        jPanel9.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        dashboard.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(dashboard, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1430, -1));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

     /*
        
      * Once a sidebar button is clicked, the jTabbedPane
      * will display their corresponding page.
        
      */
    
    private void dashboard_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dashboard_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(0);
        redHoverSetVisibleAllFalse();
        redHover1.setVisible(true);
        
    }//GEN-LAST:event_dashboard_btnActionPerformed

    private void doctor_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_doctor_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(3);
        redHoverSetVisibleAllFalse();
        redHover4.setVisible(true);
        
        //cbD
        
        try {
            
            /*
            
             * In this block, jTables inside the List of Doctors page will display
             * patients that each doctor granted permission for admission.
            
             */
            
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            String query;
            
            ResultSet res = st.executeQuery ("SELECT COUNT(*) as count from Employee where EmployeeType = 'D'");
            res.next();
            int docCount = res.getInt("count");
            
            res = st.executeQuery("SELECT D_EmployeeID from dbo.Doctor");

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String doctorData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                   for (int i = 0; i < col; i++) {

                        doctorData[r][i] = res.getString(i + 1);

                    }

                    r++;
            }
            
            for (int x = 0; x < docCount; x++) { 
                
                query = "SELECT Patient_ID, AdmissionID, AdmissionStatus  from dbo.Admission WHERE D_EmployeeID = '" + doctorData[x][0] + "' ";
             
                res = st.executeQuery(query);

                res.last();
                row = res.getRow();
                col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                r = 0;

                while (res.next()) {

                    for (int i = 0; i < col; i++) {

                        rowData[r][i] = res.getString(i + 1);

                    }

                    r++;
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                
                DefaultTableModel model = null;
                
                if (x == 0) {
                    model = (DefaultTableModel) tbDoc1.getModel();
                }
                
                else if (x == 1) {
                    model = (DefaultTableModel) tbDoc2.getModel();
                }
                
                else if (x == 2) {
                    model = (DefaultTableModel) tbDoc3.getModel();
                }
                
                else if (x == 3) {
                    model = (DefaultTableModel) tbDoc4.getModel();
                }
                
                else if (x == 4) {
                    model = (DefaultTableModel) tbDoc5.getModel();     
                }
                
                else if (x == 5) {
                    model = (DefaultTableModel) tbDoc6.getModel();
                }
                
                else if (x == 6) {
                    model = (DefaultTableModel) tbDoc7.getModel();                   
                }
                
                else if (x == 7) {
                    model = (DefaultTableModel) tbDoc8.getModel();    
                }
                
                else if (x == 8) {
                    model = (DefaultTableModel) tbDoc9.getModel();  
                }
                
                else if (x == 9) {
                    model = (DefaultTableModel) tbDoc10.getModel();  
                }
                
                else if (x == 10) {
                    model = (DefaultTableModel) tbDoc11.getModel(); 
                }
                
                else if (x == 11) {
                    model = (DefaultTableModel) tbDoc12.getModel(); 
                }
                
                else if (x == 12) {
                    model = (DefaultTableModel) tbDoc13.getModel();  
                }
                
                else if (x == 13) {
                    model = (DefaultTableModel) tbDoc14.getModel();   
                }
                
                else if (x == 14) {
                    model = (DefaultTableModel) tbDoc15.getModel();  
                }
                
                else if (x == 15) {
                    model = (DefaultTableModel) tbDoc16.getModel();  
                }
                
                else if (x == 16) {
                    model = (DefaultTableModel) tbDoc17.getModel();  
                }
                
                model.setDataVector(rowData, columnName);
                
            }
            
        }
        
        catch (Exception e) {
            
            System.out.println("Doctor List button problem: \n" + e);                  
            
        }
        
    }//GEN-LAST:event_doctor_btnActionPerformed

    private void discharge_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_discharge_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(2);
        redHoverSetVisibleAllFalse();
        redHover3.setVisible(true);
        cbPATIENT_DISCHARGE.removeAllItems();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res = st.executeQuery("SELECT AdmissionID, Patient_ID, D_EmployeeID, BedID, RoomID from dbo.ADMISSION WHERE AdmissionStatus = 'A'");
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;

            }

            String[] columnName = {"AdmissionID", "Patient_ID", "D_EmployeeID", "BedID", "RoomID"};
            DefaultTableModel model = (DefaultTableModel) tbDISCHARGE.getModel();
            model.setDataVector(rowData, columnName);

            //res = st.executeQuery("SELECT Patient_ID from dbo.Admission WHERE AdmissionStatus = 'A' ORDER BY Patient_ID");
            res = st.executeQuery ("SELECT Patient_ID from dbo.Admission WHERE AdmissionStatus = 'A' ORDER BY Patient_ID");
            List<String> admittedPatientList = new ArrayList<String>();

            while (res.next()) {

                admittedPatientList.add(res.getString(1));

            }

            res = st.executeQuery("SELECT COUNT (Patient_ID) as countRecord from dbo.Admission WHERE AdmissionStatus = 'A'");
            res.next();
            int count = res.getInt("countRecord");

            for (int x = 0; x < count; x++) {

                cbPATIENT_DISCHARGE.addItem(admittedPatientList.get(x));

            }
        } 
        
        catch (Exception e) {
            System.out.print("Discharge Sidebar Button Problem: \n" + e);
        }
        
    }//GEN-LAST:event_discharge_btnActionPerformed

    private void a_list_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_a_list_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(1);
        redHoverSetVisibleAllFalse();
        redHover2.setVisible(true);

        cbSEARCH_Ad.setSelectedIndex(0);

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res = st.executeQuery("SELECT * from dbo.ADMISSION");
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"AdmissionID", "Doctor in charge", "BedID", "RoomID", "Patient_ID", "AdmissionType", "AdmissionStaus", "Diagnosis", "AdmissionDateTime", "DischargeDateTime",};
            DefaultTableModel model = (DefaultTableModel) tbADMISSION.getModel();
            model.setDataVector(rowData, columnName);
            
            res = st.executeQuery ("SELECT COUNT (*) as countRecord from dbo.Admission");
            res.next();
            int countRecord = res.getInt("countRecord");
            String convertCount = Integer.toString(countRecord);
            countPatients.setText(convertCount);
            
        } 
        
        catch (Exception e) {
            System.out.print("Admission List Button Problem: \n" + e);
        }

    }//GEN-LAST:event_a_list_btnActionPerformed

    private void nurse_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nurse_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(4);
        redHoverSetVisibleAllFalse();
        redHover5.setVisible(true);

        cbNURSEID.removeAllItems();
        cbPATIENTID.removeAllItems();

        ///// FOR NURSE TABLE
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            //ResultSet res = st.executeQuery ("SELECT * from dbo.NURSE");
            ResultSet res = st.executeQuery("SELECT E.Employee_ID, E.FName, E.MName, E.LName, N.Position\n"
                    + "FROM Employee E INNER JOIN Nurse N ON E.Employee_ID = N.N_EmployeeID;");
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Employee_ID", "FName", "MName", "LName", "Position"};
            DefaultTableModel model = (DefaultTableModel) tbNURSES.getModel();
            model.setDataVector(rowData, columnName);

        } 
        catch (Exception e) {
            System.out.print("Nurse table problem: \n" + e);
        }

        ///// FOR ASSISTANCE TABLE
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            //ResultSet res = st.executeQuery ("SELECT * from dbo.NURSE");
            ResultSet res = st.executeQuery("SELECT AssistanceCode, N_EmployeeID, Patient_ID, AssistanceDate, AssistanceType FROM dbo.Assistance ORDER BY AssistanceCode");
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Assistance Code","N_Employee_ID", "Patient_ID", "AssistanceDate", "AssistanceType"};
            DefaultTableModel model = (DefaultTableModel) tbASSISTANCE.getModel();
            model.setDataVector(rowData, columnName);

        } 
        
        catch (Exception e) {
            System.out.print("Assistance table problem: \n" + e);
        }

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            ////// ADD NURSES on JCOMBOBOX //////
            res = st.executeQuery("SELECT N_EmployeeID from dbo.Nurse ORDER BY N_EmployeeID");
            List<String> nurseID = new ArrayList<String>();

            while (res.next()) {

                nurseID.add(res.getString(1));

            }

            res = st.executeQuery("SELECT COUNT (*) as countRecord from dbo.Nurse");
            res.next();
            int count = res.getInt("countRecord");

            for (int x = 0; x < count; x++) {

                cbNURSEID.addItem(nurseID.get(x));

            }

            ////// ADD PATIENTS on JCOMBOBOX //////
            res = st.executeQuery("SELECT Patient_ID from dbo.Admission WHERE AdmissionStatus = 'A' ORDER BY Patient_ID ");
            List<String> patientID = new ArrayList<String>();

            while (res.next()) {

                patientID.add(res.getString(1));

            }

            res = st.executeQuery("SELECT COUNT (*) as countRecord from dbo.Admission WHERE AdmissionStatus = 'A'");
            res.next();
            int countRoom = res.getInt("countRecord");

            for (int x = 0; x < countRoom; x++) {

                cbPATIENTID.addItem(patientID.get(x));

            }
        } 
        
        catch (Exception e) {
            System.out.println("Nurse button problem: \n" + e);
        }

    }//GEN-LAST:event_nurse_btnActionPerformed

    private void admit_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admit_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(5);
        redHoverSetVisibleAllFalse();
        redHover6.setVisible(true);

        cbDOCTORID.removeAllItems();
        cbROOMID.removeAllItems();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            ////// ADD DOCTORS on JCOMBOBOX //////
            res = st.executeQuery("SELECT Employee_ID from dbo.Employee WHERE EmployeeType = 'D' ORDER BY Employee_ID");
            List<String> doctorNames = new ArrayList<String>();

            while (res.next()) {

                doctorNames.add(res.getString(1));

            }

            res = st.executeQuery("SELECT COUNT (*) as countRecord from dbo.Employee WHERE EmployeeType = 'D'");
            res.next();
            int count = res.getInt("countRecord");

            for (int x = 0; x < count; x++) {

                cbDOCTORID.addItem(doctorNames.get(x));

            }

            ////// ADD ROOMS on JCOMBOBOX //////
            res = st.executeQuery("SELECT RoomID from dbo.Room WHERE RoomStatus = 'A' ORDER BY RoomID");
            List<String> roomID = new ArrayList<String>();

            while (res.next()) {

                roomID.add(res.getString(1));

            }

            res = st.executeQuery("SELECT COUNT (*) as countRecord from dbo.Room WHERE RoomStatus = 'A'");
            res.next();
            int countRoom = res.getInt("countRecord");

            for (int x = 0; x < countRoom; x++) {

                cbROOMID.addItem(roomID.get(x));

            }        
            
        } 
        
        catch (Exception e) {
            System.out.println("Admit button problem: \n" + e);
        }
    }//GEN-LAST:event_admit_btnActionPerformed

    private void patient_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_patient_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(6);
        redHoverSetVisibleAllFalse();
        redHover7.setVisible(true);

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            ////////// PATIENT TABLE
            
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res = st.executeQuery("SELECT * from dbo.PATIENT");

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Patient.Patient_ID", "Fname", "Mname", "Lname", "CityOrMunicipality", "Province", "Barangay", "Street", "Birthdate", "Contact_Number", "Sex"};
            DefaultTableModel model = (DefaultTableModel) tbPATIENTS.getModel();
            model.setDataVector(rowData, columnName);
            
            //////////// EMERGENCY CONTACT TABLE
            
            Statement st1 = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res1 = st1.executeQuery("SELECT * from dbo.EMERGENCY_CONTACT_PERSON");

            res1.last();
            int row1 = res1.getRow();
            int col1 = res1.getMetaData().getColumnCount();
            res1.beforeFirst();
            String rowData1[][] = new String[row1][col1];
            int r1 = 0;

            while (res1.next()) {

                for (int i = 0; i < col1; i++) {

                    rowData1[r1][i] = res1.getString(i + 1);

                }

                r1++;
            }

            String[] columnName1 = {"Patient_ID", "ContactNumber", "Fname", "Mname", "Lname", "RelationshipToPatient"};
            DefaultTableModel model1 = (DefaultTableModel) tbEMCONTACT.getModel();
            model1.setDataVector(rowData1, columnName1);
            
            res = st.executeQuery ("SELECT COUNT (*) as countRecord from dbo.Patient");
            res.next();
            int countRecord = res.getInt("countRecord");
            String convertCount = Integer.toString(countRecord);
            countPatients2.setText(convertCount);
            
        } 
        
        catch (Exception e) {

            System.out.println("Patients list button problem: " + e + "\n");

        }

    }//GEN-LAST:event_patient_btnActionPerformed

    private void room_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_room_btnActionPerformed
        
        jTabbedPane2.setSelectedIndex(7);
        redHoverSetVisibleAllFalse();
        redHover8.setVisible(true);

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            String query = "SELECT Room.RoomID,Bed.BedID, Bed.BedStatus FROM Room JOIN Bed ON Room.RoomID = Bed.RoomID WHERE Room.RoomID like 'SR%' ORDER BY Room.RoomID ";

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res = st.executeQuery("SELECT * from dbo.Bed WHERE RoomID like 'SR%'");

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"BedID", "BedStatus", "RoomID"};
            DefaultTableModel model = (DefaultTableModel) tbSR.getModel();
            model.setDataVector(rowData, columnName);

            ///////////////////////////////////////////////////////////////////////
            res = st.executeQuery("SELECT * from dbo.Bed WHERE RoomID like 'DR%'");

            res.last();
            int row2 = res.getRow();
            int col2 = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData2[][] = new String[row2][col2];
            int r2 = 0;

            while (res.next()) {

                for (int i = 0; i < col2; i++) {

                    rowData2[r2][i] = res.getString(i + 1);

                }

                r2++;
            }

            String[] columnName2 = {"BedID", "BedStatus", "RoomID"};
            DefaultTableModel model2 = (DefaultTableModel) tbDR.getModel();
            model2.setDataVector(rowData2, columnName2);

            ///////////////////////////////////////////////////////////////////////
            res = st.executeQuery("SELECT * from dbo.Bed WHERE RoomID like 'DBR%'");

            res.last();
            int row3 = res.getRow();
            int col3 = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData3[][] = new String[row3][col3];
            int r3 = 0;

            while (res.next()) {

                for (int i = 0; i < col3; i++) {

                    rowData3[r3][i] = res.getString(i + 1);

                }

                r3++;
            }

            String[] columnName3 = {"BedID", "BedStatus", "RoomID"};
            DefaultTableModel model3 = (DefaultTableModel) tbDBR.getModel();
            model3.setDataVector(rowData3, columnName3);

            ///////////////////////////////////////////////////////////////////////
            res = st.executeQuery("SELECT * from dbo.Bed WHERE RoomID like 'QR%'");

            res.last();
            int row4 = res.getRow();
            int col4 = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData4[][] = new String[row4][col4];
            int r4 = 0;

            while (res.next()) {

                for (int i = 0; i < col4; i++) {

                    rowData4[r4][i] = res.getString(i + 1);

                }

                r4++;
            }

            String[] columnName4 = {"BedID", "BedStatus", "RoomID"};
            DefaultTableModel model4 = (DefaultTableModel) tbQR.getModel();
            model4.setDataVector(rowData4, columnName4);

        } 
        
        catch (Exception e) {

            System.out.println("Room button problem: \n" + e + "\n");

        }
    }//GEN-LAST:event_room_btnActionPerformed

    private void dashboard_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboard_btnMouseEntered
        
        redHover1.setVisible(true);
        timer1.start();
        
    }//GEN-LAST:event_dashboard_btnMouseEntered

    private void dashboard_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashboard_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 0) {
            redHover1.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_dashboard_btnMouseExited

    private void a_list_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a_list_btnMouseEntered
        
        redHover2.setVisible(true);
        timer2.start();
        
    }//GEN-LAST:event_a_list_btnMouseEntered

    private void a_list_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_a_list_btnMouseExited

        if (jTabbedPane2.getSelectedIndex() != 1) {
            redHover2.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_a_list_btnMouseExited

    private void discharge_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_discharge_btnMouseEntered
        
        redHover3.setVisible(true);
        timer3.start();
        
    }//GEN-LAST:event_discharge_btnMouseEntered

    private void discharge_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_discharge_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 2) {
            redHover3.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_discharge_btnMouseExited

    private void doctor_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_doctor_btnMouseEntered
        
        redHover4.setVisible(true);
        timer4.start();
        
    }//GEN-LAST:event_doctor_btnMouseEntered

    private void doctor_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_doctor_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 3) {
            redHover4.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_doctor_btnMouseExited

    private void nurse_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nurse_btnMouseEntered
        
        redHover5.setVisible(true);
        timer5.start();
        
    }//GEN-LAST:event_nurse_btnMouseEntered

    private void nurse_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_nurse_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 4) {
            redHover5.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_nurse_btnMouseExited

    private void admit_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_admit_btnMouseEntered
        
        redHover6.setVisible(true);
        timer6.start();
        
    }//GEN-LAST:event_admit_btnMouseEntered

    private void admit_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_admit_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 5) {
            redHover6.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_admit_btnMouseExited

    private void patient_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_patient_btnMouseEntered
        
        redHover7.setVisible(true);
        timer7.start();
        
    }//GEN-LAST:event_patient_btnMouseEntered

    private void patient_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_patient_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 6) {
            redHover7.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_patient_btnMouseExited

    private void room_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_room_btnMouseEntered
        
        redHover8.setVisible(true);
        timer8.start();
        
    }//GEN-LAST:event_room_btnMouseEntered

    private void room_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_room_btnMouseExited
        
        if (jTabbedPane2.getSelectedIndex() != 7) {
            redHover8.setVisible(false);
        }
        
        txtHoverSetVisibleAllFalse();
        timerStop();
        
    }//GEN-LAST:event_room_btnMouseExited

    private void tfFIRSTNAMEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfFIRSTNAMEFocusGained
        
        if (tfFIRSTNAME.getText().equals("Enter First Name")) {
            tfFIRSTNAME.setText("");
            tfFIRSTNAME.setForeground(Color.BLACK);
        }

    }//GEN-LAST:event_tfFIRSTNAMEFocusGained

    private void tfFIRSTNAMEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfFIRSTNAMEFocusLost

        if (tfFIRSTNAME.getText().equals("")) {
            tfFIRSTNAME.setText("Enter First Name");
            tfFIRSTNAME.setForeground(Color.GRAY);
        }

    }//GEN-LAST:event_tfFIRSTNAMEFocusLost

    private void tfMIDDLENAMEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfMIDDLENAMEFocusGained
        
        if (tfMIDDLENAME.getText().equals("Enter Middle Name")) {
            tfMIDDLENAME.setText("");
            tfMIDDLENAME.setForeground(Color.BLACK);
        }

    }//GEN-LAST:event_tfMIDDLENAMEFocusGained

    private void tfMIDDLENAMEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfMIDDLENAMEFocusLost
        
        if (tfMIDDLENAME.getText().equals("")) {
            tfMIDDLENAME.setText("Enter Middle Name");
            tfMIDDLENAME.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfMIDDLENAMEFocusLost

    private void tfLASTNAMEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfLASTNAMEFocusGained
        
        if (tfLASTNAME.getText().equals("Enter Last Name")) {
            tfLASTNAME.setText("");
            tfLASTNAME.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfLASTNAMEFocusGained

    private void tfLASTNAMEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfLASTNAMEFocusLost
        
        if (tfLASTNAME.getText().equals("")) {
            tfLASTNAME.setText("Enter Last Name");
            tfLASTNAME.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfLASTNAMEFocusLost

    private void tfSEXFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEXFocusGained
        
        if (tfSEX.getText().equals("Enter Sex (M/F)")) {
            tfSEX.setText("");
            tfSEX.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfSEXFocusGained

    private void tfSEXFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEXFocusLost
        
        if (tfSEX.getText().equals("")) {
            tfSEX.setText("Enter Sex (M/F)");
            tfSEX.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfSEXFocusLost

    private void tfCONTACTNUMBERFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfCONTACTNUMBERFocusGained
        
        if (tfCONTACTNUMBER.getText().equals("Enter Contact Number")) {
            tfCONTACTNUMBER.setText("");
            tfCONTACTNUMBER.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfCONTACTNUMBERFocusGained

    private void tfCONTACTNUMBERFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfCONTACTNUMBERFocusLost
        
        if (tfCONTACTNUMBER.getText().equals("")) {
            tfCONTACTNUMBER.setText("Enter Contact Number");
            tfCONTACTNUMBER.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfCONTACTNUMBERFocusLost

    private void tfDATEOFBIRTHFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfDATEOFBIRTHFocusGained
        
        if (tfDATEOFBIRTH.getText().equals("Enter Date of Birth")) {
            tfDATEOFBIRTH.setText("");
            tfDATEOFBIRTH.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfDATEOFBIRTHFocusGained

    private void tfDATEOFBIRTHFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfDATEOFBIRTHFocusLost
        
        if (tfDATEOFBIRTH.getText().equals("")) {
            tfDATEOFBIRTH.setText("Enter Date of Birth");
            tfDATEOFBIRTH.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfDATEOFBIRTHFocusLost

    private void tfPROVINCEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfPROVINCEFocusGained
        
        if (tfPROVINCE.getText().equals("Enter Province")) {
            tfPROVINCE.setText("");
            tfPROVINCE.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfPROVINCEFocusGained

    private void tfPROVINCEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfPROVINCEFocusLost
        
        if (tfPROVINCE.getText().equals("")) {
            tfPROVINCE.setText("Enter Province");
            tfPROVINCE.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfPROVINCEFocusLost

    private void tfCITYORMUNICIPALITYFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfCITYORMUNICIPALITYFocusGained
        
        if (tfCITYORMUNICIPALITY.getText().equals("Enter City or Municipality")) {
            tfCITYORMUNICIPALITY.setText("");
            tfCITYORMUNICIPALITY.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfCITYORMUNICIPALITYFocusGained

    private void tfCITYORMUNICIPALITYFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfCITYORMUNICIPALITYFocusLost
        if (tfCITYORMUNICIPALITY.getText().equals("")) {
            tfCITYORMUNICIPALITY.setText("Enter City or Municipality");
            tfCITYORMUNICIPALITY.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_tfCITYORMUNICIPALITYFocusLost

    private void tfSTREETFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSTREETFocusGained
        
        if (tfSTREET.getText().equals("Enter Street")) {
            tfSTREET.setText("");
            tfSTREET.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfSTREETFocusGained

    private void tfSTREETFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSTREETFocusLost
        if (tfSTREET.getText().equals("")) {
            tfSTREET.setText("Enter Street");
            tfSTREET.setForeground(Color.GRAY);
        }
    }//GEN-LAST:event_tfSTREETFocusLost

    private void tfBARANGAYFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfBARANGAYFocusGained
        
        if (tfBARANGAY.getText().equals("Enter Barangay")) {
            tfBARANGAY.setText("");
            tfBARANGAY.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfBARANGAYFocusGained

    private void tfBARANGAYFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfBARANGAYFocusLost
        
        if (tfBARANGAY.getText().equals("")) {
            tfBARANGAY.setText("Enter Barangay");
            tfBARANGAY.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfBARANGAYFocusLost

    private void tfE_FIRSTNAMEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_FIRSTNAMEFocusGained
        
        if (tfE_FIRSTNAME.getText().equals("Enter First Name")) {
            tfE_FIRSTNAME.setText("");
            tfE_FIRSTNAME.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfE_FIRSTNAMEFocusGained

    private void tfE_FIRSTNAMEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_FIRSTNAMEFocusLost
        
        if (tfE_FIRSTNAME.getText().equals("")) {
            tfE_FIRSTNAME.setText("Enter First Name");
            tfE_FIRSTNAME.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfE_FIRSTNAMEFocusLost

    private void tfE_MIDDLENAMEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_MIDDLENAMEFocusGained
        
        if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {
            tfE_MIDDLENAME.setText("");
            tfE_MIDDLENAME.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfE_MIDDLENAMEFocusGained

    private void tfE_MIDDLENAMEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_MIDDLENAMEFocusLost
        
        if (tfE_MIDDLENAME.getText().equals("")) {
            tfE_MIDDLENAME.setText("Enter Middle Name");
            tfE_MIDDLENAME.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfE_MIDDLENAMEFocusLost

    private void tfE_LASTNAMEFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_LASTNAMEFocusGained
        
        if (tfE_LASTNAME.getText().equals("Enter Last Name")) {
            tfE_LASTNAME.setText("");
            tfE_LASTNAME.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfE_LASTNAMEFocusGained

    private void tfE_LASTNAMEFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_LASTNAMEFocusLost
        
        if (tfE_LASTNAME.getText().equals("")) {
            tfE_LASTNAME.setText("Enter Last Name");
            tfE_LASTNAME.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfE_LASTNAMEFocusLost

    private void tfE_CONTACTNUMBERFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_CONTACTNUMBERFocusGained
        
        if (tfE_CONTACTNUMBER.getText().equals("Enter Contact Number")) {
            tfE_CONTACTNUMBER.setText("");
            tfE_CONTACTNUMBER.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfE_CONTACTNUMBERFocusGained

    private void tfE_CONTACTNUMBERFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_CONTACTNUMBERFocusLost
        
        if (tfE_CONTACTNUMBER.getText().equals("")) {
            tfE_CONTACTNUMBER.setText("Enter Contact Number");
            tfE_CONTACTNUMBER.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfE_CONTACTNUMBERFocusLost

    private void tfE_RELATIONSHIPFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_RELATIONSHIPFocusGained
        
        if (tfE_RELATIONSHIP.getText().equals("Enter Relationship")) {
            tfE_RELATIONSHIP.setText("");
            tfE_RELATIONSHIP.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfE_RELATIONSHIPFocusGained

    private void tfE_RELATIONSHIPFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfE_RELATIONSHIPFocusLost
        
        if (tfE_RELATIONSHIP.getText().equals("")) {
            tfE_RELATIONSHIP.setText("Enter Relationship");
            tfE_RELATIONSHIP.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfE_RELATIONSHIPFocusLost

    private void confirmBTNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_confirmBTNActionPerformed

        /*selectdate = ((JTextField)dcBIRTHDATE.getDateEditor().getUiComponent()).getText();
        patientData pData = new patientData(tfFIRSTNAME.getText(), tfMIDDLENAME.getText(), tfLASTNAME.getText(), tfCITYORMUNICIPALITY.getText(),
                                            tfPROVINCE.getText(), tfBARANGAY.getText(), tfSTREET.getText(), selectdate, tfCONTACTNUMBER.getText(), tfSEX.getText());
        */
        
        patientData pData = new patientData();
        pData.setP_Fname(tfFIRSTNAME.getText());
        pData.setP_Mname(tfMIDDLENAME.getText());    //OPTIONAL
        pData.setP_Lname(tfLASTNAME.getText());
        pData.setP_Sex(tfSEX.getText().toUpperCase());
        pData.setP_ContactNumber(tfCONTACTNUMBER.getText());
        
        selectdate = ((JTextField)dcBIRTHDATE.getDateEditor().getUiComponent()).getText();
        
        pData.setP_Birthdate(selectdate);
        pData.setP_Province(tfPROVINCE.getText());
        pData.setP_CityOrMunicipality(tfCITYORMUNICIPALITY.getText());
        pData.setP_Street(tfSTREET.getText());       //OPTIONAL
        pData.setP_Barangay(tfBARANGAY.getText());   //OPTIONAL

        employeeData eData = new employeeData();
        eData.setEmployee_ID((String) cbDOCTORID.getSelectedItem());

        roomData rData = new roomData();
        rData.setRoomID((String) cbROOMID.getSelectedItem());

        admissionData aData = new admissionData();
        aData.setD_EmployeeID((String) cbDOCTORID.getSelectedItem());
        aData.setBedID(bedPicker());
        aData.setRoomID((String) cbROOMID.getSelectedItem());
        aData.setPatient_ID(generatePatientID());
        aData.setAdmissionType((String) cbADMISSION_TYPE.getSelectedItem());
        aData.setAdmissionStatus("A");
        aData.setDiagnosis(tfDIAGNOSIS.getText());

        emergencyContact ecData = new emergencyContact();
        ecData.setEC_Fname(tfE_FIRSTNAME.getText());
        ecData.setEC_Mname(tfE_MIDDLENAME.getText());
        ecData.setEC_Lname(tfE_LASTNAME.getText());
        ecData.setEC_ContactNumber(tfE_CONTACTNUMBER.getText());
        ecData.setRelationshipToPatient(tfE_RELATIONSHIP.getText());

        String patientID = generatePatientID(); //GENERATE PATIENT ID
        String admissionID = generateAdmissionID();//GENERATE ADMISSION ID
        String bedID = aData.getBedID();
        String employeeID = aData.getD_EmployeeID();
        String roomID = aData.getRoomID();
        String aType = aData.getAdmissionType();
        String aStatus = aData.getAdmissionStatus();
        String aDiagnosis = aData.getDiagnosis();

        System.out.println(aDiagnosis);
        
        if (maxPatientDisplay() == false) {

            if (readmitChecker(readmitPatientID) == false || clearCheck == true) {

                if (patientvalueRequired() == true) {

                    try {

                        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                        //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
                        Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

                        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                        //   INSERT INTO PATIENT -- INSERT INTO PATIENT -- INSERT INTO PATIENT -- INSERT INTO PATIENT -- INSERT INTO PATIENT -- INSERT INTO PATIENT         //
                        String query = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "','" + pData.getP_Mname() + "','"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "','" + pData.getP_Barangay() + "','"
                                + pData.getP_Street() + "','" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";

                        String nullMname = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "',?,'"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "','" + pData.getP_Barangay() + "','"
                                + pData.getP_Street() + "','" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";

                        String nullBarangay = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "','" + pData.getP_Mname() + "','"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "',?,'"
                                + pData.getP_Street() + "','" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";

                        String nullStreet = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "','" + pData.getP_Mname() + "','"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "','" + pData.getP_Barangay() + "',?,"
                                + "'" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";

                        String nullMB = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "', ? ,'"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "', ? ,'"
                                + pData.getP_Street() + "','" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";

                        String nullMS = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "', ? ,'"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "','" + pData.getP_Barangay() + "', ? ,"
                                + "'" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";
                        
                        /*String nullBS = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "','" + pData.getP_Mname() + "','"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "', ?, ? ,"
                                + "'" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";
                        
                        String nullMBS = "INSERT INTO dbo.Patient VALUES('" + patientID + "','" + pData.getP_Fname() + "','" + "', ? ,'"
                                + pData.getP_Lname() + "','" + pData.getP_CityOrMunicipality() + "','" + pData.getP_Province() + "', ?, ? ,"
                                + "'" + pData.getP_Birthdate() + "','" + pData.getP_ContactNumber() + "','" + pData.getP_Sex() + "')";*/

                        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                        // INSERT INTO ADMISSION -- INSERT INTO ADMISSION -- INSERT INTO ADMISSION -- INSERT INTO ADMISSION -- INSERT INTO ADMISSION -- INSERT INTO ADMISSION/
                        String queryAdmission = "INSERT INTO dbo.Admission VALUES('" + admissionID + "','" + employeeID + "','" + bedID + "','"
                                + roomID + "','" + patientID + "','" + aType + "','" + aStatus + "','" + aDiagnosis + "',  getDate()   , ? )";

                        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                        // UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED -- UPDATE BED         //
                        String queryAdmission2 = "Update dbo.Bed set BedStatus = 'O' where BedID = '" + bedID + "'";

                        //////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
                        // EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY    EC-QUERY     //
                        String ecQuery = "INSERT INTO dbo.Emergency_Contact_Person VALUES ('" + patientID + "','" + ecData.getEC_ContactNumber() + "','" + ecData.getEC_Fname() + "','"
                                + ecData.getEC_Mname() + "','" + ecData.getEC_Lname() + "','" + ecData.getRelationshipToPatient() + "')";

                        String ecQuery_nullMname = "INSERT INTO dbo.Emergency_Contact_Person VALUES ('" + patientID + "','" + ecData.getEC_ContactNumber() + "','" + ecData.getEC_Fname() + "', ? ,'" + ecData.getEC_Lname() + "','" + ecData.getRelationshipToPatient() + "')";

                        if (tfMIDDLENAME.getText().equals("Enter Middle Name")) {

                            if (tfBARANGAY.getText().equals("Enter Barangay")) {

                                if (tfSTREET.getText().equals("Enter Street")) {

                                    JOptionPane.showMessageDialog(null, "Only one in either Barangay or Street must be null", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                    return;

                                } else { //WALANG MNAME, BARANGAY, PERO MAY VALUE SI STREET

                                    if (ecCheck == true) {

                                        if (emergencyContactChecker() == true) {

                                            if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {
                                                PreparedStatement pst = conn.prepareStatement(nullMB);
                                                PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                                PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                                PreparedStatement pst4 = conn.prepareStatement(ecQuery_nullMname);

                                                pst.setString(1, null);
                                                pst.setString(2, null);
                                                pst.execute();
                                                pst2.setString(1, null);
                                                pst2.execute();
                                                pst3.execute();
                                                pst4.setString(1, null);
                                                pst4.execute();

                                                JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                            } else {
                                                PreparedStatement pst = conn.prepareStatement(nullMB);
                                                PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                                PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                                PreparedStatement pst4 = conn.prepareStatement(ecQuery);

                                                pst.setString(1, null);
                                                pst.setString(2, null);
                                                pst.execute();
                                                pst2.setString(1, null);
                                                pst2.execute();
                                                pst3.execute();
                                                pst4.execute();

                                                JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                            }
                                            
                                            clearTf();
                                            jCheckBox1.setSelected(false);
                                            dcBIRTHDATE.setCalendar(null);                                         

                                        } 
                                        
                                        else {

                                            JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                            return;

                                        }
                                    }

                                    PreparedStatement pst = conn.prepareStatement(nullMB);
                                    PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                    PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);

                                    pst.setString(1, null);
                                    pst.setString(2, null);
                                    pst.execute();
                                    pst2.setString(1, null);
                                    pst2.execute();
                                    pst3.execute();

                                    JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    clearTf();
                                    jCheckBox1.setSelected(false);
                                    dcBIRTHDATE.setCalendar(null);

                                }

                            } else if (tfSTREET.getText().equals("Enter Street")) { //WALANG VALUE SI MNAME, STREET, MAY VALUE SI BARANGAY

                                if (ecCheck == true) {

                                    if (emergencyContactChecker() == true) {

                                        if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {

                                            PreparedStatement pst = conn.prepareStatement(nullMS);
                                            PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                            PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                            PreparedStatement pst4 = conn.prepareStatement(ecQuery_nullMname);

                                            pst.setString(1, null);
                                            pst.setString(2, null);
                                            pst.execute();
                                            pst2.setString(1, null);
                                            pst2.execute();
                                            pst3.execute();
                                            pst4.setString(1, null);
                                            pst4.execute();

                                            JOptionPane.showMessageDialog(null, "Record Added Successfully");

                                        } 
                                        
                                        else {

                                            PreparedStatement pst = conn.prepareStatement(nullMS);
                                            PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                            PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                            PreparedStatement pst4 = conn.prepareStatement(ecQuery);

                                            pst.setString(1, null);
                                            pst.setString(2, null);
                                            pst.execute();
                                            pst2.setString(1, null);
                                            pst2.execute();
                                            pst3.execute();
                                            pst4.execute();

                                            JOptionPane.showMessageDialog(null, "Record Added Successfully");

                                        }
                                        
                                        clearTf();
                                        jCheckBox1.setSelected(false);
                                        dcBIRTHDATE.setCalendar(null);

                                    } else {

                                        JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                        return;

                                    }
                                } 
                                
                                else {

                                    PreparedStatement pst = conn.prepareStatement(nullMS);
                                    PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                    PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);

                                    pst.setString(1, null);
                                    pst.setString(2, null);
                                    pst.execute();
                                    pst2.setString(1, null);
                                    pst2.execute();
                                    pst3.execute();

                                    JOptionPane.showMessageDialog(null, "Record Added Successfully");

                                    clearTf();
                                    jCheckBox1.setSelected(false);
                                    dcBIRTHDATE.setCalendar(null);
                                    
                                }

                            }

                            /*  else if ((!tfSTREET.getText().equals("Enter Street")) && !(tfBARANGAY.getText().equals("Enter Barangay"))) {
                   
                                 JOptionPane.showMessageDialog(null, "Only Barangay or Street must have a value", "ERROR", JOptionPane.ERROR_MESSAGE);
                                 return;
                                 
                          } */ //WALANNG VALUE MNAME, MAY VALUE STREET AT BARANGAY
                            if (ecCheck == true) {

                                if (emergencyContactChecker() == true) {

                                    if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {
                                        PreparedStatement pst = conn.prepareStatement(nullMname);
                                        PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                        PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                        PreparedStatement pst4 = conn.prepareStatement(ecQuery_nullMname);

                                        pst.setString(1, null);
                                        pst.execute();
                                        pst2.setString(1, null);
                                        pst2.execute();
                                        pst3.execute();
                                        pst4.setString(1, null);
                                        pst4.execute();
                                        JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    } 
                                    
                                    else {
                                        PreparedStatement pst = conn.prepareStatement(nullMname);
                                        PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                        PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                        PreparedStatement pst4 = conn.prepareStatement(ecQuery);

                                        pst.setString(1, null);
                                        pst.execute();
                                        pst2.setString(1, null);
                                        pst2.execute();
                                        pst3.execute();
                                        pst4.execute();
                                        JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    }

                                    clearTf();
                                    jCheckBox1.setSelected(false);
                                    dcBIRTHDATE.setCalendar(null);
                                    
                                } else {

                                    JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                    return;

                                }
                            } else {
                                PreparedStatement pst = conn.prepareStatement(nullMname);
                                PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);

                                pst.setString(1, null);
                                pst.execute();
                                pst2.setString(1, null);
                                pst2.execute();
                                pst3.execute();
                                JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                
                                clearTf();
                                jCheckBox1.setSelected(false);
                                dcBIRTHDATE.setCalendar(null);
                                
                            }

                        } else if (tfBARANGAY.getText().equals("Enter Barangay")) {

                            if (tfSTREET.getText().equals("Enter Street")) {

                                JOptionPane.showMessageDialog(null, "Only Barangay or Street must be null", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);

                            } else { //MAY VALUE MIDDLENAME, MAY VALUE STREET, WALANG BARANGAY

                                if (ecCheck == true) {

                                    if (emergencyContactChecker() == true) {

                                        if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {
                                            PreparedStatement pst = conn.prepareStatement(nullBarangay);
                                            PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                            PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                            PreparedStatement pst4 = conn.prepareStatement(ecQuery_nullMname);

                                            pst.setString(1, null);
                                            pst.execute();
                                            pst2.setString(1, null);
                                            pst2.execute();
                                            pst3.execute();
                                            pst4.setString(1, null);
                                            pst4.execute();
                                            JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                        } 
                                        
                                        else {
                                            PreparedStatement pst = conn.prepareStatement(nullBarangay);
                                            PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                            PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                            PreparedStatement pst4 = conn.prepareStatement(ecQuery);

                                            pst.setString(1, null);
                                            pst.execute();
                                            pst2.setString(1, null);
                                            pst2.execute();
                                            pst3.execute();
                                            pst4.execute();
                                            JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                        }

                                        clearTf();
                                        jCheckBox1.setSelected(false);
                                        dcBIRTHDATE.setCalendar(null);
                                        
                                    } else {

                                        JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                        return;

                                    }
                                } else {
                                    PreparedStatement pst = conn.prepareStatement(nullBarangay);
                                    PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                    PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);

                                    pst.setString(1, null);
                                    pst.execute();
                                    pst2.setString(1, null);
                                    pst2.execute();
                                    pst3.execute();
                                    JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    
                                    clearTf();
                                    jCheckBox1.setSelected(false);
                                    dcBIRTHDATE.setCalendar(null);
                                    
                                }

                            }

                        } else if (tfSTREET.getText().equals("Enter Street")) { //MAY MNAME, MAY BARANGAY, WALANG STREET

                            if (ecCheck == true) {

                                if (emergencyContactChecker() == true) {

                                    if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {
                                        PreparedStatement pst = conn.prepareStatement(nullStreet);
                                        PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                        PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                        PreparedStatement pst4 = conn.prepareStatement(ecQuery_nullMname);

                                        pst.setString(1, null);
                                        pst.execute();
                                        pst2.setString(1, null);
                                        pst2.execute();
                                        pst3.execute();
                                        pst4.setString(1, null);
                                        pst4.execute();
                                        JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    } else {
                                        PreparedStatement pst = conn.prepareStatement(nullStreet);
                                        PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                        PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                        PreparedStatement pst4 = conn.prepareStatement(ecQuery);

                                        pst.setString(1, null);
                                        pst.execute();
                                        pst2.setString(1, null);
                                        pst2.execute();
                                        pst3.execute();
                                        pst4.execute();
                                        JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    }

                                    clearTf();
                                    jCheckBox1.setSelected(false);
                                    dcBIRTHDATE.setCalendar(null);
                                    
                                } else {

                                    JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                    return;

                                }
                            } else {
                                PreparedStatement pst = conn.prepareStatement(nullStreet);
                                PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);

                                pst.setString(1, null);
                                pst.execute();
                                pst2.setString(1, null);
                                pst2.execute();
                                pst3.execute();
                                JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                
                                clearTf();
                                jCheckBox1.setSelected(false);
                                dcBIRTHDATE.setCalendar(null);
                                
                            }

                        } else {

                            if (ecCheck == true) {

                                if (emergencyContactChecker() == true) {

                                    if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {

                                        PreparedStatement pst = conn.prepareStatement(query);
                                        PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                        PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                        PreparedStatement pst4 = conn.prepareStatement(ecQuery_nullMname);

                                        pst.execute();
                                        pst2.setString(1, null);
                                        pst2.execute();
                                        pst3.execute();
                                        pst4.setString(1, null);
                                        pst4.execute();
                                        JOptionPane.showMessageDialog(null, "Record Added Successfully");

                                    } 
                                    
                                    else {
                                        
                                        PreparedStatement pst = conn.prepareStatement(query);
                                        PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                        PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);
                                        PreparedStatement pst4 = conn.prepareStatement(ecQuery);

                                        pst.execute();
                                        pst2.setString(1, null);
                                        pst2.execute();
                                        pst3.execute();
                                        pst4.execute();
                                        JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                    }

                                    clearTf();
                                    jCheckBox1.setSelected(false);
                                    dcBIRTHDATE.setCalendar(null);
                                    
                                } else {

                                    JOptionPane.showMessageDialog(null, "Please complete all required fields.", "ERROR: Value Required", JOptionPane.ERROR_MESSAGE);
                                    return;

                                }
                            } 
                            
                            else {
                               
                                PreparedStatement pst = conn.prepareStatement(query);
                                PreparedStatement pst2 = conn.prepareStatement(queryAdmission);
                                PreparedStatement pst3 = conn.prepareStatement(queryAdmission2);

                                pst.execute();
                                pst2.setString(1, null);
                                pst2.execute();
                                pst3.execute();
                                JOptionPane.showMessageDialog(null, "Record Added Successfully");
                                
                                clearTf();
                                jCheckBox1.setSelected(false);
                                dcBIRTHDATE.setCalendar(null);
                                
                            }

                        }

                    } catch (Exception e) {

                        System.out.println("Problem found on confirm button: \n" + e);

                    }

                    //// EC
                }
            } else {

                try {

                    Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                    //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
                    Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

                    /////////////////////////////////////////////////////////////////////////////                                      
                    
                    if (ecCheck == true) {
                        
                        if (emergencyContactChecker() == true) {

                            
                            String ecQuery = "INSERT INTO dbo.Emergency_Contact_Person VALUES ('" + readmitPatientID + "','" + ecData.getEC_ContactNumber() + "','" + ecData.getEC_Fname() + "','"
                                + ecData.getEC_Mname() + "','" + ecData.getEC_Lname() + "','" + ecData.getRelationshipToPatient() + "')";

                            String ecQuery_nullMname = "INSERT INTO dbo.Emergency_Contact_Person VALUES ('" + readmitPatientID + "','" + ecData.getEC_ContactNumber() + "','" + ecData.getEC_Fname() + "', ? ,'" + ecData.getEC_Lname() + "','" + ecData.getRelationshipToPatient() + "')";
                            
                                    if (tfE_MIDDLENAME.getText().equals("Enter Middle Name")) {

                                        PreparedStatement pstNew = conn.prepareStatement(ecQuery_nullMname);
                                        pstNew.setString(1, null);
                                        pstNew.execute();

                                    } 
                                    
                                    else {

                                        PreparedStatement pstNew = conn.prepareStatement(ecQuery);
                                        pstNew.execute();
                                        
                                    }
                        }
                        
                        else {
                            
                            return;
                            
                        }
                        
                    }
                    
                    /////////////////////////////////////////////////////////////////////////////
                    
                    if (!tfFIRSTNAME.getText().equals(ra_FName)) {

                        String upd = "UPDATE dbo.Patient SET FName = '" + tfFIRSTNAME.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfMIDDLENAME.getText().equals(ra_MName)) {

                        String upd = "UPDATE dbo.Patient SET MName = '" + tfMIDDLENAME.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfLASTNAME.getText().equals(ra_LName)) {

                        String upd = "UPDATE dbo.Patient SET LName = '" + tfLASTNAME.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfSEX.getText().equals(ra_Sex)) {

                        String upd = "UPDATE dbo.Patient SET Sex = '" + tfSEX.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfCONTACTNUMBER.getText().equals(ra_ContactNumber)) {

                        String upd = "UPDATE dbo.Patient SET Contact_Number = '" + tfCONTACTNUMBER.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (selectdate != ra_DateOfBirth) {

                        String upd = "UPDATE dbo.Patient SET BirthDate = '" + selectdate + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfPROVINCE.getText().equals(ra_Province)) {

                        String upd = "UPDATE dbo.Patient SET Province = '" + tfPROVINCE.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfCITYORMUNICIPALITY.getText().equals(ra_CityOrMunicipality)) {

                        String upd = "UPDATE dbo.Patient SET CityOrMunicipality = '" + tfCITYORMUNICIPALITY.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfSTREET.getText().equals(ra_Street)) {

                        String upd = "UPDATE dbo.Patient SET Street = '" + tfSTREET.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    if (!tfBARANGAY.getText().equals(ra_Barangay)) {

                        String upd = "UPDATE dbo.Patient SET Barangay = '" + tfBARANGAY.getText() + "' WHERE Patient_ID = '" + readmitPatientID + "'";
                        PreparedStatement pst = conn.prepareStatement(upd);
                        pst.execute();

                    }

                    String queryAdmission = "INSERT INTO dbo.Admission VALUES('" + admissionID + "','" + employeeID + "','" + bedID + "','"
                            + roomID + "','" + readmitPatientID + "','" + aType + "','" + aStatus + "',  getDate()   , ? )";
                    PreparedStatement pst = conn.prepareStatement(queryAdmission);
                    pst.setString(1, null);
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "Record Added Successfully");
                    
                    clearTf();
                    jCheckBox1.setSelected(false);
                    dcBIRTHDATE.setCalendar(null);

                    String updateReadmitBed = "UPDATE Bed SET BedStatus = 'O' WHERE BedID = '" + bedID + "'";
                    PreparedStatement pstReadmitBed = conn.prepareStatement(updateReadmitBed);
                    pstReadmitBed.execute();
                    
                    
                } 
                
                catch (Exception e) {

                    System.out.println("Problem found on confirm button: \n" + e);;

                }

            }

            try {

                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
                Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

                Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

                String roomDBRQuery = "SELECT COUNT (*) as countRecord from dbo.Admission where RoomID = '" + rData.getRoomID() + "' and AdmissionStatus = 'A'";
                ResultSet res = st.executeQuery(roomDBRQuery);

                res.next();
                int countOfRoomCapacity = res.getInt("countRecord");
                String identifyRoom = rData.getRoomID().replaceAll("[^A-Za-z]+", "");

                if (identifyRoom.equalsIgnoreCase("DR") || identifyRoom.equalsIgnoreCase("SR")) {

                    if (countOfRoomCapacity == 1) {

                        String updateRoomQuery = "UPDATE Room SET RoomStatus = 'F' WHERE RoomID = '" + rData.getRoomID() + "'";
                        PreparedStatement updateRoom = conn.prepareStatement(updateRoomQuery);
                        updateRoom.execute();

                    }

                } else if (identifyRoom.equalsIgnoreCase("DBR")) {

                    if (countOfRoomCapacity == 2) {

                        String updateRoomQuery = "UPDATE Room SET RoomStatus = 'F' WHERE RoomID = '" + rData.getRoomID() + "'";
                        PreparedStatement updateRoom = conn.prepareStatement(updateRoomQuery);
                        updateRoom.execute();

                    }

                } else if (identifyRoom.equalsIgnoreCase("QR")) {

                    if (countOfRoomCapacity == 4) {

                        String updateRoomQuery = "UPDATE Room SET RoomStatus = 'F' WHERE RoomID = '" + rData.getRoomID() + "'";
                        PreparedStatement updateRoom = conn.prepareStatement(updateRoomQuery);
                        updateRoom.execute();

                    }

                }

                cbROOMID.removeAllItems();

                res = st.executeQuery("SELECT RoomID from dbo.Room WHERE RoomStatus = 'A' ORDER BY RoomID");
                List<String> roomID2 = new ArrayList<String>();

                while (res.next()) {

                    roomID2.add(res.getString(1));

                }

                res = st.executeQuery("SELECT COUNT (*) as countRecord from dbo.Room WHERE RoomStatus = 'A'");
                res.next();
                int countRoom = res.getInt("countRecord");

                for (int x = 0; x < countRoom; x++) {

                    cbROOMID.addItem(roomID2.get(x));

                }

            } 
            
            catch (Exception e) {

                System.out.println("Problem found on confirm button: \n" + e);

            }

        }

        /*clearTf();
        jCheckBox1.setSelected(false);
        dcBIRTHDATE.setCalendar(null);*/
        
    }//GEN-LAST:event_confirmBTNActionPerformed

    private void btnDISCHARGEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDISCHARGEActionPerformed
      
        if (cbPATIENT_DISCHARGE.getItemCount() == 0) {
            
            tfSELECTEDAD.setText("");
            tfSELECTEDFN.setText("");
            tfSELECTEDMN.setText("");
            tfSELECTEDLN.setText("");
            JOptionPane.showMessageDialog(null, "There are no currently admitted patients.", "Discharge Failed", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;
            
            int confirmDischarge = JOptionPane.showConfirmDialog(null, "Continue Discharge?", "Continue", JOptionPane.YES_NO_OPTION);
            
            if (confirmDischarge == 0) {
                
            String findBedQuery = "SELECT TOP 1 BedID from dbo.Admission WHERE Patient_ID = '" + cbPATIENT_DISCHARGE.getSelectedItem() + "' ORDER BY AdmissionID DESC";
            res = st.executeQuery(findBedQuery);
            res.next();
            String updateBedQuery = "UPDATE dbo.Bed SET BedStatus = 'A' WHERE BedID = '" + res.getString("BedID") + "'";
            PreparedStatement pstUpdateBed = conn.prepareStatement(updateBedQuery);
            pstUpdateBed.execute();

            String findRoomQuery = "SELECT RoomID from dbo.Admission WHERE Patient_ID = '" + cbPATIENT_DISCHARGE.getSelectedItem() + "'";
            res = st.executeQuery(findRoomQuery);
            res.next();
            String updateRoomQuery = "UPDATE dbo.Room SET RoomStatus = 'A' WHERE RoomID = '" + res.getString("RoomID") + "'";
            PreparedStatement pstUpdateRoom = conn.prepareStatement(updateRoomQuery);
            pstUpdateRoom.execute();

            String query = "UPDATE dbo.Admission SET AdmissionStatus = 'D' WHERE Patient_ID = '" + cbPATIENT_DISCHARGE.getSelectedItem() + "'";

            PreparedStatement pst = conn.prepareStatement(query);
            pst.execute();    
               
            String query2 = "UPDATE dbo.Admission SET DischargeDateTime = getDate() WHERE Patient_ID = '" + cbPATIENT_DISCHARGE.getSelectedItem() + "'";
            PreparedStatement pst2 = conn.prepareStatement(query2);
            pst2.execute();
            JOptionPane.showMessageDialog(null, "Patient Discharged Successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            
            PreparedStatement pstDeleteEC = conn.prepareStatement ("DELETE FROM Emergency_Contact_Person WHERE Patient_ID = '" + cbPATIENT_DISCHARGE.getSelectedItem() + "'");
            pstDeleteEC.execute();
            
            }
            
            res = st.executeQuery("SELECT AdmissionID, Patient_ID, D_EmployeeID, BedID, RoomID from dbo.ADMISSION WHERE AdmissionStatus = 'A'");
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;
            while (res.next()) {
                for (int i = 0; i < col; i++) {
                    rowData[r][i] = res.getString(i + 1);
                }
                r++;
            }
            String[] columnName = {"AdmissionID", "Patient_ID", "D_EmployeeID", "BedID", "RoomID"};
            DefaultTableModel model = (DefaultTableModel) tbDISCHARGE.getModel();
            model.setDataVector(rowData, columnName);

            res = st.executeQuery("SELECT Patient_ID from dbo.Admission WHERE AdmissionStatus = 'A' ORDER BY Patient_ID");
            List<String> admittedPatientList = new ArrayList<String>();
            while (res.next()) {
                admittedPatientList.add(res.getString(1));
            }

            cbPATIENT_DISCHARGE.removeAllItems();

            res = st.executeQuery("SELECT COUNT (Patient_ID ) as countRecord from dbo.Admission WHERE AdmissionStatus = 'A'");
            res.next();
            int count = res.getInt("countRecord");

            for (int x = 0; x < count; x++) {

                cbPATIENT_DISCHARGE.addItem(admittedPatientList.get(x));

            }

            
        } 
        
        catch (Exception e) {
            System.out.println("Discharge Button problem: \n" + e);

        }
    }//GEN-LAST:event_btnDISCHARGEActionPerformed

    private void ass_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ass_btnActionPerformed

        try {
            
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            
            String query = "INSERT INTO dbo.Assistance VALUES ('" + generateAssistanceCode() + "','" + cbPATIENTID.getSelectedItem() + "','" + cbNURSEID.getSelectedItem() + "','" + cbASSTYPE.getSelectedItem() + "', getDate() )";

            PreparedStatement pst = conn.prepareStatement(query);
            pst.execute();

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            //ResultSet res = st.executeQuery ("SELECT * from dbo.NURSE");
            ResultSet res = st.executeQuery("SELECT AssistanceCode, N_EmployeeID, Patient_ID, AssistanceType, AssistanceDate FROM dbo.Assistance ORDER BY AssistanceCode");
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Assistance Code", "N_EmloyeeID", "Patient ID", "AssistanceType", "AssistanceDate"};
            DefaultTableModel model = (DefaultTableModel) tbASSISTANCE.getModel();
            model.setDataVector(rowData, columnName);

        } 
        
        catch (Exception e) {
            System.out.print("Discharge Button problem: \n" + e + "\n");
        }


    }//GEN-LAST:event_ass_btnActionPerformed

    private void readmit_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_readmit_btnActionPerformed

        boolean check = false;
        clearCheck = false;

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;

            //invalidation
            readmitPatientID = "P-" + JOptionPane.showInputDialog(null, "Enter Patient ID: \nP-", "Patient Re-Admission", JOptionPane.QUESTION_MESSAGE);
            
            if (readmitChecker(readmitPatientID) == true) {

                System.out.println("TRUE");
                //res = st.executeQuery ("SELECT Patient_ID, Fname, Mname, Lname, CityOrMunicipality, Province, Barangay, Street, Birthdate, Contact_Number, Sex from dbo.Patient WHERE Patient_ID = '" + pID + "'");
                res = st.executeQuery("SELECT Fname from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                //String [] temp = res.getString("Patient_ID, Fname, Mname, Lname, CityOrMunicipality, Province, Barangay, Street, Birthdate, Contact_Number, Sex");         
                String temp = res.getString("Fname");
                tfFIRSTNAME.setText(temp);
                ra_FName = tfFIRSTNAME.getText();
                //tfFIRSTNAME.setEditable(false);

                res = st.executeQuery("SELECT Mname from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Mname");
                tfMIDDLENAME.setText(temp);
                ra_MName = tfMIDDLENAME.getText();

                res = st.executeQuery("SELECT Lname from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Lname");
                tfLASTNAME.setText(temp);
                ra_LName = tfLASTNAME.getText();

                res = st.executeQuery("SELECT CityOrMunicipality from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("CityOrMunicipality");
                tfCITYORMUNICIPALITY.setText(temp);
                ra_CityOrMunicipality = tfCITYORMUNICIPALITY.getText();

                res = st.executeQuery("SELECT Province from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Province");
                tfPROVINCE.setText(temp);
                ra_Province = tfPROVINCE.getText();

                res = st.executeQuery("SELECT Barangay from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Barangay");
                tfBARANGAY.setText(temp);
                ra_Barangay = tfBARANGAY.getText();

                res = st.executeQuery("SELECT Street from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Street");
                tfSTREET.setText(temp);

                res = st.executeQuery("SELECT Birthdate from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Birthdate");
                java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(temp);
                dcBIRTHDATE.setDate(date);
                //tfDATEOFBIRTH.setText(temp);

                res = st.executeQuery("SELECT Contact_Number from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Contact_Number");
                tfCONTACTNUMBER.setText(temp);

                res = st.executeQuery("SELECT Sex from dbo.Patient WHERE Patient_ID = '" + readmitPatientID + "'");
                res.next();
                temp = res.getString("Sex");
                tfSEX.setText(temp);

            } 
            
            else {

                JOptionPane.showMessageDialog(null, "Please enter a valid or existing Patient ID.", "Error", JOptionPane.ERROR_MESSAGE);

            }

        } 
        
        catch (Exception e) {

            System.out.println("Problem on Readmit Button: \n" + e + "\n");

        }
    }//GEN-LAST:event_readmit_btnActionPerformed

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed

        clearTf();
        jCheckBox1.setSelected (false);
        clearCheck = true;
        dcBIRTHDATE.setCalendar(null);

    }//GEN-LAST:event_clear_btnActionPerformed

    private void jCheckBox1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jCheckBox1ItemStateChanged

        if (jCheckBox1.isSelected()) {

            tfE_FIRSTNAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
            tfE_FIRSTNAME.setForeground(Color.GRAY);
            tfE_FIRSTNAME.setText("Enter First Name");

            tfE_MIDDLENAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
            tfE_MIDDLENAME.setForeground(Color.GRAY);
            tfE_MIDDLENAME.setText("Enter Middle Name");

            tfE_LASTNAME.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
            tfE_LASTNAME.setForeground(Color.GRAY);
            tfE_LASTNAME.setText("Enter Last Name");

            tfE_CONTACTNUMBER.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
            tfE_CONTACTNUMBER.setForeground(Color.GRAY);
            tfE_CONTACTNUMBER.setText("Enter Contact Number");

            tfE_RELATIONSHIP.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.decode("#8A0917")));
            tfE_RELATIONSHIP.setForeground(Color.GRAY);
            tfE_RELATIONSHIP.setText("Enter Relationship");
            
            tfE_FIRSTNAME.setFocusable(true);
            tfE_MIDDLENAME.setFocusable(true);
            tfE_LASTNAME.setFocusable(true);
            tfE_RELATIONSHIP.setFocusable(true);
            tfE_CONTACTNUMBER.setFocusable(true);

            ecCheck = true;

        } else {
            
            tfE_FIRSTNAME.setFocusable(false);
            tfE_MIDDLENAME.setFocusable(false);
            tfE_LASTNAME.setFocusable(false);
            tfE_RELATIONSHIP.setFocusable(false);
            tfE_CONTACTNUMBER.setFocusable(false);

            tfE_FIRSTNAME.setText("");
            tfE_MIDDLENAME.setText("");
            tfE_LASTNAME.setText("");
            tfE_RELATIONSHIP.setText("");
            tfE_CONTACTNUMBER.setText("");

            ecCheck = false;

        }

    }//GEN-LAST:event_jCheckBox1ItemStateChanged

    private void Db_patientRecordBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Db_patientRecordBtnActionPerformed

        a_list_btnActionPerformed(evt);

    }//GEN-LAST:event_Db_patientRecordBtnActionPerformed

    private void cbSEARCH_AdItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbSEARCH_AdItemStateChanged

        String cbsValue = (String) cbSEARCH_Ad.getSelectedItem();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            String queryAllRec = "SELECT * FROM dbo.Admission";

            String queryCurAd = "SELECT * FROM Admission WHERE AdmissionStatus = 'A'";

            String queryDisc = "SELECT * FROM Admission WHERE AdmissionStatus = 'D'";

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res = st.executeQuery("SELECT * from dbo.ADMISSION");
            String countQuery;

            if (cbsValue.equals("All Records")) {
                
                res = st.executeQuery(queryAllRec);
                countQuery = "SELECT COUNT (*) as countRecord from dbo.Admission";
                
            } 
            
            else if (cbsValue.equals("Currently Admitted Patients")) {
                
                res = st.executeQuery(queryCurAd);
                countQuery = "SELECT COUNT (*) as countRecord from dbo.Admission WHERE AdmissionStatus = 'A'";
                
            } 
            
            else {
                
                res = st.executeQuery(queryDisc);
                countQuery = "SELECT COUNT (*) as countRecord from dbo.Admission WHERE AdmissionStatus = 'D'";
                
            }

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"AdmissionID", "D_EmployeeID", "BedID", "RoomID", "Patient_ID", "AdmissionType", "AdmissionStaus", "Diagnosis", "AdmissionDateTime", "DischargeDateTime",};
            DefaultTableModel model = (DefaultTableModel) tbADMISSION.getModel();
            model.setDataVector(rowData, columnName);
            
            res = st.executeQuery(countQuery);
            res.next();
            String recordCount = Integer.toString(res.getInt("countRecord"));
            countPatients.setText(recordCount);
        
        } 
        
        catch (Exception e) {

            System.out.println("Problem on Combo Box Admission: \n" + e + "\n");

        }

    }//GEN-LAST:event_cbSEARCH_AdItemStateChanged

    private void cbSEARCH_PatItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbSEARCH_PatItemStateChanged

        String cbpValue = (String) cbSEARCH_Pat.getSelectedItem();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            String queryAllRec = "SELECT * FROM dbo.Patient";

            String queryCurAd = "SELECT Patient.Patient_ID, Fname, Mname, Lname, CityOrMunicipality, Province, Barangay, Street, Birthdate, Contact_Number, Sex "
                    + "FROM Patient JOIN Admission on Patient.Patient_ID = Admission.Patient_ID WHERE AdmissionStatus = 'A'; ";

            String queryDisc = "SELECT DISTINCT Patient.Patient_ID, Fname, Mname, Lname, CityOrMunicipality, Province, Barangay, Street, Birthdate, Contact_Number, Sex "
                    + "FROM dbo.Patient JOIN Admission on Admission.Patient_ID = Patient.Patient_ID WHERE Admission.Patient_ID NOT IN (SELECT Admission.Patient_ID from Admission WHERE AdmissionStatus = 'A')";
            
            String countQuery = null;

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res = st.executeQuery("SELECT * from dbo.ADMISSION");

            if (cbpValue.equals("All Patients")) {
                res = st.executeQuery(queryAllRec);
                countQuery = "SELECT COUNT (*) as countRecord from dbo.Patient";
            } 
            else if (cbpValue.equals("Currently Admitted Patients")) {
                res = st.executeQuery(queryCurAd);
                countQuery = "SELECT COUNT (Patient_ID) as countRecord from dbo.Admission WHERE AdmissionStatus = 'A'";
            } 
            else {
                res = st.executeQuery(queryDisc);
                countQuery = "SELECT COUNT (DISTINCT Patient_ID) as countRecord from dbo.Admission WHERE Admission.Patient_ID NOT IN (SELECT Admission.Patient_ID from Admission WHERE AdmissionStatus = 'A')";
            }

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Patient.Patient_ID", "Fname", "Mname", "Lname", "CityOrMunicipality", "Province", "Barangay", "Street", "Birthdate", "Contact_Number", "Sex"};
            DefaultTableModel model = (DefaultTableModel) tbPATIENTS.getModel();
            model.setDataVector(rowData, columnName);
            
            res = st.executeQuery(countQuery);
            res.next();
            String recordCount = Integer.toString(res.getInt("countRecord"));
            countPatients2.setText(recordCount);
            
        } 
        
        catch (Exception e) {

            System.out.println("Combo Box Search Patient Problem: \n" + e + "\n");

        }


    }//GEN-LAST:event_cbSEARCH_PatItemStateChanged

    private void tfSEARCH_AdFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_AdFocusGained
        
        if (tfSEARCH_Ad.getText().equals("Search Admission or Patient ID")) {
            tfSEARCH_Ad.setText("");
            tfSEARCH_Ad.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfSEARCH_AdFocusGained

    private void tfSEARCH_AdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_AdFocusLost
        
        if (tfSEARCH_Ad.getText().equals("")) {
            tfSEARCH_Ad.setText("Search Admission or Patient ID");
            tfSEARCH_Ad.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfSEARCH_AdFocusLost

    private void tfSEARCH_AdKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSEARCH_AdKeyReleased

        String temp = tfSEARCH_Ad.getText();
        temp = temp.toUpperCase();
        String temp2 = temp.replaceAll("[^a-zA-Z]", "");

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;
            String query = null;

            if (cbSEARCH_Ad.getSelectedItem().equals("All Records")) {

                if (temp2.equalsIgnoreCase("A")) {
                    query = "SELECT * from dbo.ADMISSION WHERE AdmissionID like '%" + temp + "%'";
                }
                else if (temp2.equalsIgnoreCase("P")) {
                    query = "SELECT * from dbo.ADMISSION WHERE Patient_ID like '%" + temp + "%'";
                }    
                
            } 
            
            else if (cbSEARCH_Ad.getSelectedItem().equals("Currently Admitted Patients")) {

                if (temp2.equalsIgnoreCase("A")) {
                    query = "SELECT * from dbo.ADMISSION WHERE AdmissionID like '%" + temp + "%' AND AdmissionStatus = 'A'";
                }
                else if (temp2.equalsIgnoreCase("P")) {
                    query = "SELECT * from dbo.ADMISSION WHERE Patient_ID like '%" + temp + "%' AND AdmissionStatus = 'A'";
                }

            } 
            
            else if (cbSEARCH_Ad.getSelectedItem().equals("Discharged Patients")) {

                if (temp2.equalsIgnoreCase("A")) {
                    query = "SELECT * from dbo.ADMISSION WHERE AdmissionID like '%" + temp + "%' AND AdmissionStatus = 'D'";
                }
                else if (temp2.equalsIgnoreCase("P")) {
                    query = "SELECT * from dbo.ADMISSION WHERE Patient_ID like '%" + temp + "%' AND AdmissionStatus = 'D'";
                }

            }

            res = st.executeQuery(query);
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"AdmissionID", "D_EmployeeID", "BedID", "RoomID", "Patient_ID", "AdmissionType", "AdmissionStaus", "Diagnosis","AdmissionDateTime", "DischargeDateTime",};
            DefaultTableModel model = (DefaultTableModel) tbADMISSION.getModel();
            model.setDataVector(rowData, columnName);

        } catch (Exception e) {

            System.out.println("Search Bar ad problem: \n" + e);

        }

    }//GEN-LAST:event_tfSEARCH_AdKeyReleased

    private void tfSEARCH_PatFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_PatFocusGained
        
        if (tfSEARCH_Pat.getText().equals("Search Patient ID")) {
            tfSEARCH_Pat.setText("");
            tfSEARCH_Pat.setForeground(Color.BLACK);
        }

    }//GEN-LAST:event_tfSEARCH_PatFocusGained

    private void tfSEARCH_PatFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_PatFocusLost
        
        if (tfSEARCH_Pat.getText().equals("")) {
            tfSEARCH_Pat.setText("Search Patient ID");
            tfSEARCH_Pat.setForeground(Color.GRAY);
        }

    }//GEN-LAST:event_tfSEARCH_PatFocusLost

    private void tfSEARCH_PatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSEARCH_PatKeyReleased

        String temp = tfSEARCH_Pat.getText();
        temp = temp.toUpperCase();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;
            String query = null;

            if (cbSEARCH_Pat.getSelectedItem().equals("All Patients")) {

                query = "SELECT * FROM dbo.Patient WHERE Patient_ID like '%" + temp + "%'";

            } else if (cbSEARCH_Pat.getSelectedItem().equals("Currently Admitted Patients")) {

                query = "SELECT Patient.Patient_ID, Fname, Mname, Lname, CityOrMunicipality, Province, Barangay, Street, Birthdate, Contact_Number, Sex "
                        + "FROM Patient JOIN Admission on Patient.Patient_ID = Admission.Patient_ID WHERE Admission.AdmissionStatus = 'A' AND Patient.Patient_ID like '%" + temp + "%'";

            } else if (cbSEARCH_Pat.getSelectedItem().equals("Discharged Patients")) {

                query = "SELECT DISTINCT Patient.Patient_ID, Fname, Mname, Lname, CityOrMunicipality, Province, Barangay, Street, Birthdate, Contact_Number, Sex "
                        + "FROM Patient JOIN Admission on Patient.Patient_ID = Admission.Patient_ID WHERE Admission.Patient_ID NOT IN (SELECT Admission.Patient_ID from Admission WHERE AdmissionStatus = 'A' ) AND Patient.Patient_ID like '%" + temp + "%'";

            }

            res = st.executeQuery(query);
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Patient.Patient_ID", "Fname", "Mname", "Lname", "CityOrMunicipality", "Province", "Barangay", "Street", "Birthdate", "Contact_Number", "Sex"};
            DefaultTableModel model = (DefaultTableModel) tbPATIENTS.getModel();
            model.setDataVector(rowData, columnName);

        } catch (Exception e) {

            System.out.println("Search Bar pat problem: \n" + e);

        }

    }//GEN-LAST:event_tfSEARCH_PatKeyReleased

    private void cbDBRItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDBRItemStateChanged

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDBR.getSelectedItem().equals("All Rooms")) {
                
            ResultSet res = st.executeQuery("SELECT * from dbo.Bed WHERE RoomID like 'DBR%'");

            res.last();
            int row3 = res.getRow();
            int col3 = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData3[][] = new String[row3][col3];
            int r3 = 0;

            while (res.next()) {

                for (int i = 0; i < col3; i++) {

                    rowData3[r3][i] = res.getString(i + 1);

                }

                r3++;
            }

            String[] columnName3 = {"BedID", "BedStatus", "RoomID"};
            DefaultTableModel model3 = (DefaultTableModel) tbDBR.getModel();
            model3.setDataVector(rowData3, columnName3);
                
            }
            
            else {
            String bedQuery = "SELECT BedID, BedStatus from dbo.Bed WHERE RoomID = '" + cbDBR.getSelectedItem() + "'";
            ResultSet res = st.executeQuery(bedQuery);

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"BedID", "BedStatus"};
            DefaultTableModel model = (DefaultTableModel) tbDBR.getModel();
            model.setDataVector(rowData, columnName);
            
            }
        } 
        catch (Exception e) {

            System.out.println("CB DBR Problem: " + e + "\n");

        }

    }//GEN-LAST:event_cbDBRItemStateChanged

    private void cbQRItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbQRItemStateChanged

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbQR.getSelectedItem().equals("All Rooms")) {
                
            ResultSet res = st.executeQuery("SELECT * from dbo.Bed WHERE RoomID like 'QR%'");

            res.last();
            int row3 = res.getRow();
            int col3 = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData3[][] = new String[row3][col3];
            int r3 = 0;

            while (res.next()) {

                for (int i = 0; i < col3; i++) {

                    rowData3[r3][i] = res.getString(i + 1);

                }

                r3++;
            }

            String[] columnName3 = {"BedID", "BedStatus", "RoomID"};
            DefaultTableModel model3 = (DefaultTableModel) tbQR.getModel();
            model3.setDataVector(rowData3, columnName3);
                
            }
            
            else {
            String bedQuery = "SELECT BedID, BedStatus from dbo.Bed WHERE RoomID = '" + cbQR.getSelectedItem() + "'";
            ResultSet res = st.executeQuery(bedQuery);

            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"BedID", "BedStatus"};
            DefaultTableModel model = (DefaultTableModel) tbQR.getModel();
            model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB QR Problem: " + e + "\n");

        }

    }//GEN-LAST:event_cbQRItemStateChanged

    private void DbDoctorsListsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DbDoctorsListsActionPerformed

        doctor_btnActionPerformed(evt);

    }//GEN-LAST:event_DbDoctorsListsActionPerformed

    private void Db_AddPatientBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Db_AddPatientBtnActionPerformed

        admit_btnActionPerformed(evt);

    }//GEN-LAST:event_Db_AddPatientBtnActionPerformed

    private void Db_DischargePatientbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Db_DischargePatientbtnActionPerformed

        discharge_btnActionPerformed(evt);

    }//GEN-LAST:event_Db_DischargePatientbtnActionPerformed

    private void DBNursebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DBNursebtnActionPerformed

        nurse_btnActionPerformed(evt);

    }//GEN-LAST:event_DBNursebtnActionPerformed

    private void Db_patientRecordBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Db_patientRecordBtnMouseEntered

        clearDbBtnHover();
        dbPatientRecordsHover.setVisible(true);

    }//GEN-LAST:event_Db_patientRecordBtnMouseEntered

    private void Db_patientRecordBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Db_patientRecordBtnMouseExited

        clearDbBtnHover();

    }//GEN-LAST:event_Db_patientRecordBtnMouseExited

    private void Db_DischargePatientbtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Db_DischargePatientbtnMouseEntered

        clearDbBtnHover();
        dbDischargePatientHover.setVisible(true);

    }//GEN-LAST:event_Db_DischargePatientbtnMouseEntered

    private void Db_DischargePatientbtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Db_DischargePatientbtnMouseExited

        clearDbBtnHover();

    }//GEN-LAST:event_Db_DischargePatientbtnMouseExited

    private void DBNursebtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DBNursebtnMouseEntered

        clearDbBtnHover();
        dbNurseListsHover.setVisible(true);

    }//GEN-LAST:event_DBNursebtnMouseEntered

    private void DBNursebtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DBNursebtnMouseExited

        clearDbBtnHover();

    }//GEN-LAST:event_DBNursebtnMouseExited

    private void Db_AddPatientBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Db_AddPatientBtnMouseEntered

        clearDbBtnHover();
        dbAdmitaPatientHover.setVisible(true);

    }//GEN-LAST:event_Db_AddPatientBtnMouseEntered

    private void Db_AddPatientBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Db_AddPatientBtnMouseExited

        clearDbBtnHover();

    }//GEN-LAST:event_Db_AddPatientBtnMouseExited

    private void DbDoctorsListsMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DbDoctorsListsMouseEntered

        clearDbBtnHover();
        dbDoctorsListsHover.setVisible(true);

    }//GEN-LAST:event_DbDoctorsListsMouseEntered

    private void DbDoctorsListsMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_DbDoctorsListsMouseExited

        clearDbBtnHover();

    }//GEN-LAST:event_DbDoctorsListsMouseExited

    private void tfCONTACTNUMBERKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfCONTACTNUMBERKeyPressed
        
        String value = tfCONTACTNUMBER.getText();
            int l = value.length();
            
            if (l <= 11 || evt.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
               
                tfCONTACTNUMBER.setEditable (true);
               
            }
            
            else {
                
                tfCONTACTNUMBER.setEditable (false);
                JOptionPane.showMessageDialog (null, "A contact number only has 11 digits. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                
            }
        
    }//GEN-LAST:event_tfCONTACTNUMBERKeyPressed

    private void tfCONTACTNUMBERKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfCONTACTNUMBERKeyTyped
        
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
        
    }//GEN-LAST:event_tfCONTACTNUMBERKeyTyped

    private void tfE_CONTACTNUMBERKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfE_CONTACTNUMBERKeyTyped
        
        if (!Character.isDigit(evt.getKeyChar())) {
            evt.consume();
        }
        
    }//GEN-LAST:event_tfE_CONTACTNUMBERKeyTyped

    private void tfE_CONTACTNUMBERKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfE_CONTACTNUMBERKeyPressed
        
        String value = tfE_CONTACTNUMBER.getText();
            int l = value.length();
            
            if (l <= 11 || evt.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
               
                tfE_CONTACTNUMBER.setEditable (true);
               
            }
            
            else {
                
                tfE_CONTACTNUMBER.setEditable (false);
                JOptionPane.showMessageDialog (null, "A contact number only has 11 digits. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                
            }
        
    }//GEN-LAST:event_tfE_CONTACTNUMBERKeyPressed

    private void ass_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ass_btnMouseEntered
        
        confirmBtnGrayHover.setVisible(true);
        
    }//GEN-LAST:event_ass_btnMouseEntered

    private void ass_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ass_btnMouseExited
        
        confirmBtnGrayHover.setVisible(false);
        
    }//GEN-LAST:event_ass_btnMouseExited

    private void readmit_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_readmit_btnMouseEntered
        
        readmitBtnHover.setVisible (true);
        
    }//GEN-LAST:event_readmit_btnMouseEntered

    private void readmit_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_readmit_btnMouseExited
        
        readmitBtnHover.setVisible (false);
        
    }//GEN-LAST:event_readmit_btnMouseExited

    private void clear_btnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clear_btnMouseEntered
        
        clearBtnHover.setVisible (true);
        
    }//GEN-LAST:event_clear_btnMouseEntered

    private void clear_btnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clear_btnMouseExited
        
        clearBtnHover.setVisible (false);
        
    }//GEN-LAST:event_clear_btnMouseExited

    private void confirmBTNMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confirmBTNMouseEntered
        
        confirmBtnHover.setVisible(true);
        
    }//GEN-LAST:event_confirmBTNMouseEntered

    private void confirmBTNMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confirmBTNMouseExited
        
        confirmBtnHover.setVisible(false);
        
    }//GEN-LAST:event_confirmBTNMouseExited

    private void btnDISCHARGEMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDISCHARGEMouseEntered
        
        dischargeHover.setVisible(true);
        
    }//GEN-LAST:event_btnDISCHARGEMouseEntered

    private void btnDISCHARGEMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDISCHARGEMouseExited
        
        dischargeHover.setVisible(false);
        
    }//GEN-LAST:event_btnDISCHARGEMouseExited

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutBtnActionPerformed
        
        int reply = JOptionPane.showConfirmDialog(null, "Are you sure you want to sign-out?", "Sign-Out", JOptionPane.YES_NO_OPTION);
            
        if (reply == JOptionPane.YES_OPTION) 
            this.dispose();    
        
    }//GEN-LAST:event_logoutBtnActionPerformed

    private void logoutBtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutBtnMouseEntered
        
        logoutBtnHover.setVisible(true);
        
    }//GEN-LAST:event_logoutBtnMouseEntered

    private void logoutBtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logoutBtnMouseExited
        
        logoutBtnHover.setVisible(false);
        
    }//GEN-LAST:event_logoutBtnMouseExited

    private void tfSEXKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSEXKeyTyped
          
        boolean sexCheck = false;
        
        if (evt.getKeyChar() == 'M' || evt.getKeyChar() == 'm' ||
            evt.getKeyChar() == 'F' || evt.getKeyChar() == 'f') {
            
            sexCheck = true;
        
        }
        
        
        if (!Character.isLetter(evt.getKeyChar()) || sexCheck == false) {
            evt.consume();
        }
        
    }//GEN-LAST:event_tfSEXKeyTyped

    private void tfSEXKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSEXKeyPressed
        
        String value = tfSEX.getText();
            int l = value.length();
            
            if (l < 1 || evt.getKeyCode() == KeyEvent.VK_BACK_SPACE) {
               
                tfSEX.setEditable (true);
               
            }
            
            else {
                
                tfSEX.setEditable (false);
                //JOptionPane.showMessageDialog (null, "Enter your sex (M/F). Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                
            }
        
    }//GEN-LAST:event_tfSEXKeyPressed

    private void cbDoc1ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc1ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc1.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-001'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc1.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc1.getSelectedItem().equals("Currently Admitted Patients")) 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-001' AND AdmissionStatus = 'A'";
                
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-001' AND AdmissionStatus = 'D'";
                
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc1.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc1ItemStateChanged

    private void cbDoc2ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc2ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc2.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-002'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc2.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc2.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-002' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-002' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc2.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc2ItemStateChanged

    private void cbDoc3ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc3ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc3.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-003'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc3.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc3.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-003' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-003' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc3.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc3ItemStateChanged

    private void cbDoc4ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc4ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc4.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-009'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc4.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc4.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-009' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-009' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc4.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc4ItemStateChanged

    private void cbDoc5ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc5ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc5.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-010'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc5.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc5.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-010' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-010' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc5.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc5ItemStateChanged

    private void cbDoc6ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc6ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc6.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-014'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc6.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc6.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-014' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-014' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc6.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc6ItemStateChanged

    private void cbDoc7ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc7ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc7.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-018'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc7.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc7.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-018' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-018' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc7.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc7ItemStateChanged

    private void cbDoc8ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc8ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc8.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-020'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc8.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc8.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-020' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-020' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc8.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc8ItemStateChanged

    private void cbDoc9ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc9ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc9.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-021'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc9.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc9.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-021' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-021' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc9.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc9ItemStateChanged

    private void cbDoc10ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc10ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc10.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-027'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc10.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc10.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-027' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-027' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc10.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc10ItemStateChanged

    private void cbDoc11ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc11ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc11.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-028'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc11.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc11.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-028' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-028' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc11.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc11ItemStateChanged

    private void cbDoc12ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc12ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc12.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-032'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc12.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc12.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-032' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-032' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc12.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc12ItemStateChanged

    private void cbDoc13ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc13ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc13.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-039'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc13.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc13.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-039' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-039' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc13.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc13ItemStateChanged

    private void cbDoc14ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc14ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc14.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-041'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc14.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc14.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-041' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-041' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc14.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc14ItemStateChanged

    private void cbDoc15ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc15ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc15.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-044'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc15.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc15.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-044' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-044' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc15.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc15ItemStateChanged

    private void cbDoc16ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc16ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc16.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-046'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc16.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc16.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-046' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-046' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc16.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc16ItemStateChanged

    private void cbDoc17ItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbDoc17ItemStateChanged
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            
            if (cbDoc17.getSelectedItem().equals("All Patients")) {
                
                ResultSet res = st.executeQuery("SELECT Patient_ID, AdmissionID, AdmissionStatus from dbo.Admission WHERE D_EmployeeID = 'D-051'");

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID", "Admission Status"};
                DefaultTableModel model = (DefaultTableModel) tbDoc17.getModel();
                model.setDataVector(rowData, columnName);
                
            }
            
            else {
            
                String query = null;
                
                if (cbDoc17.getSelectedItem().equals("Currently Admitted Patients"))
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-051' AND AdmissionStatus = 'A'";
            
                else 
                    query = "SELECT Patient_ID, AdmissionID from dbo.Admission where D_EmployeeID = 'D-051' AND AdmissionStatus = 'D'";
            
                ResultSet res = st.executeQuery(query);

                res.last();
                int row = res.getRow();
                int col = res.getMetaData().getColumnCount();
                res.beforeFirst();
                String rowData[][] = new String[row][col];
                int r = 0;

                while (res.next()) {

                       for (int i = 0; i < col; i++) {

                            rowData[r][i] = res.getString(i + 1);

                       }

                r++;
                
                }

                String[] columnName = {"Patient ID", "Admission ID"};
                DefaultTableModel model = (DefaultTableModel) tbDoc17.getModel();
                model.setDataVector(rowData, columnName);
            
            }
        } 
        
        catch (Exception e) {

            System.out.println("CB Doc Problem: " + "\n" + e);

        }
        
    }//GEN-LAST:event_cbDoc17ItemStateChanged

    private void tfSEARCH_EMCFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_EMCFocusGained
        
        if (tfSEARCH_EMC.getText().equals("Search Patient ID")) {
            tfSEARCH_EMC.setText("");
            tfSEARCH_EMC.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfSEARCH_EMCFocusGained

    private void tfSEARCH_EMCFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_EMCFocusLost
          
        if (tfSEARCH_EMC.getText().equals("")) {
            tfSEARCH_EMC.setText("Search Patient ID");
            tfSEARCH_EMC.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfSEARCH_EMCFocusLost

    private void tfSEARCH_EMCKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSEARCH_EMCKeyReleased
        String temp = tfSEARCH_EMC.getText();
        temp = temp.toUpperCase();

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Ken
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            //Ivan
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;
            String query = "SELECT * FROM dbo.Emergency_Contact_Person WHERE Patient_ID LIKE '" + temp + "%'";
            res = st.executeQuery(query);
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"Patient_ID", "ContactNumber" ,"Fname", "Mname", "Lname", "RelationshipToPatient"};
            DefaultTableModel model = (DefaultTableModel) tbEMCONTACT.getModel();
            model.setDataVector(rowData, columnName);

        } catch (Exception e) {

            System.out.println("tfSEARCH_EMC Problem: \n" + e);

        }    
    }//GEN-LAST:event_tfSEARCH_EMCKeyReleased

    private void cbPATIENT_DISCHARGEItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cbPATIENT_DISCHARGEItemStateChanged
        
        String temp = (String)cbPATIENT_DISCHARGE.getSelectedItem();                
        
        if (cbPATIENT_DISCHARGE.getItemCount() == 0) {
            
            tfSELECTEDAD.setText("");
            tfSELECTEDFN.setText("");
            tfSELECTEDMN.setText("");
            tfSELECTEDLN.setText("");
            return;
            
        }
        
        try {
            
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Ken
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            //Ivan
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
   
            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;
  
            res = st.executeQuery("SELECT Patient_ID FROM Patient WHERE Patient_ID = '" + temp + "'");
            while (res.next()) {
            String patientID = res.getString("Patient_ID");
            tfSELECTEDPID.setText(patientID);
            }
            
            res = st.executeQuery("SELECT Fname FROM Patient WHERE Patient_ID = '" + temp + "'");
            while (res.next()) {
            String fName = res.getString("Fname");
            tfSELECTEDFN.setText(fName);
            }
            
            res = st.executeQuery("SELECT Mname FROM Patient WHERE Patient_ID = '" + temp + "'");
            while (res.next()) {
            String mName = res.getString("Mname");
            tfSELECTEDMN.setText(mName);
            }
            
            res = st.executeQuery("SELECT Lname FROM Patient WHERE Patient_ID = '" + temp + "'");
            while (res.next()) {
            String lName = res.getString("Lname");
            tfSELECTEDLN.setText(lName);
            }
            
            res = st.executeQuery("SELECT Fname + ' ' + Mname + ' ' + Lname as Fullname from Employee E \n" +
                                  "JOIN Doctor D on E.Employee_ID = D.D_EmployeeID\n" +
                                  "JOIN Admission A on A.D_EmployeeID = D.D_EmployeeID\n" +
                                  "WHERE Patient_ID ='" + temp + "'");
            while (res.next()) {
            String assignedDoctor = res.getString("Fullname");
            tfSELECTEDAD.setText(assignedDoctor);
            
            }
            
        } catch (Exception e) {
            
            System.out.println("cbPATIENT_DISCHARGE problem: \n" + e);
        }
         
    }//GEN-LAST:event_cbPATIENT_DISCHARGEItemStateChanged

    private void dbRoomsbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dbRoomsbtnActionPerformed
        
        room_btnActionPerformed(evt);
        
    }//GEN-LAST:event_dbRoomsbtnActionPerformed

    private void dbPatientsbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_dbPatientsbtnActionPerformed
        
        patient_btnActionPerformed(evt);
        
    }//GEN-LAST:event_dbPatientsbtnActionPerformed

    private void dbPatientsbtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dbPatientsbtnMouseEntered
        
        clearDbBtnHover();
        dbPatientsbtnHover.setVisible(true);
        
    }//GEN-LAST:event_dbPatientsbtnMouseEntered

    private void dbPatientsbtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dbPatientsbtnMouseExited
        
        clearDbBtnHover();
        
    }//GEN-LAST:event_dbPatientsbtnMouseExited

    private void dbRoomsbtnMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dbRoomsbtnMouseEntered
        
        clearDbBtnHover();
        dbRoomsbtnHover.setVisible(true);
        
    }//GEN-LAST:event_dbRoomsbtnMouseEntered

    private void dbRoomsbtnMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dbRoomsbtnMouseExited
        
        clearDbBtnHover();
        
    }//GEN-LAST:event_dbRoomsbtnMouseExited

    private void tfSEARCH_AssFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_AssFocusGained
        
        if (tfSEARCH_Ass.getText().equals("Search Assistance Code, Nurse, or Patient ID")) {
            tfSEARCH_Ass.setText("");
            tfSEARCH_Ass.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfSEARCH_AssFocusGained

    private void tfSEARCH_AssFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfSEARCH_AssFocusLost
        
        if (tfSEARCH_Ass.getText().equals("")) {
            tfSEARCH_Ass.setText("Search Assistance Code, Nurse, or Patient ID");
            tfSEARCH_Ass.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfSEARCH_AssFocusLost

    private void tfSEARCH_AssKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tfSEARCH_AssKeyReleased
        
        String temp = tfSEARCH_Ass.getText();
        temp = temp.toUpperCase();
        String temp2 = temp.replaceAll("[^a-zA-Z]", "");
        
        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            //Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");
            Connection conn = DriverManager.getConnection("jdbc:sqlserver://localhost\\SQLEXPRESS01:1433;databaseName=SAINTE;encrypt=true;trustServerCertificate=true;", "sa", "password");

            Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ResultSet res;
            String query = null;

            if (temp2.equals("AC")) {

                query = "SELECT * from dbo.ASSISTANCE WHERE AssistanceCode like '%" + temp + "%'";

            } 
            
            else if (temp2.equals("P")) {

                query = "SELECT * from dbo.ASSISTANCE WHERE Patient_ID like '%" + temp + "%'";

            } 
            
            else if (temp2.equals("N")) {

                query = "SELECT * from dbo.ASSISTANCE WHERE N_EmployeeID like '%" + temp + "%'";

            } 

            res = st.executeQuery(query);
            res.last();
            int row = res.getRow();
            int col = res.getMetaData().getColumnCount();
            res.beforeFirst();
            String rowData[][] = new String[row][col];
            int r = 0;

            while (res.next()) {

                for (int i = 0; i < col; i++) {

                    rowData[r][i] = res.getString(i + 1);

                }

                r++;
            }

            String[] columnName = {"AssistanceCode", "Patient ID", "N_EmployeeID", "AssistanceType", "AssistanceDate"};
            DefaultTableModel model = (DefaultTableModel) tbASSISTANCE.getModel();
            model.setDataVector(rowData, columnName);

        } catch (Exception e) {

            System.out.println("Search Bar ad problem: \n" + e);

        }
        
    }//GEN-LAST:event_tfSEARCH_AssKeyReleased

    private void tfDIAGNOSISFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfDIAGNOSISFocusGained
        
        if (tfDIAGNOSIS.getText().equals("Enter Diagnosis")) {
            tfDIAGNOSIS.setText("");
            tfDIAGNOSIS.setForeground(Color.BLACK);
        }
        
    }//GEN-LAST:event_tfDIAGNOSISFocusGained

    private void tfDIAGNOSISFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_tfDIAGNOSISFocusLost
        
        if (tfDIAGNOSIS.getText().equals("")) {
            tfDIAGNOSIS.setText("Enter Diagnosis");
            tfDIAGNOSIS.setForeground(Color.GRAY);
        }
        
    }//GEN-LAST:event_tfDIAGNOSISFocusLost

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) throws Exception {
        /* Set the Nimbus look and feel */
        
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            new PatientAdmissionandDischargeSystem().setVisible(true);
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(PatientAdmissionandDischargeSystem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PatientAdmissionandDischargeSystem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PatientAdmissionandDischargeSystem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PatientAdmissionandDischargeSystem.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new PatientAdmissionandDischargeSystem().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Admission;
    private javax.swing.JPanel Admit_Patient;
    private javax.swing.JButton DBNursebtn;
    private javax.swing.JPanel Dashboard;
    private javax.swing.JLabel DashboardTXT;
    private javax.swing.JButton DbDoctorsLists;
    private javax.swing.JButton Db_AddPatientBtn;
    private javax.swing.JButton Db_DischargePatientbtn;
    private javax.swing.JButton Db_patientRecordBtn;
    private javax.swing.JPanel Discharge;
    private javax.swing.JScrollPane JScrollPane3;
    private javax.swing.JScrollPane JScrollPane4;
    private javax.swing.JScrollPane JScrollPane5;
    private javax.swing.JPanel Nurses;
    private javax.swing.JButton a_list_btn;
    private javax.swing.JLabel admissionCount;
    private javax.swing.JLabel admitBG;
    private javax.swing.JLabel admitTxtBG;
    private javax.swing.JButton admit_btn;
    private javax.swing.JButton ass_btn;
    private javax.swing.JButton btnDISCHARGE;
    private javax.swing.JComboBox<String> cbADMISSION_TYPE;
    private javax.swing.JComboBox<String> cbASSTYPE;
    private javax.swing.JComboBox<String> cbDBR;
    private javax.swing.JComboBox<String> cbDOCTORID;
    private javax.swing.JComboBox<String> cbDoc1;
    private javax.swing.JComboBox<String> cbDoc10;
    private javax.swing.JComboBox<String> cbDoc11;
    private javax.swing.JComboBox<String> cbDoc12;
    private javax.swing.JComboBox<String> cbDoc13;
    private javax.swing.JComboBox<String> cbDoc14;
    private javax.swing.JComboBox<String> cbDoc15;
    private javax.swing.JComboBox<String> cbDoc16;
    private javax.swing.JComboBox<String> cbDoc17;
    private javax.swing.JComboBox<String> cbDoc2;
    private javax.swing.JComboBox<String> cbDoc3;
    private javax.swing.JComboBox<String> cbDoc4;
    private javax.swing.JComboBox<String> cbDoc5;
    private javax.swing.JComboBox<String> cbDoc6;
    private javax.swing.JComboBox<String> cbDoc7;
    private javax.swing.JComboBox<String> cbDoc8;
    private javax.swing.JComboBox<String> cbDoc9;
    private javax.swing.JComboBox<String> cbNURSEID;
    private javax.swing.JComboBox<String> cbPATIENTID;
    private javax.swing.JComboBox<String> cbPATIENT_DISCHARGE;
    private javax.swing.JComboBox<String> cbQR;
    private javax.swing.JComboBox<String> cbROOMID;
    private javax.swing.JComboBox<String> cbSEARCH_Ad;
    private javax.swing.JComboBox<String> cbSEARCH_Pat;
    private javax.swing.JLabel clearBtnHover;
    private javax.swing.JButton clear_btn;
    private javax.swing.JButton confirmBTN;
    private javax.swing.JLabel confirmBtnGrayHover;
    private javax.swing.JLabel confirmBtnHover;
    private javax.swing.JLabel countPatients;
    private javax.swing.JLabel countPatients2;
    private javax.swing.JLabel curDate;
    private javax.swing.JLabel curTime;
    private javax.swing.JPanel dashboard;
    private javax.swing.JButton dashboard_btn;
    private javax.swing.JLabel dbAdmitaPatientHover;
    private javax.swing.JLabel dbDischargePatientHover;
    private javax.swing.JLabel dbDoctorsListsHover;
    private javax.swing.JLabel dbNurseListsHover;
    private javax.swing.JLabel dbPatientRecordsHover;
    private javax.swing.JButton dbPatientsbtn;
    private javax.swing.JLabel dbPatientsbtnHover;
    private javax.swing.JButton dbRoomsbtn;
    private javax.swing.JLabel dbRoomsbtnHover;
    private javax.swing.JLabel dischargeHover;
    private javax.swing.JLabel dischargePatientInfoCard;
    private javax.swing.JLabel dischargeTxt;
    private javax.swing.JButton discharge_btn;
    private javax.swing.JLabel doctorListBG;
    private javax.swing.JLabel doctorTXT;
    private javax.swing.JButton doctor_btn;
    private javax.swing.JLabel emergencycontactsText;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JPanel listofDoctors;
    private javax.swing.JPanel listofPatients;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JLabel logoutBtnHover;
    private javax.swing.JButton nurse_btn;
    private javax.swing.JLabel nursesText;
    private javax.swing.JButton patient_btn;
    private javax.swing.JLabel patientsText;
    private javax.swing.JLabel readmitBtnHover;
    private javax.swing.JButton readmit_btn;
    private javax.swing.JLabel redHover1;
    private javax.swing.JLabel redHover2;
    private javax.swing.JLabel redHover3;
    private javax.swing.JLabel redHover4;
    private javax.swing.JLabel redHover5;
    private javax.swing.JLabel redHover6;
    private javax.swing.JLabel redHover7;
    private javax.swing.JLabel redHover8;
    private javax.swing.JLabel roomCards;
    private javax.swing.JButton room_btn;
    private javax.swing.JPanel rooms;
    private javax.swing.JLabel roomsText;
    private javax.swing.JLabel searchIcon;
    private javax.swing.JLabel searchIcon1;
    private javax.swing.JLabel searchIcon2;
    private javax.swing.JLabel searchIcon3;
    private javax.swing.JLabel sidebar_img;
    private javax.swing.JScrollPane spDoc1;
    private javax.swing.JScrollPane spDoc10;
    private javax.swing.JScrollPane spDoc11;
    private javax.swing.JScrollPane spDoc12;
    private javax.swing.JScrollPane spDoc13;
    private javax.swing.JScrollPane spDoc14;
    private javax.swing.JScrollPane spDoc15;
    private javax.swing.JScrollPane spDoc16;
    private javax.swing.JScrollPane spDoc17;
    private javax.swing.JScrollPane spDoc2;
    private javax.swing.JScrollPane spDoc3;
    private javax.swing.JScrollPane spDoc4;
    private javax.swing.JScrollPane spDoc5;
    private javax.swing.JScrollPane spDoc6;
    private javax.swing.JScrollPane spDoc7;
    private javax.swing.JScrollPane spDoc8;
    private javax.swing.JScrollPane spDoc9;
    private javax.swing.JTable tbADMISSION;
    private javax.swing.JTable tbASSISTANCE;
    private javax.swing.JTable tbDBR;
    private javax.swing.JTable tbDISCHARGE;
    private javax.swing.JTable tbDR;
    private javax.swing.JTable tbDoc1;
    private javax.swing.JTable tbDoc10;
    private javax.swing.JTable tbDoc11;
    private javax.swing.JTable tbDoc12;
    private javax.swing.JTable tbDoc13;
    private javax.swing.JTable tbDoc14;
    private javax.swing.JTable tbDoc15;
    private javax.swing.JTable tbDoc16;
    private javax.swing.JTable tbDoc17;
    private javax.swing.JTable tbDoc2;
    private javax.swing.JTable tbDoc3;
    private javax.swing.JTable tbDoc4;
    private javax.swing.JTable tbDoc5;
    private javax.swing.JTable tbDoc6;
    private javax.swing.JTable tbDoc7;
    private javax.swing.JTable tbDoc8;
    private javax.swing.JTable tbDoc9;
    private javax.swing.JTable tbEMCONTACT;
    private javax.swing.JTable tbNURSES;
    private javax.swing.JTable tbPATIENTS;
    private javax.swing.JTable tbQR;
    private javax.swing.JTable tbSR;
    private javax.swing.JTextField tfBARANGAY;
    private javax.swing.JTextField tfCITYORMUNICIPALITY;
    private javax.swing.JTextField tfCONTACTNUMBER;
    private javax.swing.JTextField tfDATEOFBIRTH;
    private javax.swing.JTextField tfDIAGNOSIS;
    private javax.swing.JTextField tfE_CONTACTNUMBER;
    private javax.swing.JTextField tfE_FIRSTNAME;
    private javax.swing.JTextField tfE_LASTNAME;
    private javax.swing.JTextField tfE_MIDDLENAME;
    private javax.swing.JTextField tfE_RELATIONSHIP;
    private javax.swing.JTextField tfFIRSTNAME;
    private javax.swing.JTextField tfLASTNAME;
    private javax.swing.JTextField tfMIDDLENAME;
    private javax.swing.JTextField tfPROVINCE;
    private javax.swing.JTextField tfSEARCH_Ad;
    private javax.swing.JTextField tfSEARCH_Ass;
    private javax.swing.JTextField tfSEARCH_EMC;
    private javax.swing.JTextField tfSEARCH_Pat;
    private javax.swing.JTextField tfSELECTEDAD;
    private javax.swing.JTextField tfSELECTEDFN;
    private javax.swing.JTextField tfSELECTEDLN;
    private javax.swing.JTextField tfSELECTEDMN;
    private javax.swing.JTextField tfSELECTEDPID;
    private javax.swing.JTextField tfSEX;
    private javax.swing.JTextField tfSTREET;
    private javax.swing.JLabel totalPatients;
    private javax.swing.JLabel txtHover1;
    private javax.swing.JLabel txtHover2;
    private javax.swing.JLabel txtHover3;
    private javax.swing.JLabel txtHover4;
    private javax.swing.JLabel txtHover5;
    private javax.swing.JLabel txtHover6;
    private javax.swing.JLabel txtHover7;
    private javax.swing.JLabel txtHover8;
    // End of variables declaration//GEN-END:variables
}

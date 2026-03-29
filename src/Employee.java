
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import database.Dbconn;
import java.io.File;
import java.io.FileOutputStream;
import javax.swing.JFileChooser;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Employee extends javax.swing.JFrame {

    /**
     * Creates new form NewJFrame
     */
    public Employee() {
        initComponents();
        setTableColumns();
        loadEmployeeData();
    }

 private void setTableColumns() {
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "Employee ID", "First Name", "M.I.", "Last Name",
            "Gender", "Birthdate", "Address", "Phone No.", "Office"
        });
        employeeTable.setModel(model);
    }
 
  private void loadEmployeeData() {
        DefaultTableModel model = (DefaultTableModel) employeeTable.getModel();
        model.setRowCount(0);

        String sql = "SELECT empID, fname, mi, lname, gender, bdate, address, phone_num, office FROM employee";

        try (Connection conn = database.Dbconn.attemptConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                    rs.getString("empID"),
                    rs.getString("fname"),
                    rs.getString("mi"),
                    rs.getString("lname"),
                    rs.getString("gender"),
                    rs.getDate("bdate"),
                    rs.getString("address"),
                    rs.getString("phone_num"),
                    rs.getString("office")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error loading employee data: " + e.getMessage());
        }
    }
 
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        Fields = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        employeeID = new javax.swing.JTextField();
        Fname = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        MI = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        Lname = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        PN = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        Address = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        Office = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        selectedID = new javax.swing.JLabel();
        SaveR = new javax.swing.JButton();
        UpdateR = new javax.swing.JButton();
        DeleteR = new javax.swing.JButton();
        Bdate = new com.toedter.calendar.JDateChooser();
        Gender = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Fields1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        employeeTable = new javax.swing.JTable();
        VisitP = new javax.swing.JButton();
        BranchP = new javax.swing.JButton();
        ExportE = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Dashboard", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 0, 12))); // NOI18N

        Fields.setBorder(javax.swing.BorderFactory.createTitledBorder("Fields"));
        Fields.setName(""); // NOI18N

        jLabel3.setText("Employee ID");

        employeeID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeeIDActionPerformed(evt);
            }
        });

        Fname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FnameActionPerformed(evt);
            }
        });

        jLabel4.setText("First Name");

        jLabel5.setText("Middle Initial");

        MI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MIActionPerformed(evt);
            }
        });

        jLabel6.setText("Last Name");

        Lname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LnameActionPerformed(evt);
            }
        });

        jLabel7.setText("Phone Number");

        PN.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PNActionPerformed(evt);
            }
        });

        jLabel8.setText("Birth Date");

        jLabel9.setText("Adress");

        Address.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddressActionPerformed(evt);
            }
        });

        jLabel10.setText("Office");

        Office.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                OfficeActionPerformed(evt);
            }
        });

        jLabel11.setText("Gender");

        selectedID.setText("Selected Employee ID: None");

        SaveR.setText("Save Record");
        SaveR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveRActionPerformed(evt);
            }
        });

        UpdateR.setText("Update Record");
        UpdateR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateRActionPerformed(evt);
            }
        });

        DeleteR.setText("Delete Record");
        DeleteR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteRActionPerformed(evt);
            }
        });

        Gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        Gender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GenderActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout FieldsLayout = new javax.swing.GroupLayout(Fields);
        Fields.setLayout(FieldsLayout);
        FieldsLayout.setHorizontalGroup(
            FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FieldsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FieldsLayout.createSequentialGroup()
                        .addComponent(selectedID, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(FieldsLayout.createSequentialGroup()
                        .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(FieldsLayout.createSequentialGroup()
                                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(FieldsLayout.createSequentialGroup()
                                        .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                            .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                            .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                            .addGroup(FieldsLayout.createSequentialGroup()
                                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                        .addGap(18, 18, 18))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FieldsLayout.createSequentialGroup()
                                        .addComponent(Bdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(4, 4, 4)))
                                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(Gender, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel11)))
                            .addComponent(employeeID)
                            .addComponent(Fname)
                            .addComponent(MI)
                            .addComponent(Lname)
                            .addComponent(PN)
                            .addComponent(Address)
                            .addComponent(Office)
                            .addComponent(SaveR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(UpdateR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(DeleteR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        FieldsLayout.setVerticalGroup(
            FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FieldsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(employeeID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Fname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(MI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Lname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Bdate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Address, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Office, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(selectedID)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SaveR, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(UpdateR, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(DeleteR, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel1.setText("EMPLOYEE TRAVEL TRACKER");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel2.setText("/ EMPLOYEE LIST");

        Fields1.setBorder(javax.swing.BorderFactory.createTitledBorder("List"));
        Fields1.setName(""); // NOI18N

        employeeTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Employer ID", "First Name", "M.I", "Last Name", "Gender.", "Birthdate", "Adress", "Phone No.", "Office"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        employeeTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                employeeTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(employeeTable);

        javax.swing.GroupLayout Fields1Layout = new javax.swing.GroupLayout(Fields1);
        Fields1.setLayout(Fields1Layout);
        Fields1Layout.setHorizontalGroup(
            Fields1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Fields1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 800, Short.MAX_VALUE)
                .addContainerGap())
        );
        Fields1Layout.setVerticalGroup(
            Fields1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Fields1Layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );

        VisitP.setText("Go to Visits List");
        VisitP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VisitPActionPerformed(evt);
            }
        });

        BranchP.setText("Go to Branch List");
        BranchP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BranchPActionPerformed(evt);
            }
        });

        ExportE.setText("Export Data");
        ExportE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ExportEActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(VisitP, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BranchP)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ExportE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(Fields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(Fields1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(7, 7, 7))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(VisitP)
                        .addComponent(BranchP)
                        .addComponent(ExportE)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(Fields, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Fields1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        Fields.getAccessibleContext().setAccessibleName("");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void employeeIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeeIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_employeeIDActionPerformed

    private void FnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_FnameActionPerformed

    private void MIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MIActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_MIActionPerformed

    private void LnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_LnameActionPerformed

    private void PNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PNActionPerformed

    private void AddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddressActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AddressActionPerformed

    private void OfficeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OfficeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OfficeActionPerformed

    private void DeleteRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteRActionPerformed
         String labelText = selectedID.getText().trim();
    if (!labelText.startsWith("Selected Employee ID:")) {
        JOptionPane.showMessageDialog(this, "⚠️ No employee selected for deletion.");
        return;
    }
    String empID = labelText.replace("Selected Employee ID:", "").trim();

    int confirm = JOptionPane.showConfirmDialog(this, 
        "Are you sure you want to delete Employee ID " + empID + "?", 
        "Confirm Delete", 
        JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    String sql = "DELETE FROM employee WHERE empID=?";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, empID);
        int rows = pstmt.executeUpdate();

        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "🗑 Employee deleted successfully!");
            loadEmployeeData();
            clearInputFields();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ No employee found with ID: " + empID);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error deleting employee: " + e.getMessage());
    }
    }//GEN-LAST:event_DeleteRActionPerformed

    private void SaveRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveRActionPerformed
        String empID = employeeID.getText().trim();
    String fname = Fname.getText().trim();
    String mi = MI.getText().trim();
    String lname = Lname.getText().trim();
    String gender = (String) Gender.getSelectedItem();
    java.util.Date bdate = Bdate.getDate();
    String address = Address.getText().trim();
    String phone = PN.getText().trim();
    String office = Office.getText().trim();

    // Basic validation
    if (empID.isEmpty() || fname.isEmpty() || lname.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all required fields (Employee ID, First Name, Last Name).");
        return;
    }

    String sql = "INSERT INTO employee (empID, fname, mi, lname, gender, bdate, address, phone_num, office) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, empID);
        pstmt.setString(2, fname);
        pstmt.setString(3, mi);
        pstmt.setString(4, lname);
        pstmt.setString(5, gender);

        if (bdate != null)
            pstmt.setDate(6, new java.sql.Date(bdate.getTime()));
        else
            pstmt.setNull(6, java.sql.Types.DATE);

        pstmt.setString(7, address);
        pstmt.setString(8, phone);
        pstmt.setString(9, office);

        pstmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "✅ Employee saved successfully!");
        loadEmployeeData();
        clearInputFields();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error saving employee: " + e.getMessage());
    }
    }//GEN-LAST:event_SaveRActionPerformed

    private void UpdateRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateRActionPerformed
      // Check if a row is selected
    int row = employeeTable.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "⚠️ No employee selected for update.");
        return;
    }

    // Original ID from the selected row (used in WHERE clause)
    String originalEmpID = employeeTable.getValueAt(row, 0).toString();

    // New ID entered by user in the editable field
    String newEmpID = employeeID.getText().trim();

    // Other updated values from input fields
    String fname = Fname.getText().trim();
    String mi = MI.getText().trim();
    String lname = Lname.getText().trim();
    String gender = (String) Gender.getSelectedItem();
    java.util.Date bdate = Bdate.getDate();
    String address = Address.getText().trim();
    String phone = PN.getText().trim();
    String office = Office.getText().trim();

    // Basic validation
    if (newEmpID.isEmpty() || fname.isEmpty() || lname.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in required fields (Employee ID, First Name, Last Name).");
        return;
    }

    String sql = "UPDATE employee SET empID=?, fname=?, mi=?, lname=?, gender=?, bdate=?, address=?, phone_num=?, office=? WHERE empID=?";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, newEmpID); // Set new ID
        pstmt.setString(2, fname);
        pstmt.setString(3, mi);
        pstmt.setString(4, lname);
        pstmt.setString(5, gender);

        if (bdate != null) {
            pstmt.setDate(6, new java.sql.Date(bdate.getTime()));
        } else {
            pstmt.setNull(6, java.sql.Types.DATE);
        }

        pstmt.setString(7, address);
        pstmt.setString(8, phone);
        pstmt.setString(9, office);
        pstmt.setString(10, originalEmpID); // Use old ID in WHERE clause

        int rows = pstmt.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "✅ Employee updated successfully!");
            loadEmployeeData();
            clearInputFields();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ No employee found with ID: " + originalEmpID);
        }

    } catch (SQLIntegrityConstraintViolationException e) {
        JOptionPane.showMessageDialog(this, "⚠️ The new Employee ID already exists. Please use a different ID.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error updating employee: " + e.getMessage());
    }
    }//GEN-LAST:event_UpdateRActionPerformed

    private void VisitPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VisitPActionPerformed
           new Visit().setVisible(true);   // open Visit page
           this.dispose();   
    }//GEN-LAST:event_VisitPActionPerformed

    private void BranchPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BranchPActionPerformed
    new Branch().setVisible(true);  // open Branch page
    this.dispose();  
    }//GEN-LAST:event_BranchPActionPerformed

    private void ExportEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExportEActionPerformed
         JFileChooser fileChooser = new JFileChooser();
    fileChooser.setDialogTitle("Save Excel File");
    fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Excel Files", "xlsx"));

    int userSelection = fileChooser.showSaveDialog(this);
    if (userSelection != JFileChooser.APPROVE_OPTION) {
        return;
    }

    File fileToSave = fileChooser.getSelectedFile();
    if (!fileToSave.getName().toLowerCase().endsWith(".xlsx")) {
        fileToSave = new File(fileToSave.toString() + ".xlsx");
    }

    String sql = "SELECT empID, fname, mi, lname, gender, bdate, address, phone_num, office FROM employee";

    try (Connection conn = database.Dbconn.attemptConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Employees");

        // Create header row
        XSSFRow headerRow = sheet.createRow(0);
        String[] headers = {"Employee", "First Name", "M.I.", "Last Name", "Gender", "Birthdate", "Address", "Phone No.", "Office"};
        for (int i = 0; i < headers.length; i++) {
            headerRow.createCell(i).setCellValue(headers[i]);
        }

        // Write data rows
        int rowNum = 1;
        while (rs.next()) {
            XSSFRow row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(rs.getString("empID"));
            row.createCell(1).setCellValue(rs.getString("fname"));
            row.createCell(2).setCellValue(rs.getString("mi"));
            row.createCell(3).setCellValue(rs.getString("lname"));
            row.createCell(4).setCellValue(rs.getString("gender"));
            row.createCell(5).setCellValue(rs.getString("bdate"));
            row.createCell(6).setCellValue(rs.getString("address"));
            row.createCell(7).setCellValue(rs.getString("phone_num"));
            row.createCell(8).setCellValue(rs.getString("office"));
        }

        // Auto-size columns
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Write to file
        try (FileOutputStream out = new FileOutputStream(fileToSave)) {
            workbook.write(out);
        }

        workbook.close();
        JOptionPane.showMessageDialog(this, "✅ Database exported successfully to:\n" + fileToSave.getAbsolutePath());

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Database error: " + e.getMessage());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "❌ Error exporting file: " + e.getMessage());
    }
    }//GEN-LAST:event_ExportEActionPerformed

    private void GenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GenderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_GenderActionPerformed

    private void employeeTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_employeeTableMouseClicked
        int row = employeeTable.getSelectedRow();
        if (row >= 0) {
            selectedID.setText("Selected Employee ID: " + employeeTable.getValueAt(row, 0).toString());
            employeeID.setText(getCellString(row, 0));
            Fname.setText(getCellString(row, 1));
            MI.setText(getCellString(row, 2));
            Lname.setText(getCellString(row, 3));
            Gender.setSelectedItem(getCellString(row, 4));
            Address.setText(getCellString(row, 5));
            PN.setText(getCellString(row, 6));
            Office.setText(getCellString(row, 7));

            // ✅ Handle date properly
            Object bdateObj = employeeTable.getValueAt(row, 5);
            if (bdateObj != null) {
                if (bdateObj instanceof java.sql.Date) {
                    Bdate.setDate(new java.util.Date(((java.sql.Date) bdateObj).getTime()));
                } else if (bdateObj instanceof java.util.Date) {
                    Bdate.setDate((java.util.Date) bdateObj);
                } else {
                    try {
                        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
                        Bdate.setDate(fmt.parse(bdateObj.toString()));
                    } catch (Exception e) {
                        Bdate.setDate(null);
                    }
                }
            } else {
                Bdate.setDate(null);
            }
        }
        }

        private void clearInputFields() {
            employeeID.setText("");
            Fname.setText("");
            MI.setText("");
            Lname.setText("");
            Gender.setSelectedItem("Male");
            Bdate.setDate(null);
            Address.setText("");
            PN.setText("");
            Office.setText("");
            selectedID.setText("Selected Employee ID: None");
        }

        // helper to avoid nulls
        private String getCellString(int row, int col) {
            Object v = employeeTable.getValueAt(row, col);
            return (v == null) ? "" : v.toString();
    }//GEN-LAST:event_employeeTableMouseClicked
        
        
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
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
            java.util.logging.Logger.getLogger(Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Employee.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Employee().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Address;
    private com.toedter.calendar.JDateChooser Bdate;
    private javax.swing.JButton BranchP;
    private javax.swing.JButton DeleteR;
    private javax.swing.JButton ExportE;
    private javax.swing.JPanel Fields;
    private javax.swing.JPanel Fields1;
    private javax.swing.JTextField Fname;
    private javax.swing.JComboBox<String> Gender;
    private javax.swing.JTextField Lname;
    private javax.swing.JTextField MI;
    private javax.swing.JTextField Office;
    private javax.swing.JTextField PN;
    private javax.swing.JButton SaveR;
    private javax.swing.JButton UpdateR;
    private javax.swing.JButton VisitP;
    private javax.swing.JTextField employeeID;
    private javax.swing.JTable employeeTable;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel selectedID;
    // End of variables declaration//GEN-END:variables
}

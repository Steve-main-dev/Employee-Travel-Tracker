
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
public class Visit extends javax.swing.JFrame {

    /**
     * Creates new form NewJFrame
     */
    public Visit() {
        initComponents();
        setTableColumns();
        loadVisitData();
    }

    // ----------------------
    // Table Setup
    // ----------------------
    private void setTableColumns() {
        DefaultTableModel model = new DefaultTableModel();
        model.setColumnIdentifiers(new String[]{
            "Visitation ID", "Date", "Expense", "Employee Name", "Branch Name", "Branch Location"
        });
        visitTable.setModel(model);
    }

    private void loadVisitData() {
        DefaultTableModel model = (DefaultTableModel) visitTable.getModel();
        model.setRowCount(0);

        String sql = "SELECT visitationID, day, expense, employee_name, branch_name, branch_location FROM visits";

        try (Connection conn = database.Dbconn.attemptConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                    rs.getString("visitationID"),
                    rs.getDate("day"),
                    rs.getDouble("expense"),
                    rs.getString("employee_name"),
                    rs.getString("branch_name"),
                    rs.getString("branch_location")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Error loading visit data: " + e.getMessage());
        }
    }
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        Fields = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        visitationID = new javax.swing.JTextField();
        expense = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        employeeName = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        branchName = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        branchLocation = new javax.swing.JTextField();
        selectedID = new javax.swing.JLabel();
        SaveR = new javax.swing.JButton();
        UpdateR = new javax.swing.JButton();
        DeleteR = new javax.swing.JButton();
        visitDate = new com.toedter.calendar.JDateChooser();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Fields1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        visitTable = new javax.swing.JTable();
        employeeP = new javax.swing.JButton();
        BranchP = new javax.swing.JButton();
        ExportE = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Dashboard", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 0, 12))); // NOI18N

        Fields.setBorder(javax.swing.BorderFactory.createTitledBorder("Fields"));
        Fields.setName(""); // NOI18N

        jLabel3.setText("Visitation ID");

        visitationID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                visitationIDActionPerformed(evt);
            }
        });

        expense.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                expenseActionPerformed(evt);
            }
        });

        jLabel4.setText("Expense");

        jLabel5.setText("Day");

        jLabel6.setText("Employee Name");

        employeeName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeeNameActionPerformed(evt);
            }
        });

        jLabel7.setText("Branch Name");

        branchName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                branchNameActionPerformed(evt);
            }
        });

        jLabel9.setText("Branch Location");

        branchLocation.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                branchLocationActionPerformed(evt);
            }
        });

        selectedID.setText("Selected Visitation ID: None");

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

        javax.swing.GroupLayout FieldsLayout = new javax.swing.GroupLayout(Fields);
        Fields.setLayout(FieldsLayout);
        FieldsLayout.setHorizontalGroup(
            FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FieldsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FieldsLayout.createSequentialGroup()
                        .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(FieldsLayout.createSequentialGroup()
                                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                                .addGap(88, 88, 88))
                            .addComponent(visitationID)
                            .addComponent(expense)
                            .addComponent(employeeName)
                            .addComponent(branchName)
                            .addComponent(SaveR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(UpdateR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(DeleteR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(FieldsLayout.createSequentialGroup()
                        .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                        .addGap(88, 88, 88))
                    .addComponent(branchLocation)
                    .addGroup(FieldsLayout.createSequentialGroup()
                        .addComponent(selectedID, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(visitDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        FieldsLayout.setVerticalGroup(
            FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FieldsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(visitationID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(expense, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(visitDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(employeeName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(branchName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(branchLocation, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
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
        jLabel2.setText("/ VISIT LIST");

        Fields1.setBorder(javax.swing.BorderFactory.createTitledBorder("List"));
        Fields1.setName(""); // NOI18N

        visitTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Visitation ID", "Expense", "Day", "Employee Name", "Branch Name", "Branch Location"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        visitTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                visitTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(visitTable);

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

        employeeP.setText("Go to Employee List");
        employeeP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeePActionPerformed(evt);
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
                        .addComponent(employeeP)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BranchP)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ExportE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(Fields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(Fields1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(employeeP)
                        .addComponent(BranchP)
                        .addComponent(ExportE)))
                .addGap(18, 18, 18)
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

    private void visitationIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_visitationIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_visitationIDActionPerformed

    private void expenseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_expenseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_expenseActionPerformed

    private void employeeNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeeNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_employeeNameActionPerformed

    private void branchNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_branchNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_branchNameActionPerformed

    private void branchLocationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_branchLocationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_branchLocationActionPerformed

    private void DeleteRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteRActionPerformed
          String labelText = selectedID.getText().trim();
        if (!labelText.startsWith("Selected Visitation ID:")) {
            JOptionPane.showMessageDialog(this, "⚠️ No visit selected for deletion.");
            return;
        }

        String id = labelText.replace("Selected Visitation ID:", "").trim();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete Visitation ID " + id + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        String sql = "DELETE FROM visits WHERE visitationID=?";

        try (Connection conn = database.Dbconn.attemptConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "🗑 Visit deleted successfully!");
                loadVisitData();
                clearInputFields();
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ No visit found with ID: " + id);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Error deleting visit: " + e.getMessage());
        }
    }//GEN-LAST:event_DeleteRActionPerformed

    private void SaveRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveRActionPerformed
        String id = visitationID.getText().trim();
        java.util.Date day = visitDate.getDate();
        String expenseVal = expense.getText().trim();
        String eName = employeeName.getText().trim();
        String bName = branchName.getText().trim();
        String bLoc = branchLocation.getText().trim();

        if (id.isEmpty() || eName.isEmpty() || bName.isEmpty() || day == null) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields (ID, Employee, Branch, Date).");
            return;
        }

        String sql = "INSERT INTO visits (visitationID, day, expense, employee_name, branch_name, branch_location) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = database.Dbconn.attemptConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            pstmt.setDate(2, new java.sql.Date(day.getTime()));
            pstmt.setDouble(3, Double.parseDouble(expenseVal.isEmpty() ? "0" : expenseVal));
            pstmt.setString(4, eName);
            pstmt.setString(5, bName);
            pstmt.setString(6, bLoc);

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "✅ Visit saved successfully!");
            loadVisitData();
            clearInputFields();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "❌ Error saving visit: " + e.getMessage());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "⚠️ Expense must be a number.");
        }
    }//GEN-LAST:event_SaveRActionPerformed

    private void UpdateRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateRActionPerformed
      int row = visitTable.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "⚠️ No visit selected for update.");
        return;
    }

    // Original visitationID from selected row
    String originalID = visitTable.getValueAt(row, 0).toString();

    // Get updated values from input fields
    String newID = visitationID.getText().trim();
    java.util.Date day = visitDate.getDate();
    String expenseStr = expense.getText().trim();
    String empName = employeeName.getText().trim();
    String bName = branchName.getText().trim();
    String bLoc = branchLocation.getText().trim();

    // Validation
    if (newID.isEmpty() || empName.isEmpty() || bName.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in required fields (Visitation ID, Employee Name, Branch Name).");
        return;
    }

    double expenseValue = 0;
    try {
        expenseValue = Double.parseDouble(expenseStr);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "⚠️ Invalid expense value.");
        return;
    }

    java.sql.Date sqlDay = (day != null) ? new java.sql.Date(day.getTime()) : null;

    String sql = "UPDATE visits SET visitationID=?, day=?, expense=?, employee_name=?, branch_name=?, branch_location=? WHERE visitationID=?";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, newID);
        if (sqlDay != null)
            pstmt.setDate(2, sqlDay);
        else
            pstmt.setNull(2, java.sql.Types.DATE);

        pstmt.setDouble(3, expenseValue);
        pstmt.setString(4, empName);
        pstmt.setString(5, bName);
        pstmt.setString(6, bLoc);
        pstmt.setString(7, originalID); // WHERE old ID

        int rows = pstmt.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "✅ Visit updated successfully!");
            loadVisitData();  // reload table
            clearInputFields();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ No visit found with ID: " + originalID);
        }

    } catch (SQLIntegrityConstraintViolationException e) {
        JOptionPane.showMessageDialog(this, "⚠️ The new Visitation ID already exists. Please use a different ID.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error updating visit: " + e.getMessage());
    }
    }//GEN-LAST:event_UpdateRActionPerformed

    private void visitTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_visitTableMouseClicked
                 int row = visitTable.getSelectedRow();
        if (row >= 0) {
            selectedID.setText("Selected Visitation ID: " + visitTable.getValueAt(row, 0).toString());
            visitationID.setText(getCellString(row, 0));
            visitDate.setDate((java.util.Date) visitTable.getValueAt(row, 1));
            expense.setText(getCellString(row, 2));
            employeeName.setText(getCellString(row, 3));
            branchName.setText(getCellString(row, 4));
            branchLocation.setText(getCellString(row, 5));
        }
}
    
    private void clearInputFields() {
        visitationID.setText("");
        visitDate.setDate(null);
        expense.setText("");
        employeeName.setText("");
        branchName.setText("");
        branchLocation.setText("");
        selectedID.setText("Selected Visitation ID: None");
}

    
    

// helper to avoid nulls
private String getCellString(int row, int col) {
       Object v = visitTable.getValueAt(row, col);
        return (v == null) ? "" : v.toString();
    }//GEN-LAST:event_visitTableMouseClicked

    private void employeePActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_employeePActionPerformed
           new Employee().setVisible(true);   // open Visit page
           this.dispose();   
    }//GEN-LAST:event_employeePActionPerformed

    private void BranchPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BranchPActionPerformed
    new Branch().setVisible(true);  // open Branch page
    this.dispose();  
    }//GEN-LAST:event_BranchPActionPerformed

    private void ExportEActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ExportEActionPerformed
          JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Excel File");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Excel Files", "xlsx"));

        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection != JFileChooser.APPROVE_OPTION) return;

        File fileToSave = fileChooser.getSelectedFile();
        if (!fileToSave.getName().toLowerCase().endsWith(".xlsx")) {
            fileToSave = new File(fileToSave.toString() + ".xlsx");
        }

        String sql = "SELECT visitationID, day, expense, employee_name, branch_name, branch_location FROM visits";

        try (Connection conn = database.Dbconn.attemptConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Visits");

            // Header
            String[] headers = {"Visitation ID", "Date", "Expense", "Employee Name", "Branch Name", "Branch Location"};
            XSSFRow headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) headerRow.createCell(i).setCellValue(headers[i]);

            // Data
            int rowNum = 1;
            while (rs.next()) {
                XSSFRow row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(rs.getString("visitationID"));
                row.createCell(1).setCellValue(rs.getString("day"));
                row.createCell(2).setCellValue(rs.getDouble("expense"));
                row.createCell(3).setCellValue(rs.getString("employee_name"));
                row.createCell(4).setCellValue(rs.getString("branch_name"));
                row.createCell(5).setCellValue(rs.getString("branch_location"));
            }

            // Auto-size
            for (int i = 0; i < headers.length; i++) sheet.autoSizeColumn(i);

            try (FileOutputStream out = new FileOutputStream(fileToSave)) {
                workbook.write(out);
            }
            workbook.close();
            JOptionPane.showMessageDialog(this, "✅ Visits exported successfully to:\n" + fileToSave.getAbsolutePath());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "❌ Error exporting file: " + e.getMessage());
        }
    }//GEN-LAST:event_ExportEActionPerformed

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
    private javax.swing.JButton BranchP;
    private javax.swing.JButton DeleteR;
    private javax.swing.JButton ExportE;
    private javax.swing.JPanel Fields;
    private javax.swing.JPanel Fields1;
    private javax.swing.JButton SaveR;
    private javax.swing.JButton UpdateR;
    private javax.swing.JTextField branchLocation;
    private javax.swing.JTextField branchName;
    private javax.swing.JTextField employeeName;
    private javax.swing.JButton employeeP;
    private javax.swing.JTextField expense;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel selectedID;
    private com.toedter.calendar.JDateChooser visitDate;
    private javax.swing.JTable visitTable;
    private javax.swing.JTextField visitationID;
    // End of variables declaration//GEN-END:variables
}

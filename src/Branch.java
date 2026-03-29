
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import javax.swing.JOptionPane;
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
public class Branch extends javax.swing.JFrame {

    /**
     * Creates new form NewJFrame
     */
   public Branch() {
    initComponents();
    setTableColumns();
    loadBranchData();
}

// ----------------------
// Table Setup
// ----------------------
private void setTableColumns() {
    DefaultTableModel model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[]{
        "Branch ID", "Name", "Location", "Description"
    });
    visitTable.setModel(model);
}

private void loadBranchData() {
    DefaultTableModel model = (DefaultTableModel) visitTable.getModel();
    model.setRowCount(0);

    String sql = "SELECT branchID, name, location, description FROM branch";

    try (Connection conn = database.Dbconn.attemptConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        while (rs.next()) {
            Object[] row = {
                rs.getString("branchID"),
                rs.getString("name"),
                rs.getString("location"),
                rs.getString("description")
            };
            model.addRow(row);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error loading branch data: " + e.getMessage());
    }
}

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        Fields = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        branchID = new javax.swing.JTextField();
        name = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        selectedID = new javax.swing.JLabel();
        SaveR = new javax.swing.JButton();
        UpdateR = new javax.swing.JButton();
        DeleteR = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        description = new javax.swing.JTextArea();
        location = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        Fields1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        visitTable = new javax.swing.JTable();
        employeeP = new javax.swing.JButton();
        VisitP = new javax.swing.JButton();
        ExportE = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Dashboard", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 0, 12))); // NOI18N

        Fields.setBorder(javax.swing.BorderFactory.createTitledBorder("Fields"));
        Fields.setName(""); // NOI18N

        jLabel3.setText("Branch ID");

        branchID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                branchIDActionPerformed(evt);
            }
        });

        name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameActionPerformed(evt);
            }
        });

        jLabel4.setText("Name");

        jLabel5.setText("Location");

        jLabel6.setText("Description");

        selectedID.setText("Selected Branch ID: None");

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

        description.setColumns(20);
        description.setRows(5);
        jScrollPane2.setViewportView(description);

        javax.swing.GroupLayout FieldsLayout = new javax.swing.GroupLayout(Fields);
        Fields.setLayout(FieldsLayout);
        FieldsLayout.setHorizontalGroup(
            FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FieldsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FieldsLayout.createSequentialGroup()
                        .addComponent(selectedID, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39))
                    .addComponent(SaveR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(UpdateR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DeleteR, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FieldsLayout.createSequentialGroup()
                        .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(location, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, FieldsLayout.createSequentialGroup()
                                .addGroup(FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                                .addGap(88, 88, 88))
                            .addComponent(branchID, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(name, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        FieldsLayout.setVerticalGroup(
            FieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FieldsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(branchID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(location, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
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
        jLabel2.setText("/ BRANCH LIST");

        Fields1.setBorder(javax.swing.BorderFactory.createTitledBorder("List"));
        Fields1.setName(""); // NOI18N

        visitTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Branch ID", "Name", "Location", "Description"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Double.class, java.lang.String.class, java.lang.String.class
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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        employeeP.setText("Go to Employee List");
        employeeP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                employeePActionPerformed(evt);
            }
        });

        VisitP.setText("Go to Visit List");
        VisitP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VisitPActionPerformed(evt);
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
                        .addComponent(VisitP)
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
                        .addComponent(VisitP)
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

    private void branchIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_branchIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_branchIDActionPerformed

    private void nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameActionPerformed

    private void DeleteRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteRActionPerformed
          String labelText = selectedID.getText().trim();
    if (!labelText.startsWith("Selected Branch ID:")) {
        JOptionPane.showMessageDialog(this, "⚠️ No branch selected for deletion.");
        return;
    }

    String id = labelText.replace("Selected Branch ID:", "").trim();
    int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete Branch ID " + id + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION);

    if (confirm != JOptionPane.YES_OPTION) return;

    String sql = "DELETE FROM branch WHERE branchID=?";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, id);
        int rows = pstmt.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "🗑 Branch deleted successfully!");
            loadBranchData();
            clearInputFields();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ No branch found with ID: " + id);
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error deleting branch: " + e.getMessage());
    }
    }//GEN-LAST:event_DeleteRActionPerformed

    private void SaveRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveRActionPerformed
         String id = branchID.getText().trim();
    String branchNameText = name.getText().trim();
    String branchLoc = location.getText().trim();
    String desc = description.getText().trim();

    if (id.isEmpty() || branchNameText.isEmpty() || branchLoc.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in required fields (Branch ID, Name, Location).");
        return;
    }

    String sql = "INSERT INTO branch (branchID, name, location, description) VALUES (?, ?, ?, ?)";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, id);
        pstmt.setString(2, branchNameText);
        pstmt.setString(3, branchLoc);
        pstmt.setString(4, desc);

        pstmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "✅ Branch saved successfully!");
        loadBranchData();
        clearInputFields();

    } catch (SQLIntegrityConstraintViolationException e) {
        JOptionPane.showMessageDialog(this, "⚠️ Branch ID already exists. Use a different ID.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error saving branch: " + e.getMessage());
    }
    }//GEN-LAST:event_SaveRActionPerformed

    private void UpdateRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateRActionPerformed
      int row = visitTable.getSelectedRow();
    if (row < 0) {
        JOptionPane.showMessageDialog(this, "⚠️ No branch selected for update.");
        return;
    }

    String originalID = visitTable.getValueAt(row, 0).toString(); // old ID
    String newID = branchID.getText().trim();
    String branchNameText = name.getText().trim();
    String branchLoc = location.getText().trim();
    String desc = description.getText().trim();

    if (newID.isEmpty() || branchNameText.isEmpty() || branchLoc.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in required fields (Branch ID, Name, Location).");
        return;
    }

    String sql = "UPDATE branch SET branchID=?, name=?, location=?, description=? WHERE branchID=?";

    try (Connection conn = database.Dbconn.attemptConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1, newID);
        pstmt.setString(2, branchNameText);
        pstmt.setString(3, branchLoc);
        pstmt.setString(4, desc);
        pstmt.setString(5, originalID);

        int rows = pstmt.executeUpdate();
        if (rows > 0) {
            JOptionPane.showMessageDialog(this, "✅ Branch updated successfully!");
            loadBranchData();
            clearInputFields();
        } else {
            JOptionPane.showMessageDialog(this, "⚠️ No branch found with ID: " + originalID);
        }

    } catch (SQLIntegrityConstraintViolationException e) {
        JOptionPane.showMessageDialog(this, "⚠️ New Branch ID already exists. Use a different ID.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error updating branch: " + e.getMessage());
    }
    }//GEN-LAST:event_UpdateRActionPerformed

    private void visitTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_visitTableMouseClicked
                 int row = visitTable.getSelectedRow();
if (row >= 0) {
    selectedID.setText("Selected Branch ID: " + visitTable.getValueAt(row, 0).toString());
    branchID.setText(getCellString(row, 0));
    name.setText(getCellString(row, 1));

    // Since location is a string, set directly
    location.setText(getCellString(row, 2));

    description.setText(getCellString(row, 3));
}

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

    private void VisitPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VisitPActionPerformed
    new Visit().setVisible(true);  // open Branch page
    this.dispose();  
    }//GEN-LAST:event_VisitPActionPerformed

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

// Query Branch table
String sql = "SELECT branchID, name, location, description FROM branch";

try (Connection conn = database.Dbconn.attemptConnection();
     Statement stmt = conn.createStatement();
     ResultSet rs = stmt.executeQuery(sql)) {

    XSSFWorkbook workbook = new XSSFWorkbook();
    XSSFSheet sheet = workbook.createSheet("Branches");

    // Header
    String[] headers = {"Branch ID", "Name", "Location", "Description"};
    XSSFRow headerRow = sheet.createRow(0);
    for (int i = 0; i < headers.length; i++) {
        headerRow.createCell(i).setCellValue(headers[i]);
    }

    // Data
    int rowNum = 1;
    while (rs.next()) {
        XSSFRow row = sheet.createRow(rowNum++);
        row.createCell(0).setCellValue(rs.getString("branchID"));
        row.createCell(1).setCellValue(rs.getString("name"));
        row.createCell(2).setCellValue(rs.getString("location")); // string now
        row.createCell(3).setCellValue(rs.getString("description"));
    }

    // Auto-size columns
    for (int i = 0; i < headers.length; i++) {
        sheet.autoSizeColumn(i);
    }

    try (FileOutputStream out = new FileOutputStream(fileToSave)) {
        workbook.write(out);
    }
    workbook.close();

    JOptionPane.showMessageDialog(this, "✅ Branches exported successfully to:\n" + fileToSave.getAbsolutePath());

} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "❌ Error exporting file: " + e.getMessage());
}

    }//GEN-LAST:event_ExportEActionPerformed
    
    private void clearInputFields() {
    branchID.setText("");
    name.setText("");
    location.setText("");
    description.setText("");
    selectedID.setText("Selected Branch ID: None");
}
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
    private javax.swing.JButton DeleteR;
    private javax.swing.JButton ExportE;
    private javax.swing.JPanel Fields;
    private javax.swing.JPanel Fields1;
    private javax.swing.JButton SaveR;
    private javax.swing.JButton UpdateR;
    private javax.swing.JButton VisitP;
    private javax.swing.JTextField branchID;
    private javax.swing.JTextArea description;
    private javax.swing.JButton employeeP;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField location;
    private javax.swing.JTextField name;
    private javax.swing.JLabel selectedID;
    private javax.swing.JTable visitTable;
    // End of variables declaration//GEN-END:variables
}

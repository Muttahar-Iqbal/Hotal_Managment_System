package javaapplication;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class BookingManagement extends javax.swing.JFrame {
    
    private Connection connection;
    private int selectedBookingId = -1;
    
    public BookingManagement() {
        connectToDatabase();
        initComponents();
        loadBookingData();
        
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            int selectedRow = jTable1.getSelectedRow();
            if (selectedRow >= 0) {
                selectedBookingId = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());
                cid.setText(jTable1.getValueAt(selectedRow, 1).toString());
                rid.setText(jTable1.getValueAt(selectedRow, 2).toString());
                checkin.setText(jTable1.getValueAt(selectedRow, 3).toString());
                checkout.setText(jTable1.getValueAt(selectedRow, 4).toString());
                amount.setText(jTable1.getValueAt(selectedRow, 5).toString());
            }
        });
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cid = new javax.swing.JTextField();
        rid = new javax.swing.JTextField();
        checkin = new javax.swing.JTextField();
        checkout = new javax.swing.JTextField();
        addbutton = new javax.swing.JButton();
        update = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        backbutton = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        amount = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "BookingID", "CustomerID", "RoomID", "CheckInDate", "CheckOutDate", "TotalAmount"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel1.setText("Customer ID");

        jLabel2.setText("Room ID");

        jLabel3.setText("Check IN");

        jLabel4.setText("Check OUT");

        cid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cidActionPerformed(evt);
            }
        });

        checkin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkinActionPerformed(evt);
            }
        });

        checkout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkoutActionPerformed(evt);
            }
        });

        addbutton.setText("ADD Booking");
        addbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addbuttonActionPerformed(evt);
            }
        });

        update.setText("Update Booking");
        update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateActionPerformed(evt);
            }
        });

        delete.setText("Delete Booking");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });

        backbutton.setText("BACK");
        backbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backbuttonActionPerformed(evt);
            }
        });

        jLabel5.setText("Total Amount");

        amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                amountActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(90, 90, 90)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(amount, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE)
                                    .addComponent(checkout)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(125, 125, 125)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cid, javax.swing.GroupLayout.DEFAULT_SIZE, 77, Short.MAX_VALUE)
                                    .addComponent(rid)
                                    .addComponent(checkin)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(12, 12, 12)
                                .addComponent(addbutton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                                .addComponent(update))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(backbutton)
                            .addComponent(jLabel1))))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 604, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(89, 89, 89)
                .addComponent(delete)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(backbutton)
                        .addGap(43, 43, 43)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(cid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(rid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(44, 44, 44)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(checkin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(42, 42, 42)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(checkout, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(38, 38, 38)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(amount, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(84, 84, 84)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(addbutton)
                            .addComponent(update)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 468, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(delete)
                .addGap(43, 43, 43))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    private void connectToDatabase() {
        try {
            String url = "jdbc:mysql://localhost:3306/Hotel";
            String username = "root";
            String password = "Muttahar@123";
            connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + e.getMessage());
        }
    }
    
    private void loadBookingData() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);

        try {
            String query = "SELECT * FROM Bookings";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Object[] row = {
                    rs.getInt("BookingID"),
                    rs.getInt("CustomerID"),
                    rs.getInt("RoomID"),
                    rs.getString("CheckInDate"),
                    rs.getString("CheckOutDate"),
                    rs.getInt("TotalAmount")
                };
                model.addRow(row);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading booking data: " + e.getMessage());
        }
    }
    
    private void checkoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkoutActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_checkoutActionPerformed

    private void backbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backbuttonActionPerformed
        new Menu().setVisible(true);
            this.dispose();
    }//GEN-LAST:event_backbuttonActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        if (selectedBookingId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to delete");
            return;
        }
        try {
                int roomId = Integer.parseInt(rid.getText());
                String query = "DELETE FROM Bookings WHERE BookingID = ?";
                PreparedStatement pstmt = connection.prepareStatement(query);
                pstmt.setInt(1, selectedBookingId);

                int result = pstmt.executeUpdate();
                if (result > 0) {
                    JOptionPane.showMessageDialog(this, "Booking deleted successfully!");
                    loadBookingData();
                    clearFields();
                    selectedBookingId = -1;
                }
                setRoomStatus2(roomId);
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error deleting booking: " + e.getMessage());
            }
    }//GEN-LAST:event_deleteActionPerformed

    private void cidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cidActionPerformed

    private void addbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addbuttonActionPerformed
        if (!validateInputs()) return;

        try {
            int customerId = Integer.parseInt(cid.getText());
            int roomId = Integer.parseInt(rid.getText());
            int totalAmount = Integer.parseInt(amount.getText());
            
            // Check if customer exists
            if (!checkCustomerExists(customerId)) {
                JOptionPane.showMessageDialog(this, "Customer ID does not exist");
                return;
            }
            
            if (!checkRoomExist(roomId)){
               JOptionPane.showMessageDialog(this, "Room ID does not exist");
                return; 
            }
            // Check if room exists and is available
//            if (!isRoomAvailable(roomId, checkin.getText(), checkout.getText())) {
//                JOptionPane.showMessageDialog(this, "Room is not available for the selected dates");
//                return;
//            }
                       
            String query = "INSERT INTO Bookings (CustomerID, RoomID, CheckInDate, CheckOutDate, TotalAmount) " +
                          "VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setInt(1, customerId);
            pstmt.setInt(2, roomId);
            pstmt.setString(3, checkin.getText());
            pstmt.setString(4, checkout.getText());
            pstmt.setInt(5, totalAmount);
            
            int result = pstmt.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Booking added successfully!");
                loadBookingData();
                clearFields();
            }
            setRoomStatus(roomId);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error adding booking: " + e.getMessage());
        }
    }//GEN-LAST:event_addbuttonActionPerformed

    private void updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateActionPerformed
        if (selectedBookingId == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to update");
            return;
        }
        
        if (!validateInputs()) return;

        try {
            int customerId = Integer.parseInt(cid.getText());
            int roomId = Integer.parseInt(rid.getText());
            int totalAmount = Integer.parseInt(amount.getText());
            
            if (!checkCustomerExists(customerId)) {
                JOptionPane.showMessageDialog(this, "Customer ID does not exist");
                return;
            }
            
            String query = "UPDATE Bookings SET CustomerID=?, RoomID=?, CheckInDate=?, CheckOutDate=?, " +
                          "TotalAmount=? WHERE BookingID=?";
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setInt(1, customerId);
            pstmt.setInt(2, roomId);
            pstmt.setString(3, checkin.getText());
            pstmt.setString(4, checkout.getText());
            pstmt.setInt(5, totalAmount);
            pstmt.setInt(6, selectedBookingId);

            int result = pstmt.executeUpdate();
            if (result > 0) {
                JOptionPane.showMessageDialog(this, "Booking updated successfully!");
                loadBookingData();
                clearFields();
                selectedBookingId = -1;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating booking: " + e.getMessage());
        }
    }//GEN-LAST:event_updateActionPerformed

    private void checkinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkinActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_checkinActionPerformed

    private void amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_amountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_amountActionPerformed
    
    private void setRoomStatus(int roomId){
        try{
            String query = "Update Rooms Set RoomStatus = ? Where RoomID = ?";
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, "Booked");
            pstmt.setInt(2, roomId);
            int res = pstmt.executeUpdate();
            if (res==0){
                JOptionPane.showMessageDialog(this, "Error updating room status: ");
            }
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating booking: " + e.getMessage());
        }
    }
        private void setRoomStatus2(int roomId){
        try{
            String query = "Update Rooms Set RoomStatus = ? Where RoomID = ?";
            PreparedStatement pstmt = connection.prepareStatement(query);
            pstmt.setString(1, "Available");
            pstmt.setInt(2, roomId);
            int res = pstmt.executeUpdate();
            if (res==0){
                JOptionPane.showMessageDialog(this, "Error updating room status: ");
            }
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error updating booking: " + e.getMessage());
        }
    }
     
    
    private boolean checkCustomerExists(int customerId) throws SQLException {
        String query = "SELECT COUNT(*) FROM Customers WHERE CustomerID = ?";
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, customerId);
        ResultSet rs = pstmt.executeQuery();
        rs.next();
        return rs.getInt(1) > 0;
    }
    
    private boolean checkRoomExist(int roomId) throws SQLException {
        String query = "SELECT COUNT(*) FROM Rooms WHERE RoomID = ?";
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, roomId);
        ResultSet rs = pstmt.executeQuery();
        rs.next();
        return rs.getInt(1) > 0;
    }
    
//    private boolean isRoomAvailable(int roomId, String checkIn, String checkOut) throws SQLException {
//        String query = "SELECT COUNT(*) FROM Bookings WHERE RoomID = ? AND " +
//                      "((CheckInDate BETWEEN ? AND ?) OR (CheckOutDate BETWEEN ? AND ?)) " +
//                      "AND BookingID != ?";
//        PreparedStatement pstmt = connection.prepareStatement(query);
//        pstmt.setInt(1, roomId);
//        pstmt.setString(2, checkIn);
//        pstmt.setString(3, checkOut);
//        pstmt.setString(4, checkIn);
//        pstmt.setString(5, checkOut);
//        pstmt.setInt(6, selectedBookingId == -1 ? 0 : selectedBookingId);
//        
//        ResultSet rs = pstmt.executeQuery();
//        rs.next();
//        return rs.getInt(1) == 0;
//    }
    
    private boolean validateInputs() {
        if (cid.getText().isEmpty() || rid.getText().isEmpty() || 
            checkin.getText().isEmpty() || checkout.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields");
            return false;
        }

        try {
            Integer.parseInt(cid.getText());
            Integer.parseInt(rid.getText());
            Integer.parseInt(amount.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Customer ID and Room ID must be numbers");
            return false;
        }
        return true;
    }
    
    private void clearFields() {
        cid.setText("");
        rid.setText("");
        checkin.setText("");
        checkout.setText("");
        amount.setText("");
    }
    
    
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
            java.util.logging.Logger.getLogger(BookingManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BookingManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BookingManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BookingManagement.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new BookingManagement().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addbutton;
    private javax.swing.JTextField amount;
    private javax.swing.JButton backbutton;
    private javax.swing.JTextField checkin;
    private javax.swing.JTextField checkout;
    private javax.swing.JTextField cid;
    private javax.swing.JButton delete;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField rid;
    private javax.swing.JButton update;
    // End of variables declaration//GEN-END:variables
}

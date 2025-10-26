package capaEjercicio2;

import java.awt.Font;
import java.awt.event.ItemEvent;

public class InterfazEjercicio2 extends javax.swing.JFrame {

    public InterfazEjercicio2() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        cmbTamanioLetra = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        cmbTamanioLetra.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "12", "14", "16", "18", "20" }));
        cmbTamanioLetra.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbTamanioLetraItemStateChanged(evt);
            }
        });
        cmbTamanioLetra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTamanioLetraActionPerformed(evt);
            }
        });

        jLabel1.setText("Texto EJEMPLO");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(cmbTamanioLetra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(108, 108, 108))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbTamanioLetra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addContainerGap(174, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbTamanioLetraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTamanioLetraActionPerformed
        try {
        // Obtenemos el tamaño seleccionado (directamente porque ActionPerformed solo salta una vez)
        String tamanoSeleccionadoStr = (String) cmbTamanioLetra.getSelectedItem();

        // Convertimos a número
        int nuevoTamano = Integer.parseInt(tamanoSeleccionadoStr);

        // Obtenemos fuente actual
        Font fuenteActual = jLabel1.getFont();

        // Creamos nueva fuente
        Font nuevaFuente = new Font(fuenteActual.getName(), fuenteActual.getStyle(), nuevoTamano);

        // Aplicamos la nueva fuente
        jLabel1.setFont(nuevaFuente);

    } catch (NumberFormatException e) {
        System.err.println("Error al convertir el tamaño de fuente: " + e.getMessage());
    } catch (Exception e) {
        System.err.println("Ocurrió un error inesperado: " + e.getMessage());
    }
    }//GEN-LAST:event_cmbTamanioLetraActionPerformed

    private void cmbTamanioLetraItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbTamanioLetraItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbTamanioLetraItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cmbTamanioLetra;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package practica3;
import java.util.TreeSet; // 1. Importación necesaria
import javax.swing.JOptionPane;

public class EjTreeSet extends javax.swing.JFrame {
    
    // 2. Declaramos el campo privado para guardar la referencia del TreeSet
    private TreeSet<Coche> setCochesLocal;
    
    public EjTreeSet(TreeSet<Coche> setPrincipal) {
        initComponents();
        this.setCochesLocal = setPrincipal; // Guardamos la referencia
    }

    private EjTreeSet() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    public void mostrarTreeSet() {
        // 1. Limpiamos el JTextArea (txtMostrardatos)
        txtMostrardatos.setText(""); 

        // 2. Usamos StringBuilder 
        StringBuilder sb = new StringBuilder();
        // 💡 Corrección del mensaje de ordenamiento 
        sb.append("--- Contenido del TreeSet (Ordenado automáticamente por Matrícula) ---\n");

        // 3. Recorremos la colección
        for (Coche coche : setCochesLocal) {
            sb.append(coche.toString()).append("\n"); 
        }

        // 4. Actualizamos el JTextArea
        txtMostrardatos.setText(sb.toString());
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnEliminar = new javax.swing.JButton();
        btnInsertar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        txtModel = new javax.swing.JTextField();
        txtMatricula = new javax.swing.JTextField();
        txtMarca = new javax.swing.JTextField();
        txtcolor = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtMostrardatos = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnInsertar.setText("Insertar");
        btnInsertar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertarActionPerformed(evt);
            }
        });

        btnBuscar.setText("buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        txtModel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtModelActionPerformed(evt);
            }
        });

        txtMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMatriculaActionPerformed(evt);
            }
        });

        txtMarca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMarcaActionPerformed(evt);
            }
        });

        txtcolor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcolorActionPerformed(evt);
            }
        });

        jLabel1.setText("Ingresa el color");

        jLabel2.setText("Ingresa el modelo");

        jLabel3.setText("Ingresa la marca");

        jLabel4.setText("Ingresa la matricula");

        txtMostrardatos.setColumns(20);
        txtMostrardatos.setRows(5);
        jScrollPane1.setViewportView(txtMostrardatos);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(141, 141, 141)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtcolor, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(91, 91, 91))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(71, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 899, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(725, Short.MAX_VALUE)
                    .addComponent(btnInsertar, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(90, 90, 90)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtModel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtcolor, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 69, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(111, 111, 111)
                    .addComponent(btnInsertar, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(478, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertarActionPerformed
    if (txtMarca.getText().isEmpty() || txtModel.getText().isEmpty() || 
        txtcolor.getText().isEmpty() || txtMatricula.getText().isEmpty()) {
        
        JOptionPane.showMessageDialog(this, 
            "Debe llenar todos los campos (Marca, Modelo, Color, Matrícula) antes de insertar.", 
            "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
        return; 
    }
    
    // 2. Leer los datos y crear Coche
    String marca = txtMarca.getText();
    String modelo = txtModel.getText();
    String color = txtcolor.getText();
    String matricula = txtMatricula.getText();
    Coche nuevoCoche = new Coche(marca, modelo, color, matricula);
    
    // ⭐ ¡BLOQUE DE CÓDIGO ELIMINADO! ⭐
    // El chequeo manual de Matrícula ya no es necesario gracias al compareTo()
    
    // 3. Insertar en el TreeSet y verificar el resultado
    // Si la Matrícula ya existe (compareTo() devuelve 0), fueAgregado será false.
    boolean fueAgregado = setCochesLocal.add(nuevoCoche);
    
    // 4. Mostrar el resultado y actualizar la vista
    if (fueAgregado) {
        // ✅ Mensaje de éxito: Indica que está ordenado por MATRÍCULA
        JOptionPane.showMessageDialog(this, 
            "✅ Coche agregado al TreeSet. Ordenado automáticamente por Matrícula: " + matricula, 
            "Inserción Exitosa", JOptionPane.INFORMATION_MESSAGE);
        
        txtMarca.setText("");
        txtModel.setText("");
        txtcolor.setText("");
        txtMatricula.setText("");
        
        mostrarTreeSet(); // Actualiza la vista
        
    } else {
        // ❌ Mensaje de error: Confirma que la Matrícula ya existe
        JOptionPane.showMessageDialog(this, 
            "❌ ERROR: El coche NO fue agregado.\nYa existe un coche con la Matrícula: " + matricula, 
            "Error de Matrícula Duplicada", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_btnInsertarActionPerformed

    private void txtMarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMarcaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMarcaActionPerformed

    private void txtModelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtModelActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtModelActionPerformed

    private void txtcolorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcolorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcolorActionPerformed

    private void txtMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMatriculaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMatriculaActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
         //. VALIDACIÓN DE CAMPOS VACÍOS (¡Primer paso!)
    if (txtMatricula.getText().isEmpty()) {
    
     JOptionPane.showMessageDialog(this, 
        "Debe llenar el campo **Matrícula** para buscar un coche.", 
        "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
     return; // Detiene el método aquí si falta la Matrícula.
    }
        // 1. Leer los datos de los campos para crear el objeto a buscar
    String marca = txtMarca.getText();
    String modelo = txtModel.getText();
    String color = txtcolor.getText();
    String matricula = txtMatricula.getText();
    
    // 2. Crear el objeto Coche que queremos buscar
    Coche cocheBuscado = new Coche(marca, modelo, color, matricula);
    
    // 3. Usar contains() en el TreeSet
    // contains() utiliza el método equals() de Coche para comparar, 
    // lo que verifica los 4 campos.
    boolean encontrado = setCochesLocal.contains(cocheBuscado);
    
    // 4. Mostrar el resultado
    if (encontrado) {
        JOptionPane.showMessageDialog(this, 
            " ¡Coche encontrado! datos encontrados existentes en el TreeSet.", 
            "Búsqueda Exitosa", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, 
            " Coche NO encontrado. datos NO encontrados, verifica los datos", 
            "Búsqueda Fallida", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
       // 🛑 1. VALIDACIÓN DE CAMPOS VACÍOS (¡Primer paso!)
    if (txtMatricula.getText().isEmpty()) {
    
        JOptionPane.showMessageDialog(this, 
            "Debe llenar el campo **Matrícula** para buscar un coche.", 
            "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
        return; // Detiene el método aquí si falta la Matrícula.
    }
        // 1. Leer los datos de los campos para crear el objeto a eliminar
    String marca = txtMarca.getText();
    String modelo = txtModel.getText();
    String color = txtcolor.getText();
    String matricula = txtMatricula.getText();
    
    // 2. Crear el objeto Coche que representa el coche a eliminar
    // Esto es necesario para que el método remove() tenga algo que buscar.
    Coche cocheAEliminar = new Coche(marca, modelo, color, matricula);
    
    // 3. Usar remove() en el TreeSet
    // remove() usa el método equals() de Coche (comparando los 4 campos)
    // Devuelve true si el objeto fue encontrado y eliminado, false si no lo encuentra.
    boolean fueEliminado = setCochesLocal.remove(cocheAEliminar);
    
    // 4. Mostrar el resultado
    if (fueEliminado) {
        JOptionPane.showMessageDialog(this, 
            "🗑️ ¡Coche eliminado con éxito!\nLa combinación exacta fue removida del TreeSet.", 
            "Eliminación Exitosa", JOptionPane.INFORMATION_MESSAGE);
            
        // Limpiamos los campos después de la operación
        txtMarca.setText("");
        txtModel.setText("");
        txtcolor.setText("");
        txtMatricula.setText("");
        
        mostrarTreeSet();
    } else {
        JOptionPane.showMessageDialog(this, 
            "❌ Coche NO encontrado. No se eliminó nada.\nLa combinación de datos no existe en el TreeSet.", 
            "Eliminación Fallida", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_btnEliminarActionPerformed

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
            java.util.logging.Logger.getLogger(EjTreeSet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EjTreeSet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EjTreeSet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EjTreeSet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EjTreeSet().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnInsertar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtMarca;
    private javax.swing.JTextField txtMatricula;
    private javax.swing.JTextField txtModel;
    private javax.swing.JTextArea txtMostrardatos;
    private javax.swing.JTextField txtcolor;
    // End of variables declaration//GEN-END:variables
}

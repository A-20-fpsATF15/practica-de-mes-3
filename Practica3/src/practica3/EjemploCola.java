
package practica3;

import javax.swing.JOptionPane;


public class EjemploCola extends javax.swing.JFrame {
// 1. Campo privado: Guarda la referencia a la Cola que recibimos.
    private Cola<Coche> colaCochesLocal; 
    
    // 2. Constructor: Recibe la Cola principal.
    public EjemploCola(Cola<Coche> colaPrincipal) {
        initComponents();
        // Guardamos la referencia para poder manipularla localmente.
        this.colaCochesLocal = colaPrincipal;
    }

    private EjemploCola() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    public void mostrarCola() {
    // 1. Usamos el toString() que creamos para obtener la representación visual
    String visualizacion = colaCochesLocal.toString();
    
    // 2. Actualizamos el JTextArea con la visualización (FRENTE -> [Coche] -> FIN)
    txtMostrardatos.setText(visualizacion);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        txtMostrardatos = new javax.swing.JTextArea();
        btnIngre = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        txtcolor = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtModel = new javax.swing.JTextField();
        txtMatricula = new javax.swing.JTextField();
        txtMarca = new javax.swing.JTextField();
        btnEstaVacia = new javax.swing.JButton();
        btnPrimero = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txtMostrardatos.setColumns(20);
        txtMostrardatos.setRows(5);
        jScrollPane1.setViewportView(txtMostrardatos);

        btnIngre.setText("Ingresar coche");
        btnIngre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIngreActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar coche");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        jLabel1.setText("Ingresa el color");

        jLabel2.setText("Ingresa el modelo");

        jLabel3.setText("Ingresa la marca");

        jLabel4.setText("Ingresa la matricula");

        btnEstaVacia.setText("Esta vacia??");
        btnEstaVacia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEstaVaciaActionPerformed(evt);
            }
        });

        btnPrimero.setText("quien esta primero");
        btnPrimero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrimeroActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtcolor, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 899, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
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
                        .addComponent(txtMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPrimero, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(206, 206, 206))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnIngre, javax.swing.GroupLayout.DEFAULT_SIZE, 191, Short.MAX_VALUE)
                            .addComponent(btnEstaVacia, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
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
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(52, 52, 52)
                                .addComponent(btnIngre, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(87, 87, 87)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(36, 36, 36)
                        .addComponent(btnEstaVacia, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(14, 14, 14)
                .addComponent(btnPrimero, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 239, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnIngreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIngreActionPerformed
                                                  
    // 1. (Validación de campos aquí) ...
        
    if (txtMarca.getText().isEmpty() ||
        txtModel.getText().isEmpty() ||
        txtcolor.getText().isEmpty() ||
        txtMatricula.getText().isEmpty()) {

        JOptionPane.showMessageDialog(this, 
            "Debe llenar todos los campos (Marca, Modelo, Color, Matrícula) para insertar un coche.", 
            "Datos Faltantes", JOptionPane.WARNING_MESSAGE);
        return; // Detiene la ejecución aquí.
    }

    // 2. Leer datos
    String marca = txtMarca.getText();
    String modelo = txtModel.getText();
    String color = txtcolor.getText();
    String matricula = txtMatricula.getText();

    // 3. Crear el objeto Coche
    Coche nuevoCoche = new Coche(marca, modelo, color, matricula);

    // 4. Llamar al método insertar() de tu cola (No devuelve boolean, solo inserta)
    colaCochesLocal.insertar(nuevoCoche);

    // 5. Limpiar los campos para la siguiente inserción
    txtMarca.setText("");
    txtModel.setText("");
    txtcolor.setText("");
    txtMatricula.setText("");

    // 6. Mostrar la cola actualizada y dar feedback
    mostrarCola();
    JOptionPane.showMessageDialog(this, "¡Coche encolado correctamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_btnIngreActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (colaCochesLocal.esVacia()) {
              JOptionPane.showMessageDialog(this, 
                  "La cola está vacía. No hay coches para desencolar.", 
                  "Cola Vacía", JOptionPane.WARNING_MESSAGE);
              return; 
          }
    
        // 2. Desencolar (Eliminar el elemento del frente y guardar el objeto)
        Coche cocheEliminado = colaCochesLocal.eliminar();
    
         // 3. Dar feedback al usuario (usamos la Matrícula para identificarlo)
        JOptionPane.showMessageDialog(this, 
            "¡Coche desencolado exitosamente! Matrícula eliminada: " + cocheEliminado.getMatricula(), 
            "Desencolado Exitoso", JOptionPane.INFORMATION_MESSAGE);

        // 4. Actualizar la visualización de la cola
        mostrarCola();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       
    // 1. Validar solo la Matrícula
    if (txtMatricula.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, 
            "Debe ingresar la Matrícula para buscar.", 
            "Dato Faltante", JOptionPane.WARNING_MESSAGE);
        return;
    }
    
    // 2. Leer los datos
    String matriculaBuscada = txtMatricula.getText();
    
    // 3. Crear el Coche temporal de búsqueda
    // Usamos cadenas vacías porque tu método Coche.equals() ignora Marca, Modelo y Color.
    Coche cocheBuscado = new Coche("", "", "", matriculaBuscada);
    
    // 4. Llamar al método buscar() de tu cola. Devuelve true o false.
    boolean encontrado = colaCochesLocal.buscar(cocheBuscado);
    
    // 5. Informar el resultado
    if (encontrado) {
        JOptionPane.showMessageDialog(this, 
            "¡Coche encontrado! La matrícula " + matriculaBuscada + " existe en la Cola.", 
            "Búsqueda Exitosa", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, 
            "Coche NO encontrado. La matrícula " + matriculaBuscada + " no está en la Cola.", 
            "Búsqueda Fallida", JOptionPane.WARNING_MESSAGE);
    }

    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnEstaVaciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstaVaciaActionPerformed
                                            
    // Llama al método esVacia() de tu clase Cola
    if (colaCochesLocal.esVacia()) {
        JOptionPane.showMessageDialog(this, 
            "✅ La cola NO contiene elementos. Está completamente vacía.", 
            "Estado de la Cola", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, 
            "❌ La cola contiene " + colaCochesLocal.getTam() + " elementos.", 
            "Estado de la Cola", JOptionPane.INFORMATION_MESSAGE);
    }

    }//GEN-LAST:event_btnEstaVaciaActionPerformed

    private void btnPrimeroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeroActionPerformed
                                                  
    // 1. Verificar si la cola está vacía
    if (colaCochesLocal.esVacia()) {
        JOptionPane.showMessageDialog(this, 
            "La cola está vacía. No hay un primer elemento que mostrar.", 
            "Cola Vacía", JOptionPane.WARNING_MESSAGE);
        return; 
    }
    
    // 2. Obtener (ver) el elemento del frente sin eliminarlo
    Coche cocheFrente = colaCochesLocal.obtenerFrente();
    
    // 3. Mostrar el detalle del coche (usando el Coche.toString())
    JOptionPane.showMessageDialog(this, 
        "El primer coche en la cola es: \n" + cocheFrente.toString(), 
        "Elemento del Frente", JOptionPane.INFORMATION_MESSAGE);

    }//GEN-LAST:event_btnPrimeroActionPerformed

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
            java.util.logging.Logger.getLogger(EjemploCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EjemploCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EjemploCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EjemploCola.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EjemploCola().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnEstaVacia;
    private javax.swing.JButton btnIngre;
    private javax.swing.JButton btnPrimero;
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

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vistas;

import java.awt.Color;
import java.awt.Component;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author User
 */
public class VistaAlgoritmoFifoConBelady extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VistaAlgoritmoFifoConBelady.class.getName());
    private JTable[] tablas;
    private final List<List<Integer>> filasPintadas = new ArrayList<>();

    /**
     * Creates new form VistaAlgoritmoFifoConBelady
     */
    public VistaAlgoritmoFifoConBelady() {
        initComponents();
        configurarTablas();
    }

    private void configurarTablas() {
        tablas = new JTable[]{
            tblPrimeraEjecucionVistaConBelady,
            tblSegundaEjecucionVistaConBelady,
            tblTerceraEjecucionVistaConBelady
        };

        for (JTable tabla : tablas) {
            List<Integer> pintadas = new ArrayList<>();
            filasPintadas.add(pintadas);
            tabla.setModel(new DefaultTableModel());
            tabla.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

            tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable t, Object value,
                        boolean isSelected, boolean hasFocus, int row, int column) {
                    Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, column);
                    if (!isSelected) {
                        boolean fallo = column < pintadas.size() && pintadas.get(column) == row;
                        c.setBackground(fallo ? Color.PINK : Color.WHITE);
                    }
                    return c;
                }
            });
        }
    }

    public void agregarFallo(int corrida, String titulo, List<Integer> marcos,
            int cantidadMarcos, int filaPintada) {
        DefaultTableModel modelo = (DefaultTableModel) tablas[corrida].getModel();
        modelo.setRowCount(cantidadMarcos);
        filasPintadas.get(corrida).add(filaPintada);

        int col = modelo.getColumnCount();
        modelo.addColumn(titulo);

        for (int fila = 0; fila < cantidadMarcos; fila++) {
            Object valor = (fila < marcos.size()) ? marcos.get(fila) : "-";
            modelo.setValueAt(valor, fila, col);
        }
    }

    public void limpiarDatos() {

        txtMarcoPrimeraEjecucionVistaConBelady.setText("");
        txtMarcoSegundaEjecucionVistaConBelady.setText("");
        txtMarcoTerceraEjecucionVistaConBelady.setText("");
        txtNumReferenciasVistaConBelady.setText("");
        txtReferenciasVistaConBelady.setText("");
        txtTotalAciertosPrimeraEjecucionVistaConBelady.setText("");
        txtTotalAciertosSegundaEjecucionVistaConBelady.setText("");
        txtTotalAciertosTerceraEjecucionVistaConBelady.setText("");
        txtTotalFallosPrimeraEjecuccionVistaConBelady.setText("");
        txtTotalFallosSegundaEjecucionVistaConBelady.setText("");
        txtTotalFallosTerceraEjecucionVistaConBelady.setText("");

        for (int i = 0; i < tablas.length; i++) {
            filasPintadas.get(i).clear();
            DefaultTableModel modelo = (DefaultTableModel) tablas[i].getModel();
            modelo.setRowCount(0);
            modelo.setColumnCount(0);
        }
    }

    public void mostrarAnalisisDeBelady(String analisis) {
        JOptionPane.showMessageDialog(this, analisis,"Análisis de Belady", JOptionPane.INFORMATION_MESSAGE);
    }

    public void cargarDatosGenerales(String numReferencias, String referencias) {
        txtNumReferenciasVistaConBelady.setText(numReferencias);
        txtReferenciasVistaConBelady.setText(referencias);

    }

    public void cargarDatosPrimeraEjecucion(String numMarcos, String totalFallos, String totalAciertos) {
        txtMarcoPrimeraEjecucionVistaConBelady.setText(numMarcos);
        txtTotalAciertosPrimeraEjecucionVistaConBelady.setText(totalAciertos);
        txtTotalFallosPrimeraEjecuccionVistaConBelady.setText(totalFallos);
    }

    public void cargarDatosSegundaEjecucion(String numMarcos, String totalFallos, String totalAciertos) {
        txtMarcoSegundaEjecucionVistaConBelady.setText(numMarcos);
        txtTotalAciertosSegundaEjecucionVistaConBelady.setText(totalAciertos);
        txtTotalFallosSegundaEjecucionVistaConBelady.setText(totalFallos);
    }

    public void cargarDatosTerceraEjecucion(String numMarcos, String totalFallos, String totalAciertos) {
        txtMarcoTerceraEjecucionVistaConBelady.setText(numMarcos);
        txtTotalAciertosTerceraEjecucionVistaConBelady.setText(totalAciertos);
        txtTotalFallosTerceraEjecucionVistaConBelady.setText(totalFallos);
    }

    public JButton getBtnIngresarNuevosDatosVistaFifoConBelady() {
        return btnIngresarNuevosDatosVistaFifoConBelady;
    }

    public JTable getTblPrimeraEjecucionVistaConBelady() {
        return tblPrimeraEjecucionVistaConBelady;
    }

    public JTable getTblSegundaEjecucionVistaConBelady() {
        return tblSegundaEjecucionVistaConBelady;
    }

    public JTable getTblTerceraEjecucionVistaConBelady() {
        return tblTerceraEjecucionVistaConBelady;
    }

    public JTextField getTxtMarcoPrimeraEjecucionVistaConBelady() {
        return txtMarcoPrimeraEjecucionVistaConBelady;
    }

    public JTextField getTxtMarcoSegundaEjecucionVistaConBelady() {
        return txtMarcoSegundaEjecucionVistaConBelady;
    }

    public JTextField getTxtMarcoTerceraEjecucionVistaConBelady() {
        return txtMarcoTerceraEjecucionVistaConBelady;
    }

    public JTextField getTxtNumReferenciasVistaConBelady() {
        return txtNumReferenciasVistaConBelady;
    }

    public JTextField getTxtReferenciasVistaConBelady() {
        return txtReferenciasVistaConBelady;
    }

    public JTextField getTxtTotalAciertosPrimeraEjecucionVistaConBelady() {
        return txtTotalAciertosPrimeraEjecucionVistaConBelady;
    }

    public JTextField getTxtTotalAciertosSegundaEjecucionVistaConBelady() {
        return txtTotalAciertosSegundaEjecucionVistaConBelady;
    }

    public JTextField getTxtTotalAciertosTerceraEjecucionVistaConBelady() {
        return txtTotalAciertosTerceraEjecucionVistaConBelady;
    }

    public JTextField getTxtTotalFallosPrimeraEjecuccionVistaConBelady() {
        return txtTotalFallosPrimeraEjecuccionVistaConBelady;
    }

    public JTextField getTxtTotalFallosSegundaEjecucionVistaConBelady() {
        return txtTotalFallosSegundaEjecucionVistaConBelady;
    }

    public JTextField getTxtTotalFallosTerceraEjecucionVistaConBelady() {
        return txtTotalFallosTerceraEjecucionVistaConBelady;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtMarcoPrimeraEjecucionVistaConBelady = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtTotalFallosPrimeraEjecuccionVistaConBelady = new javax.swing.JTextField();
        txtTotalAciertosPrimeraEjecucionVistaConBelady = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPrimeraEjecucionVistaConBelady = new javax.swing.JTable();
        txtReferenciasVistaConBelady = new javax.swing.JTextField();
        txtNumReferenciasVistaConBelady = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblSegundaEjecucionVistaConBelady = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTerceraEjecucionVistaConBelady = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtTotalAciertosSegundaEjecucionVistaConBelady = new javax.swing.JTextField();
        txtTotalFallosSegundaEjecucionVistaConBelady = new javax.swing.JTextField();
        txtMarcoSegundaEjecucionVistaConBelady = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtTotalAciertosTerceraEjecucionVistaConBelady = new javax.swing.JTextField();
        txtTotalFallosTerceraEjecucionVistaConBelady = new javax.swing.JTextField();
        txtMarcoTerceraEjecucionVistaConBelady = new javax.swing.JTextField();
        btnIngresarNuevosDatosVistaFifoConBelady = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        txtMarcoPrimeraEjecucionVistaConBelady.setEditable(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Marcos:");

        jLabel5.setText("Total fallos:");

        txtTotalFallosPrimeraEjecuccionVistaConBelady.setEditable(false);

        txtTotalAciertosPrimeraEjecucionVistaConBelady.setEditable(false);
        txtTotalAciertosPrimeraEjecucionVistaConBelady.addActionListener(this::txtTotalAciertosPrimeraEjecucionVistaConBeladyActionPerformed);

        jLabel6.setText("Total aciertos:");

        tblPrimeraEjecucionVistaConBelady.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblPrimeraEjecucionVistaConBelady);

        txtReferenciasVistaConBelady.setEditable(false);
        txtReferenciasVistaConBelady.addActionListener(this::txtReferenciasVistaConBeladyActionPerformed);

        txtNumReferenciasVistaConBelady.setEditable(false);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Num referencias:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Referencias:");

        tblSegundaEjecucionVistaConBelady.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tblSegundaEjecucionVistaConBelady);

        tblTerceraEjecucionVistaConBelady.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblTerceraEjecucionVistaConBelady);

        jPanel2.setBackground(new java.awt.Color(0, 51, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ejecución de algoritmo FIFO con anomalia de Belady");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(169, 169, 169)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 481, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Marcos:");

        jLabel12.setText("Total fallos:");

        jLabel13.setText("Total aciertos:");

        txtTotalAciertosSegundaEjecucionVistaConBelady.setEditable(false);
        txtTotalAciertosSegundaEjecucionVistaConBelady.addActionListener(this::txtTotalAciertosSegundaEjecucionVistaConBeladyActionPerformed);

        txtTotalFallosSegundaEjecucionVistaConBelady.setEditable(false);

        txtMarcoSegundaEjecucionVistaConBelady.setEditable(false);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("Marcos:");

        jLabel15.setText("Total fallos:");

        jLabel16.setText("Total aciertos:");

        txtTotalAciertosTerceraEjecucionVistaConBelady.setEditable(false);
        txtTotalAciertosTerceraEjecucionVistaConBelady.addActionListener(this::txtTotalAciertosTerceraEjecucionVistaConBeladyActionPerformed);

        txtTotalFallosTerceraEjecucionVistaConBelady.setEditable(false);

        txtMarcoTerceraEjecucionVistaConBelady.setEditable(false);

        btnIngresarNuevosDatosVistaFifoConBelady.setBackground(new java.awt.Color(255, 255, 0));
        btnIngresarNuevosDatosVistaFifoConBelady.setText("Ingresar nuevos datos");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnIngresarNuevosDatosVistaFifoConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(58, 58, 58)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel13)
                                .addComponent(jLabel12)
                                .addComponent(jLabel11)
                                .addComponent(jLabel6)
                                .addComponent(jLabel5)
                                .addComponent(jLabel3))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel16)
                                    .addComponent(jLabel15)
                                    .addComponent(jLabel14))
                                .addGap(1, 1, 1)))
                        .addGap(31, 31, 31)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtTotalFallosTerceraEjecucionVistaConBelady, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(txtMarcoTerceraEjecucionVistaConBelady)
                                .addComponent(txtTotalAciertosTerceraEjecucionVistaConBelady))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtTotalAciertosSegundaEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTotalFallosSegundaEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtTotalAciertosPrimeraEjecucionVistaConBelady)
                                        .addComponent(txtTotalFallosPrimeraEjecuccionVistaConBelady, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(txtMarcoPrimeraEjecucionVistaConBelady)
                                        .addComponent(txtMarcoSegundaEjecucionVistaConBelady, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))))))
                .addGap(90, 90, 90))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(23, 23, 23)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel2)
                        .addComponent(jLabel4))
                    .addGap(24, 24, 24)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtReferenciasVistaConBelady, javax.swing.GroupLayout.DEFAULT_SIZE, 167, Short.MAX_VALUE)
                        .addComponent(txtNumReferenciasVistaConBelady))
                    .addContainerGap(415, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(btnIngresarNuevosDatosVistaFifoConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(txtMarcoPrimeraEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtTotalFallosPrimeraEjecuccionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtTotalAciertosPrimeraEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(61, 61, 61)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel11)
                            .addComponent(txtMarcoSegundaEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(txtTotalFallosSegundaEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(txtTotalAciertosSegundaEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(77, 77, 77)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtMarcoTerceraEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(11, 11, 11)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(txtTotalFallosTerceraEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel16)
                            .addComponent(txtTotalAciertosTerceraEjecucionVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(46, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(94, 94, 94)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(txtNumReferenciasVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtReferenciasVistaConBelady, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4))
                    .addContainerGap(512, Short.MAX_VALUE)))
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

    private void txtTotalAciertosPrimeraEjecucionVistaConBeladyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalAciertosPrimeraEjecucionVistaConBeladyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalAciertosPrimeraEjecucionVistaConBeladyActionPerformed

    private void txtReferenciasVistaConBeladyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReferenciasVistaConBeladyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtReferenciasVistaConBeladyActionPerformed

    private void txtTotalAciertosSegundaEjecucionVistaConBeladyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalAciertosSegundaEjecucionVistaConBeladyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalAciertosSegundaEjecucionVistaConBeladyActionPerformed

    private void txtTotalAciertosTerceraEjecucionVistaConBeladyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTotalAciertosTerceraEjecucionVistaConBeladyActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTotalAciertosTerceraEjecucionVistaConBeladyActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIngresarNuevosDatosVistaFifoConBelady;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tblPrimeraEjecucionVistaConBelady;
    private javax.swing.JTable tblSegundaEjecucionVistaConBelady;
    private javax.swing.JTable tblTerceraEjecucionVistaConBelady;
    private javax.swing.JTextField txtMarcoPrimeraEjecucionVistaConBelady;
    private javax.swing.JTextField txtMarcoSegundaEjecucionVistaConBelady;
    private javax.swing.JTextField txtMarcoTerceraEjecucionVistaConBelady;
    private javax.swing.JTextField txtNumReferenciasVistaConBelady;
    private javax.swing.JTextField txtReferenciasVistaConBelady;
    private javax.swing.JTextField txtTotalAciertosPrimeraEjecucionVistaConBelady;
    private javax.swing.JTextField txtTotalAciertosSegundaEjecucionVistaConBelady;
    private javax.swing.JTextField txtTotalAciertosTerceraEjecucionVistaConBelady;
    private javax.swing.JTextField txtTotalFallosPrimeraEjecuccionVistaConBelady;
    private javax.swing.JTextField txtTotalFallosSegundaEjecucionVistaConBelady;
    private javax.swing.JTextField txtTotalFallosTerceraEjecucionVistaConBelady;
    // End of variables declaration//GEN-END:variables
}

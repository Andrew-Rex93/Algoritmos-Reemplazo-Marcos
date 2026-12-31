/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import Modelo.EstructuraFIFO;
import Vista.nuevo.DialogAnomaliaBelady;
import Vista.nuevo.DialogEleccionAlgoritmo;
import Vista.nuevo.VistaEjecucionAlgoritmoSinBelady;
import Vista.nuevo.VistaEjecucionConAnomaliaBelady;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Estudiante
 */
public class Controlador {
    private VistaEjecucionConAnomaliaBelady vistaEjecucionConAnomaliaBelady;
    private VistaEjecucionAlgoritmoSinBelady vistaEjecucionAlgoritmoSinBelady;
    private DialogEleccionAlgoritmo dialogEleccion;
    private DialogAnomaliaBelady dialogBelady;

    public Controlador() {
        this.dialogEleccion = new DialogEleccionAlgoritmo(null, false);
        this.vistaEjecucionConAnomaliaBelady = new VistaEjecucionConAnomaliaBelady();
        this.vistaEjecucionAlgoritmoSinBelady = new VistaEjecucionAlgoritmoSinBelady();
        this.dialogBelady = new DialogAnomaliaBelady(null, false);
        iniciarEscuchadores();
        dialogEleccion.setLocationRelativeTo(null);//para centrarlo
        dialogEleccion.setVisible(true);
    }
    
    private void iniciarEscuchadores(){
        dialogEleccion.getBtnFIFO().addActionListener((e) -> {
            dialogEleccion.dispose();
            dialogBelady.setLocationRelativeTo(null);//para centrarlo
            dialogBelady.setVisible(true);
        });
        dialogBelady.getBtnNoAnomaliaBelady().addActionListener((e) -> {
            dialogBelady.dispose();
            vistaEjecucionAlgoritmoSinBelady.setLocationRelativeTo(null);
            vistaEjecucionAlgoritmoSinBelady.setVisible(true);
        });
        dialogBelady.getBtnSiAnomaliaBelady().addActionListener((e) -> {
            dialogBelady.dispose();
            vistaEjecucionConAnomaliaBelady.setLocationRelativeTo(null);
            vistaEjecucionConAnomaliaBelady.setVisible(true);
        });
        
        vistaEjecucionAlgoritmoSinBelady.getBtnIniciar().addActionListener((e) -> {
            try {
                int marcos = Integer.parseInt(
                        vistaEjecucionAlgoritmoSinBelady.getTxtMarcos().getText().trim());
                int[] referencias = parsearReferencias(
                        vistaEjecucionAlgoritmoSinBelady.getTxtReferencias().getText());

                if (marcos <= 0) {
                    JOptionPane.showMessageDialog(vistaEjecucionAlgoritmoSinBelady,
                            "La cantidad de marcos debe ser mayor que 0.");
                    return;
                }

            ejecutarFIFO(
                    referencias,
                    marcos,
                    vistaEjecucionAlgoritmoSinBelady.getTblAlgoritmoEjecutado(),
                    vistaEjecucionAlgoritmoSinBelady.getTxtTotalFallos(),
                    vistaEjecucionAlgoritmoSinBelady.getTxtTotalAciertos()
            );
            } 
            
            catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vistaEjecucionAlgoritmoSinBelady,
                        "Los marcos y las referencias deben ser números válidos (ej: 1,2,3,4).");
            }
        });
        
        vistaEjecucionConAnomaliaBelady.getBtnIniciar().addActionListener((e) -> {
            try {
                int m1 = Integer.parseInt(
                        vistaEjecucionConAnomaliaBelady.getTxtMarcos().getText().trim());
                int m2 = Integer.parseInt(
                        vistaEjecucionConAnomaliaBelady.getTxtMarcos1().getText().trim());
                int m3 = Integer.parseInt(
                        vistaEjecucionConAnomaliaBelady.getTxtMarcos2().getText().trim());
                int[] referencias = parsearReferencias(
                        vistaEjecucionConAnomaliaBelady.getTxtReferencias().getText());

                if (m1 <= 0 || m2 <= 0 || m3 <= 0) {
                    JOptionPane.showMessageDialog(vistaEjecucionConAnomaliaBelady,
                            "Todas las cantidades de marcos deben ser mayores que 0.");
                    return;
                }

                int f1 = ejecutarFIFO(
                        referencias, m1,
                        vistaEjecucionConAnomaliaBelady.getTblPrimerFIFOAnomalia(),
                        vistaEjecucionConAnomaliaBelady.getTxtTotalFallos(),
                        vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos()
                );
                int f2 = ejecutarFIFO(
                        referencias, m2,
                        vistaEjecucionConAnomaliaBelady.getTblSegundoFIFOAnomalia(),
                        vistaEjecucionConAnomaliaBelady.getTxtTotalFallos3(),
                        vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos3()
                );
                int f3 = ejecutarFIFO(
                        referencias, m3,
                        vistaEjecucionConAnomaliaBelady.getTblTercerFIFOAnomalia(),
                        vistaEjecucionConAnomaliaBelady.getTxtTotalFallos4(),
                        vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos4()
                );

                boolean hayBelady = (m1 < m2 && f1 < f2) || (m2 < m1 && f2 < f1)
                        || (m2 < m3 && f2 < f3) || (m3 < m2 && f3 < f2)
                        || (m1 < m3 && f1 < f3) || (m3 < m1 && f3 < f1);

                String mensaje = hayBelady
                        ? "¡Sí hubo anomalía de Belady! Al aumentar los marcos aumentaron los fallos."
                        : "No hubo anomalía de Belady con estos marcos y referencias.";
                JOptionPane.showMessageDialog(vistaEjecucionConAnomaliaBelady, mensaje);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vistaEjecucionConAnomaliaBelady,
                        "Revisa que los 3 marcos y las referencias sean números válidos (ej: 1,2,3,4).");
            }
        });
        
        vistaEjecucionAlgoritmoSinBelady.getBtnParar().addActionListener((e) -> {
            vistaEjecucionAlgoritmoSinBelady.getTxtNumReferencias().setText("");
            vistaEjecucionAlgoritmoSinBelady.getTxtMarcos().setText("");
            vistaEjecucionAlgoritmoSinBelady.getTxtReferencias().setText("");
            vistaEjecucionAlgoritmoSinBelady.getTxtTotalFallos().setText("");
            vistaEjecucionAlgoritmoSinBelady.getTxtTotalAciertos().setText("");
            vistaEjecucionAlgoritmoSinBelady.getTblAlgoritmoEjecutado().setModel(new DefaultTableModel());

            vistaEjecucionAlgoritmoSinBelady.dispose();
            dialogEleccion.setLocationRelativeTo(null);
            dialogEleccion.setVisible(true);
        });

        vistaEjecucionConAnomaliaBelady.getBtnParar().addActionListener((e) -> {
            vistaEjecucionConAnomaliaBelady.getTxtNumReferencias().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtReferencias().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtMarcos().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtMarcos1().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtMarcos2().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtTotalFallos().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtTotalFallos3().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos3().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtTotalFallos4().setText("");
            vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos4().setText("");

            vistaEjecucionConAnomaliaBelady.getTblPrimerFIFOAnomalia().setModel(new DefaultTableModel());
            vistaEjecucionConAnomaliaBelady.getTblSegundoFIFOAnomalia().setModel(new DefaultTableModel());
            vistaEjecucionConAnomaliaBelady.getTblTercerFIFOAnomalia().setModel(new DefaultTableModel());

            vistaEjecucionConAnomaliaBelady.dispose();
            dialogEleccion.setLocationRelativeTo(null);
            dialogEleccion.setVisible(true);
        });
        
        
        configurarCamposSoloLectura();
    }
    
    private void configurarCamposSoloLectura() {
        vistaEjecucionAlgoritmoSinBelady.getTxtTotalFallos().setEditable(false);
        vistaEjecucionAlgoritmoSinBelady.getTxtTotalAciertos().setEditable(false);

        vistaEjecucionConAnomaliaBelady.getTxtTotalFallos().setEditable(false);
        vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos().setEditable(false);
        vistaEjecucionConAnomaliaBelady.getTxtTotalFallos3().setEditable(false);
        vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos3().setEditable(false);
        vistaEjecucionConAnomaliaBelady.getTxtTotalFallos4().setEditable(false);
        vistaEjecucionConAnomaliaBelady.getTxtTotalAciertos4().setEditable(false);
    }
    
    private int[] parsearReferencias(String texto) {
        String[] partes = texto.trim().split("[,\\s]+");
        int[] referencias = new int[partes.length];
        for (int i = 0; i < partes.length; i++) {
            referencias[i] = Integer.parseInt(partes[i]);
        }
    return referencias;
    }
    
    
    
    private int ejecutarFIFO(int[] referencias, int cantidadMarcos, 
            JTable tabla, JTextField txtFallos, JTextField txtAciertos) {
        
        EstructuraFIFO fifo = new EstructuraFIFO(cantidadMarcos);
        int fallos = 0;
        int aciertos = 0;

        // Columnas: una por cada referencia
        String[] columnas = new String[referencias.length];
        for (int i = 0; i < referencias.length; i++) {
            columnas[i] = String.valueOf(referencias[i]);
        }

        // Filas: una por cada marco + una fila final para mostrar F o A
        DefaultTableModel modelo = new DefaultTableModel(columnas, cantidadMarcos + 1);

        for (int col = 0; col < referencias.length; col++) {
            boolean esFallo = fifo.insertarPagina(referencias[col]);
            if (esFallo) {
                fallos++;
                modelo.setValueAt("F", cantidadMarcos, col);
            } else {
                aciertos++;
                modelo.setValueAt("A", cantidadMarcos, col);
            }

            ArrayList<Integer> estadoMarcos = fifo.obtenerMarcos();
            for (int fila = 0; fila < estadoMarcos.size(); fila++) {
                modelo.setValueAt(estadoMarcos.get(fila), fila, col);
            }
        }

        tabla.setModel(modelo);
        txtFallos.setText(String.valueOf(fallos));
        txtAciertos.setText(String.valueOf(aciertos));
        return fallos;
    }
}

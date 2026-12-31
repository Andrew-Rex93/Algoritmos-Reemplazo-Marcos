/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Vista.nuevo.DialogAnomaliaBelady;
import Vista.nuevo.DialogEleccionAlgoritmo;
import Vista.nuevo.VistaEjecucionAlgotimoSinBelady;
import Vista.nuevo.VistaEjecucionConAnomaliaBelady;




/**
 *
 * @author Estudiante
 */
public class Controlador {
    private VistaEjecucionConAnomaliaBelady vistaEjecucionConAnomaliaBelady;
    private VistaEjecucionAlgotimoSinBelady vistaEjecucionAlgoritmoSinBelady;
    private DialogEleccionAlgoritmo dialogEleccion;
    private DialogAnomaliaBelady dialogBelady;

    public Controlador() {
        this.vistaEjecucionConAnomaliaBelady = new VistaEjecucionConAnomaliaBelady();
        this.vistaEjecucionAlgoritmoSinBelady = new VistaEjecucionAlgotimoSinBelady();
        this.dialogEleccion = new DialogEleccionAlgoritmo(null, false);
        this.dialogBelady = new DialogAnomaliaBelady(null, false);
        iniciarEscuchadores();
        dialogEleccion.setLocationRelativeTo(null);//para centrarlo
        dialogBelady.setLocationRelativeTo(null);//para centrarlo
        dialogEleccion.setVisible(true);
    }
    
    private void iniciarEscuchadores(){
        dialogEleccion.getBtnFIFO().addActionListener((e) -> {
            dialogEleccion.dispose();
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
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

import vistas.Nuevo.VistaEjecucionAlgotimoSinBelady;
import vistas.Nuevo.VistaEjecucionConAnomaliaBelady;


/**
 *
 * @author Estudiante
 */
public class Controlador {
    private VistaEjecucionConAnomaliaBelady vistaConAnomaliaBelady;
    private VistaEjecucionAlgotimoSinBelady vistaEjecucionAlgoritmoSinBelady;

    public Controlador() {
        this.vistaConAnomaliaBelady = new VistaEjecucionConAnomaliaBelady();
        this.vistaEjecucionAlgoritmoSinBelady = new VistaEjecucionAlgotimoSinBelady();
        
        iniciarEscuchadores();
    }
    
    private void iniciarEscuchadores(){
        
    }
    
    private void escuchadorEleccionAloritmo(){
        
    }
    
    
    
    
    
}

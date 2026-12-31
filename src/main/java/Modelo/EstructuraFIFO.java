/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Estudiante
 */
public class EstructuraFIFO implements EstructuraDeAdministracion{
    
    private Queue<Integer> referenciasFIFO;
    private int cantidadMarcos;
    
    public EstructuraFIFO(int cantidadMarcos) {
        this.cantidadMarcos = cantidadMarcos;
        this.referenciasFIFO = new LinkedList<>();
    }

    @Override
    public boolean insertarPagina(int numPagina) {
        if(referenciasFIFO.contains(numPagina)){
            return false;
        }
        if (referenciasFIFO.size() >= cantidadMarcos) {
            referenciasFIFO.poll();
        }
        referenciasFIFO.add(numPagina);
        return true;
    }
    
    public ArrayList<Integer> obtenerMarcos(){
        return new ArrayList<>(referenciasFIFO);
    }
}

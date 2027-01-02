/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author User
 */
public class EstructuraFIFO implements EstructuraDeAdministracion {
    private final Queue<Integer> referenciasFIFO = new LinkedList<>();
    private final ArrayList<Integer> marcos = new ArrayList<>();
    private final int cantidadMarcos;

    private int cantidadFallos;
    private int cantidadAciertos;

    public EstructuraFIFO(int cantidadMarcos) {
        this.cantidadMarcos = cantidadMarcos;
    }

    @Override
    public boolean insertarPagina(int numPagina) {
        if (referenciasFIFO.contains(numPagina)) {
            cantidadAciertos++;
            return false;
        }

        if (referenciasFIFO.size() >= cantidadMarcos) {
            int victima = referenciasFIFO.poll();
            marcos.set(marcos.indexOf(victima), numPagina);
        } else {
            marcos.add(numPagina);
        }

        referenciasFIFO.add(numPagina);
        cantidadFallos++;
        return true;
    }

    @Override
    public ArrayList<Integer> getMarcos() {
        return new ArrayList<>(marcos);
    }

    @Override
    public int getTotalAciertos() {
        return cantidadAciertos;
    }

    @Override
    public int getTotalFallos() {
        return cantidadFallos;
    }
}

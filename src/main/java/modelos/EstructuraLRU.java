/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;

/**
 *
 * @author User
 */
public class EstructuraLRU implements EstructuraDeAdministracion{
    private final LinkedHashMap<Integer, Integer> listaLRU;
    private final int[] marcos;
    private final int cantidadMarcos;
    
    private int cantidadFallos;
    private int cantidadAciertos;

    public EstructuraLRU(int cantidadMarcos) {
        this.listaLRU = new LinkedHashMap<>(cantidadMarcos, 0.75f, true);
        this.marcos = new int[cantidadMarcos];
        this.cantidadMarcos = cantidadMarcos;
        Arrays.fill(marcos, -1);
    }

    @Override
    public boolean insertarPagina(int numPagina) {
        
        if (listaLRU.get(numPagina) != null) {
            cantidadAciertos++;
            return false;
        }
        
        int marco = listaLRU.size(); 
        
        if (listaLRU.size() >= cantidadMarcos){
            int victima = listaLRU.keySet().iterator().next();
            marco = listaLRU.remove(victima);
        }
        
        listaLRU.put(numPagina, marco);
        marcos[marco] = numPagina;
        cantidadFallos++;
        return true;
    }

    @Override
    public ArrayList<Integer> getMarcos() {
        ArrayList<Integer> resultado = new ArrayList<>(marcos.length);
        for (int marco : marcos) {
            resultado.add(marco);
        }
        return resultado;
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

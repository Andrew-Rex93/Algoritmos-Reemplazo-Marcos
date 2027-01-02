/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelos;

import java.util.ArrayList;

/**
 *
 * @author User
 */
public interface EstructuraDeAdministracion {
    boolean insertarPagina(int numPagina);
    ArrayList<Integer> getMarcos();
    int getTotalAciertos();
    int getTotalFallos();
}

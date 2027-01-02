/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import vistas.DialogSINoAnomalia;
import vistas.VistaAlgoritmoFifoConBelady;
import vistas.VistaAlgoritmosSinBelady;
import vistas.VistaSelecciónDatos;
import modelos.EstructuraDeAdministracion;
import modelos.EstructuraFIFO;
import modelos.EstructuraLRU;
import modelos.EstructuraOPT;

/**
 *
 * @author User
 */
public class Controlador {

    private DialogSINoAnomalia ventanaSiNoAnomalia;
    private VistaAlgoritmoFifoConBelady ventanaFifoConBelady;
    private VistaAlgoritmosSinBelady ventanaAlgoritmoSinBelady;
    private VistaSelecciónDatos ventanaIngresoDeDatos;

    private int numMarcos;
    private int numReferencias;
    private String algoritmoSeleccionado;
    private boolean anomaliaBelady;
    private String referenciasString;
    private EstructuraDeAdministracion algoritmo;
    private ArrayList<Integer> referencias;

    public Controlador() {

        this.ventanaAlgoritmoSinBelady = new VistaAlgoritmosSinBelady();
        this.ventanaFifoConBelady = new VistaAlgoritmoFifoConBelady();
        this.ventanaIngresoDeDatos = new VistaSelecciónDatos();
        this.ventanaSiNoAnomalia = new DialogSINoAnomalia(ventanaIngresoDeDatos, anomaliaBelady);
        this.referencias = new ArrayList<>();

        iniciarEscuchadoresDeLasVentanas();
    }

    public void iniciarPrograma() {
        ventanaIngresoDeDatos.setVisible(true);
        ventanaIngresoDeDatos.setLocationRelativeTo(null);
    }

    private void ejecucionAlgoritmosSinBelady() {

        for (int pagina : referencias) {
            boolean huboFallo = algoritmo.insertarPagina(pagina);
            if (huboFallo) {
                ArrayList<Integer> nuevosMarcos = algoritmo.getMarcos();
                String titulo = "Fallo: " + algoritmo.getTotalFallos();
                ventanaAlgoritmoSinBelady.agregarFallo(titulo, nuevosMarcos, numMarcos, nuevosMarcos.indexOf(pagina));
            }
        }

        String numReferenciasString = String.valueOf(referencias.size());
        String numMarcosString = String.valueOf(numMarcos);
        String totalFallos = String.valueOf(algoritmo.getTotalFallos());
        String totalAciertos = String.valueOf(algoritmo.getTotalAciertos());

        ventanaAlgoritmoSinBelady.cargarDatos(numMarcosString, numReferenciasString, referenciasString, totalFallos, totalAciertos);

    }

    private void ejecucionAlgoritmoFifoConBelady() {

        String numReferenciasTexto = String.valueOf(numReferencias);
        ventanaFifoConBelady.cargarDatosGenerales(numReferenciasTexto, referenciasString);

        int[] totales = new int[3];
        boolean[][] fallos = new boolean[3][referencias.size()];

        for (int numEjecucion = 0; numEjecucion < 3; numEjecucion++) {
            int marcosEjecucion = numMarcos + numEjecucion;
            EstructuraDeAdministracion fifo = new EstructuraFIFO(marcosEjecucion);

            for (int i = 0; i < referencias.size(); i++) {
                int pagina = referencias.get(i);
                if (fifo.insertarPagina(pagina)) {
                    fallos[numEjecucion][i] = true;
                    ArrayList<Integer> marcos = fifo.getMarcos();
                    ventanaFifoConBelady.agregarFallo(numEjecucion, "Fallo: " + fifo.getTotalFallos(),
                            marcos, marcosEjecucion, marcos.indexOf(pagina));
                }
            }
            totales[numEjecucion] = fifo.getTotalFallos();

            String textoMarcos = String.valueOf(marcosEjecucion);
            String textoFallos = String.valueOf(fifo.getTotalFallos());
            String textoAciertos = String.valueOf(fifo.getTotalAciertos());

            switch (numEjecucion) {
                case 0 ->
                    ventanaFifoConBelady.cargarDatosPrimeraEjecucion(textoMarcos, textoFallos, textoAciertos);
                case 1 ->
                    ventanaFifoConBelady.cargarDatosSegundaEjecucion(textoMarcos, textoFallos, textoAciertos);
                default ->
                    ventanaFifoConBelady.cargarDatosTerceraEjecucion(textoMarcos, textoFallos, textoAciertos);
            }
        }
        ventanaFifoConBelady.mostrarAnalisisDeBelady(generarAnalisis(totales, fallos));
    }

    private String generarAnalisis(int[] totales, boolean[][] fallos) {
        StringBuilder texto = new StringBuilder();

        for (int c = 1; c < totales.length; c++) {
            if (totales[c] <= totales[c - 1]) {
                continue; // aquí no hubo anomalía
            }
            int menos = numMarcos + c - 1;
            int mas = numMarcos + c;

            texto.append("SÍ ocurre la anomalía de Belady: al pasar de " + menos + " a " + mas
                    + " marcos, los fallos suben de " + totales[c - 1] + " a " + totales[c] + ".\n");
            texto.append("Referencias que no fallaban con " + menos + " marcos y fallan con " + mas + ":\n");

            for (int i = 0; i < referencias.size(); i++) {
                if (fallos[c][i] && !fallos[c - 1][i]) {
                    texto.append("  - Referencia " + (i + 1) + " (página " + referencias.get(i) + ")\n");
                }
            }
        }

        if (texto.length() == 0) {
            return "NO se presentó la anomalía de Belady con estas referencias:\n"
                    + "al aumentar los marcos, los fallos no subieron.";
        }

        texto.append("Causa: FIFO reemplaza la página más antigua sin considerar su uso.");
        return texto.toString();
    }

    private EstructuraDeAdministracion crearEstructura(int numMarcos) {
        switch (algoritmoSeleccionado) {
            case "LRU":
                return new EstructuraLRU(numMarcos);
            case "OPT":
                return new EstructuraOPT(numMarcos, new ArrayList<>(referencias));
            default:
                return new EstructuraFIFO(numMarcos);
        }
    }

    private void limpiarDatosCompletos() {
        numMarcos = 0;
        algoritmoSeleccionado = null;
        anomaliaBelady = false;
        algoritmo = null;
        referencias.clear();

        ventanaIngresoDeDatos.limpiarDatos();
        ventanaAlgoritmoSinBelady.limpiarDatos();
        ventanaFifoConBelady.limpiarDatos();
    }

    private void cerrarTodasLasVentanas() {
        ventanaIngresoDeDatos.setVisible(false);
        ventanaAlgoritmoSinBelady.setVisible(false);
        ventanaFifoConBelady.setVisible(false);
        ventanaSiNoAnomalia.setVisible(false);
    }

    private boolean validarCamposIngresados() {

        String marcosIngresados = ventanaIngresoDeDatos.getTxtNumeroDeMarcosIngresados().getText().trim();
        String referenciasIngresadas = ventanaIngresoDeDatos.getTxtReferenciasIngresadas().getText().trim();

        if (marcosIngresados.isBlank()) {
            ventanaIngresoDeDatos.mostrarMensaje("Campo de numero de marco vacío, ingrese el dato.");
            return false;
        }
        if (referenciasIngresadas.isBlank()) {
            ventanaIngresoDeDatos.mostrarMensaje("Campo de referencias vacío, ingrese los datos.");
            return false;
        }

        int numeroDeMarcos;
        try {
            numeroDeMarcos = Integer.parseInt(marcosIngresados);
        } catch (NumberFormatException e) {
            ventanaIngresoDeDatos.mostrarMensaje("El número de marcos debe ser un entero.");
            return false;
        }

        if (numeroDeMarcos <= 0) {
            ventanaIngresoDeDatos.mostrarMensaje("El numero de ,marcos debe ser mayor a 0.");
            return false;
        }

        if (algoritmoSeleccionado == null) {
            ventanaIngresoDeDatos.mostrarMensaje("Seleccione un algoritmo para ejecutar.");
            return false;
        }
        referencias.clear();
        for (int i = 0; i < referenciasIngresadas.length(); i++) {
            char c = referenciasIngresadas.charAt(i);

            if (c == '-') {
                ventanaIngresoDeDatos.mostrarMensaje("Las referencias no pueden ser negativas.");
                return false;
            }
            if (!Character.isDigit(c)) {
                ventanaIngresoDeDatos.mostrarMensaje("Las referencias solo deben contener números.");
                return false;
            }

            referencias.add(Character.getNumericValue(c));
        }
        numMarcos = numeroDeMarcos;
        numReferencias = referencias.size();
        referenciasString = referenciasIngresadas;
        return true;
    }

    private void iniciarEscuchadoresDeLasVentanas() {

        ventanaIngresoDeDatos.getBtnEjecutar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!validarCamposIngresados()) {
                    return;
                }
                ventanaIngresoDeDatos.setVisible(false);
                algoritmo = crearEstructura(numMarcos);
                if (anomaliaBelady == false) {
                    ventanaAlgoritmoSinBelady.setVisible(true);
                    ventanaAlgoritmoSinBelady.setLocationRelativeTo(null);
                    ejecucionAlgoritmosSinBelady();
                } else {
                    ventanaFifoConBelady.setVisible(true);
                    ventanaFifoConBelady.setLocationRelativeTo(null);
                    ejecucionAlgoritmoFifoConBelady();
                }
            }
        });

        ventanaSiNoAnomalia.getBtnNoAnomaliaBelady().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                anomaliaBelady = false;
                ventanaSiNoAnomalia.setVisible(false);
            }
        });
        ventanaSiNoAnomalia.getBtnSiAnomaliaBelady().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                anomaliaBelady = true;
                ventanaSiNoAnomalia.setVisible(false);
            }
        });

        ventanaFifoConBelady.getBtnIngresarNuevosDatosVistaFifoConBelady().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatosCompletos();
                cerrarTodasLasVentanas();
                ventanaIngresoDeDatos.setVisible(true);
            }
        });

        ventanaAlgoritmoSinBelady.getBtnIngresarNuevosDatos().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarDatosCompletos();
                cerrarTodasLasVentanas();
                ventanaIngresoDeDatos.setVisible(true);
            }
        });

        ventanaIngresoDeDatos.getRdBtnFIFO().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                algoritmoSeleccionado = "FIFO";
                anomaliaBelady = false;
                ventanaSiNoAnomalia.setVisible(true);
                ventanaSiNoAnomalia.setLocationRelativeTo(ventanaIngresoDeDatos);
            }
        });

        ventanaIngresoDeDatos.getRdBtnLRU().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                anomaliaBelady = false;
                algoritmoSeleccionado = "LRU";
            }
        });

        ventanaIngresoDeDatos.getRdBtnOPT().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                anomaliaBelady = false;
                algoritmoSeleccionado = "OPT";
            }
        });
    }
}

package ui;

import data.GestorEntidades;
import model.Registrable;
import model.entidades.Cliente;
import model.entidades.ColaboradorExterno;
import model.entidades.Direccion;
import model.entidades.GuiaTuristico;
import model.entidades.Vehiculo;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;

public class Ventana extends JFrame {

    private final GestorEntidades gestor = new GestorEntidades();
    private final JTextArea areaEntidades = new JTextArea();

    public Ventana() {
        setTitle("Llanquihue Tour - Gestión de entidades");
        setSize(1050, 680);
        setMinimumSize(new Dimension(850, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JLabel titulo = new JLabel(
                "Sistema de registro de entidades",
                SwingConstants.CENTER
        );
        add(titulo, BorderLayout.NORTH);

        areaEntidades.setEditable(false);
        areaEntidades.setLineWrap(true);
        areaEntidades.setWrapStyleWord(true);
        areaEntidades.setText(
                "Bienvenido al sistema :D"
        );

        JScrollPane desplazamiento = new JScrollPane(areaEntidades);
        desplazamiento.setBorder(
                BorderFactory.createTitledBorder("Resumen de entidades")
        );
        add(desplazamiento, BorderLayout.CENTER);

        JButton botonPersona = new JButton("Agregar persona");
        JButton botonRecurso = new JButton("Agregar recurso");
        JButton botonLista = new JButton("Ver lista completa");
        JButton botonLimpiar = new JButton("Limpiar el cuadro");

        botonPersona.addActionListener(e -> agregarPersona());
        botonRecurso.addActionListener(e -> agregarRecurso());
        botonLista.addActionListener(e -> mostrarListaCompleta());
        botonLimpiar.addActionListener(e -> areaEntidades.setText(""));

        JPanel botones = new JPanel(new GridLayout(4, 1, 8, 8));
        botones.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        botones.setPreferredSize(new Dimension(230, 0));
        botones.add(botonPersona);
        botones.add(botonRecurso);
        botones.add(botonLista);
        botones.add(botonLimpiar);

        add(botones, BorderLayout.WEST);
    }

    public void iniciar() {
        setVisible(true);
    }

    private void agregarPersona() {
        String tipo = seleccionarTipo(
                "¿Qué tipo de persona deseas agregar?",
                "Cliente",
                "Guía turístico");

        if (tipo == null) {
            return;}

        String nombre = pedirDato("Nombre:");
        if (nombre == null) return;

        String rut = pedirDato("RUT:");
        if (rut == null) return;

        String calle = pedirDato("Calle:");
        if (calle == null) return;

        String numero = pedirDato("Número:");
        if (numero == null) return;

        String comuna = pedirDato("Comuna:");
        if (comuna == null) return;

        try {
            Direccion direccion = new Direccion(calle, numero, comuna);
            Registrable persona;

            if (tipo.equals("Cliente")) {
                String telefono = pedirDato("Teléfono:");
                if (telefono == null) return;

                persona = new Cliente(nombre, rut, direccion, telefono);
            } else {
                String especialidad = pedirDato("Especialidad del guía:");
                if (especialidad == null) return;

                persona = new GuiaTuristico(nombre, rut, direccion, especialidad);
            }

            registrarYMostrar(persona);

        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    private void agregarRecurso() {
        String tipo = seleccionarTipo(
                "¿Qué tipo de recurso deseas agregar?",
                "Vehículo",
                "Colaborador externo"
        );

        if (tipo == null) {
            return;
        }

        String nombre = pedirDato("Nombre:");
        if (nombre == null) return;

        String tipoRecurso = pedirDato("Tipo de recurso:");
        if (tipoRecurso == null) return;

        try {
            Registrable recurso;

            if (tipo.equals("Vehículo")) {
                String patente = pedirDato("Patente:");
                if (patente == null) return;

                String capacidadTexto = pedirDato("Capacidad de pasajeros:");
                if (capacidadTexto == null) return;

                int capacidad = Integer.parseInt(capacidadTexto);

                recurso = new Vehiculo(
                        nombre,
                        tipoRecurso,
                        patente,
                        capacidad
                );
            } else {
                String rut = pedirDato("RUT del colaborador:");
                if (rut == null) return;

                String servicio = pedirDato("Servicio que ofrece:");
                if (servicio == null) return;

                recurso = new ColaboradorExterno(
                        nombre,
                        tipoRecurso,
                        rut,
                        servicio
                );
            }
            registrarYMostrar(recurso);

        } catch (NumberFormatException e) {
            mostrarError("La capacidad debe ser un número entero.");
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
        }
    }

    private void mostrarListaCompleta() {
        areaEntidades.setText(gestor.generarResumenes());
        areaEntidades.setCaretPosition(0);
    }

    private void registrarYMostrar(Registrable entidad) {
        gestor.agregarEntidad(entidad);
        areaEntidades.setText(
                "Entidad ingresada:\n\n" + entidad.mostrarResumen()
        );
        areaEntidades.setCaretPosition(0);
    }

    private String seleccionarTipo(String mensaje, String... opciones) {
        Object seleccion = JOptionPane.showInputDialog(
                this,
                mensaje,
                "Seleccionar tipo",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        return seleccion == null ? null : seleccion.toString();
    }

    private String pedirDato(String mensaje) {
        return JOptionPane.showInputDialog(this, mensaje);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "No se pudo registrar",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
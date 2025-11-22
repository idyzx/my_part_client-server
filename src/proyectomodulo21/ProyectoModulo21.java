package proyectomodulo21;

import javax.swing.JOptionPane;

public class ProyectoModulo21 {

    public static void main(String[] args) {
        Rutina r = new Rutina();
        int opcion = -1;
        while (opcion != 0) {
            String menu = "SISTEMA COMPLETO \n"
                    + "=== USUARIOS ===\n"
                    + "1) Agregar usuarios\n"
                    + "2) Consultar usuarios\n"
                    + "3) Editar usuario\n"
                    + "4) Inactivar usuario\n"
                    + "=== DEPORTISTAS ===\n"
                    + "5) Agregar deportista\n"
                    + "6) Consultar deportistas\n"
                    + "7) Editar deportista\n"
                    + "8) Inactivar deportista\n"
                    + "=== PADRES DE FAMILIA ===\n"
                    + "9) Agregar padre/madre\n"
                    + "10) Consultar padres\n"
                    + "11) Editar padre/madre\n"
                    + "12) Inactivar padre/madre\n"
                    + "=== DEPORTES ===\n"
                    + "13) Agregar deporte\n"
                    + "14) Consultar deportes\n"
                    + "15) Editar deporte\n"
                    + "16) Inactivar deporte\n"
                    + "=== RUTINAS DEPORTIVAS ===\n"
                    + "17) Agregar rutina deportiva\n"
                    + "18) Consultar rutinas deportivas\n"
                    + "19) Editar rutina deportiva\n"
                    + "20) Inactivar rutina deportiva\n"
                    + "0) Salir\n"
                    + "Digite una opción:";
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (Exception ex) {
                opcion = -1;
            }
            switch (opcion) {
                // USUARIOS
                case 1:
                    r.agregarUsuario();
                    break;
                case 2:
                    r.consultarUsuario();
                    break;
                case 3:
                    r.editarUsuario();
                    break;
                case 4:
                    r.inactivarUsuario();
                    break;

                // DEPORTISTAS
                case 5:
                    r.agregarDeportista();
                    break;
                case 6:
                    r.consultarDeportistas();
                    break;
                case 7:
                    r.editarDeportista();
                    break;
                case 8:
                    r.inactivarDeportista();
                    break;

                // PADRES
                case 9:
                    r.agregarPadre();
                    break;
                case 10:
                    r.consultarPadres();
                    break;
                case 11:
                    r.editarPadre();
                    break;
                case 12:
                    r.inactivarPadre();
                    break;

                // DEPORTES
                case 13:
                    r.agregarDeporte();
                    break;
                case 14:
                    r.consultarDeportes();
                    break;
                case 15:
                    r.editarDeporte();
                    break;
                case 16:
                    r.inactivarDeporte();
                    break;

                // RUTINAS DEPORTIVAS
                case 17:
                    r.agregarRutinaDeporte();
                    break;
                case 18:
                    r.consultarRutinasDeporte();
                    break;
                case 19:
                    r.editarRutinaDeporte();
                    break;
                case 20:
                    r.inactivarRutinaDeporte();
                    break;

                case 0:
                    JOptionPane.showMessageDialog(null, "Saliendo del sistema......");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }
}
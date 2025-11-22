package proyectomodulo21;

import java.util.ArrayList;
import java.util.LinkedList;
import javax.swing.JOptionPane;

public class Rutina {

    // Listas modulo 1
    ArrayList<Usuario> usuarios = new ArrayList<>();

    // Nuevas listas para los catálogos de modulo2 
    LinkedList<Deportista> deportistas = new LinkedList<>();
    LinkedList<PadreFamilia> padres = new LinkedList<>();
    LinkedList<Deporte> deportes = new LinkedList<>();
    LinkedList<RutinaDeporte> rutinasDeporte = new LinkedList<>();

    // ===================== USUARIOS =====================

    public void agregarUsuario() {
        int n = 0;
        try {
            n = Integer.parseInt(JOptionPane.showInputDialog("Cuantos usuarios desea agregar?."));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Entrada invalida: " + ex);
            return;
        }
        for (int i = 0; i < n; i++) {
            Usuario u = new Usuario();
            u.setNombre(JOptionPane.showInputDialog("Nombre del usuario #" + (i + 1) + ":"));
            u.setApellidos(JOptionPane.showInputDialog("Apellidos del usuario #" + (i + 1) + ":"));

            String nick = JOptionPane.showInputDialog("Nick del usuario #" + (i + 1) + ":");
            if (existeNickname(nick)) {
                JOptionPane.showMessageDialog(null, "El nickname " + nick + " ya existe. No se puede agregar este usuario.");
                i = i - 1;
                continue;
            }
            u.setNickname(nick);
            u.setPassword(JOptionPane.showInputDialog("Password del usuario #" + (i + 1) + ":"));
            int respuesta = JOptionPane.showConfirmDialog(null, "El usuario estará ACTIVO?", "Estado", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            u.setActivo(respuesta == JOptionPane.YES_OPTION);
            usuarios.add(u);
        }
        JOptionPane.showMessageDialog(null, "Se intento agregar " + n + " usuario(s). " + "Total actuales: " + usuarios.size());
    }

    public void consultarUsuario() {
        if (usuarios.size() == 0) {
            JOptionPane.showMessageDialog(null, "No hay usuarios registrados");
            return;
        }
        String s = "";
        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            String estado;
            if (u.isActivo() == true) {
                estado = "Activo";
            } else {
                estado = "Inactivo";
            }
            s = s
                    + i + ") "
                    + "Nombre: " + u.getNombre() + " "
                    + u.getApellidos() + "\n"
                    + "    Nickname:    " + u.getNickname() + "\n"
                    + "    Password:    " + u.getPassword() + "\n"
                    + "    Estado:    " + estado + "\n\n";
        }
        JOptionPane.showMessageDialog(null, "Usuarios registrados:\n" + s);
    }

    private boolean existeNickname(String nick) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getNickname().equalsIgnoreCase(nick)) {
                return true;
            }
        }
        return false;
    }

    public void editarUsuario() {
        if (usuarios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay usuarios registrados.");
            return;
        }
        String nickBus = JOptionPane.showInputDialog("Digite el nickname del usuario a editar:");
        boolean encontrado = false;

        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            if (u.getNickname().equalsIgnoreCase(nickBus)) {
                String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", u.getNombre());
                String nuevosApellidos = JOptionPane.showInputDialog("Nuevos apellidos:", u.getApellidos());
                String nuevoPassword = JOptionPane.showInputDialog("Nuevo password:", u.getPassword());

                u.setNombre(nuevoNombre);
                u.setApellidos(nuevosApellidos);
                u.setPassword(nuevoPassword);

                JOptionPane.showMessageDialog(null, "Usuario editado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un usuario con ese nickname.");
        }
    }

    public void inactivarUsuario() {
        if (usuarios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay usuarios registrados.");
            return;
        }
        String nickBus = JOptionPane.showInputDialog("Digite el nickname del usuario a inactivar:");
        boolean encontrado = false;

        for (int i = 0; i < usuarios.size(); i++) {
            Usuario u = usuarios.get(i);
            if (u.getNickname().equalsIgnoreCase(nickBus)) {
                u.setActivo(false);
                JOptionPane.showMessageDialog(null, "Usuario inactivado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un usuario con ese nickname.");
        }
    }

    // ===================== DEPORTISTAS =====================

    public void agregarDeportista() {
        Deportista d = new Deportista();
        d.setIdentificacion(JOptionPane.showInputDialog("Identificación del deportista:"));
        d.setNombre(JOptionPane.showInputDialog("Nombre del deportista:"));
        d.setApellidos(JOptionPane.showInputDialog("Apellidos del deportista:"));
        d.setCiudad(JOptionPane.showInputDialog("Ciudad:"));
        d.setDireccion(JOptionPane.showInputDialog("Dirección:"));
        d.setTelefono(JOptionPane.showInputDialog("Teléfono:"));
        d.setCorreo(JOptionPane.showInputDialog("Correo electrónico:"));
        d.setActivo(true);
        deportistas.add(d);
        JOptionPane.showMessageDialog(null, "Deportista agregado exitosamente");
    }

    public void consultarDeportistas() {
        if (deportistas.size() == 0) {
            JOptionPane.showMessageDialog(null, "No hay deportistas registrados");
            return;
        }
        String s = "";
        for (int i = 0; i < deportistas.size(); i++) {
            Deportista d = deportistas.get(i);
            String estado;
            if (d.isActivo() == true) {
                estado = "Activo";
            } else {
                estado = "Inactivo";
            }
            s = s + (i + 1) + ") " + d.getNombre() + " " + d.getApellidos()
                    + " - ID: " + d.getIdentificacion()
                    + " - " + estado + "\n";
        }
        JOptionPane.showMessageDialog(null, "Deportistas registrados:\n" + s);
    }

    public void editarDeportista() {
        if (deportistas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay deportistas registrados.");
            return;
        }
        String idBus = JOptionPane.showInputDialog("Digite la identificación del deportista a editar:");
        boolean encontrado = false;

        for (int i = 0; i < deportistas.size(); i++) {
            Deportista d = deportistas.get(i);
            if (d.getIdentificacion().equalsIgnoreCase(idBus)) {
                String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", d.getNombre());
                String nuevosApellidos = JOptionPane.showInputDialog("Nuevos apellidos:", d.getApellidos());
                String nuevaCiudad = JOptionPane.showInputDialog("Nueva ciudad:", d.getCiudad());
                String nuevaDireccion = JOptionPane.showInputDialog("Nueva dirección:", d.getDireccion());
                String nuevoTelefono = JOptionPane.showInputDialog("Nuevo teléfono:", d.getTelefono());
                String nuevoCorreo = JOptionPane.showInputDialog("Nuevo correo:", d.getCorreo());

                d.setNombre(nuevoNombre);
                d.setApellidos(nuevosApellidos);
                d.setCiudad(nuevaCiudad);
                d.setDireccion(nuevaDireccion);
                d.setTelefono(nuevoTelefono);
                d.setCorreo(nuevoCorreo);

                JOptionPane.showMessageDialog(null, "Deportista editado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un deportista con esa identificación.");
        }
    }

    public void inactivarDeportista() {
        if (deportistas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay deportistas registrados.");
            return;
        }
        String idBus = JOptionPane.showInputDialog("Digite la identificación del deportista a inactivar:");
        boolean encontrado = false;

        for (int i = 0; i < deportistas.size(); i++) {
            Deportista d = deportistas.get(i);
            if (d.getIdentificacion().equalsIgnoreCase(idBus)) {
                d.setActivo(false);
                JOptionPane.showMessageDialog(null, "Deportista inactivado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un deportista con esa identificación.");
        }
    }

    // ===================== PADRES DE FAMILIA =====================

    public void agregarPadre() {
        PadreFamilia p = new PadreFamilia();
        p.setIdentificacion(JOptionPane.showInputDialog("Identificación del padre/madre:"));
        p.setNombre(JOptionPane.showInputDialog("Nombre del padre/madre:"));
        p.setApellidos(JOptionPane.showInputDialog("Apellidos del padre/madre:"));
        p.setNombreNinoACargo(JOptionPane.showInputDialog("Nombre completo del niño a cargo:"));
        p.setCiudad(JOptionPane.showInputDialog("Ciudad:"));
        p.setDireccion(JOptionPane.showInputDialog("Dirección:"));
        p.setTelefono(JOptionPane.showInputDialog("Teléfono:"));
        p.setCorreo(JOptionPane.showInputDialog("Correo electrónico:"));
        p.setActivo(true);
        padres.add(p);
        JOptionPane.showMessageDialog(null, "Padre/Madre agregado exitosamente");
    }

    public void consultarPadres() {
        if (padres.size() == 0) {
            JOptionPane.showMessageDialog(null, "No hay padres/madres registrados");
            return;
        }
        String s = "";
        for (int i = 0; i < padres.size(); i++) {
            PadreFamilia p = padres.get(i);
            String estado;
            if (p.isActivo() == true) {
                estado = "Activo";
            } else {
                estado = "Inactivo";
            }
            s = s + (i + 1) + ") " + p.getNombre() + " " + p.getApellidos()
                    + " - Niño a cargo: " + p.getNombreNinoACargo()
                    + " - " + estado + "\n";
        }
        JOptionPane.showMessageDialog(null, "Padres/Madres registrados:\n" + s);
    }

    public void editarPadre() {
        if (padres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay padres/madres registrados.");
            return;
        }
        String idBus = JOptionPane.showInputDialog("Digite la identificación del padre/madre a editar:");
        boolean encontrado = false;

        for (int i = 0; i < padres.size(); i++) {
            PadreFamilia p = padres.get(i);
            if (p.getIdentificacion().equalsIgnoreCase(idBus)) {
                String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", p.getNombre());
                String nuevosApellidos = JOptionPane.showInputDialog("Nuevos apellidos:", p.getApellidos());
                String nuevoNino = JOptionPane.showInputDialog("Nuevo nombre del niño a cargo:", p.getNombreNinoACargo());
                String nuevaCiudad = JOptionPane.showInputDialog("Nueva ciudad:", p.getCiudad());
                String nuevaDireccion = JOptionPane.showInputDialog("Nueva dirección:", p.getDireccion());
                String nuevoTelefono = JOptionPane.showInputDialog("Nuevo teléfono:", p.getTelefono());
                String nuevoCorreo = JOptionPane.showInputDialog("Nuevo correo:", p.getCorreo());

                p.setNombre(nuevoNombre);
                p.setApellidos(nuevosApellidos);
                p.setNombreNinoACargo(nuevoNino);
                p.setCiudad(nuevaCiudad);
                p.setDireccion(nuevaDireccion);
                p.setTelefono(nuevoTelefono);
                p.setCorreo(nuevoCorreo);

                JOptionPane.showMessageDialog(null, "Padre/Madre editado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un padre/madre con esa identificación.");
        }
    }

    public void inactivarPadre() {
        if (padres.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay padres/madres registrados.");
            return;
        }
        String idBus = JOptionPane.showInputDialog("Digite la identificación del padre/madre a inactivar:");
        boolean encontrado = false;

        for (int i = 0; i < padres.size(); i++) {
            PadreFamilia p = padres.get(i);
            if (p.getIdentificacion().equalsIgnoreCase(idBus)) {
                p.setActivo(false);
                JOptionPane.showMessageDialog(null, "Padre/Madre inactivado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un padre/madre con esa identificación.");
        }
    }

    // ===================== DEPORTES =====================

    public void agregarDeporte() {
        Deporte d = new Deporte();
        d.setNombre(JOptionPane.showInputDialog("Nombre del deporte:"));
        d.setCaracteristicas(JOptionPane.showInputDialog("Características del deporte:"));
        d.setActivo(true);
        deportes.add(d);
        JOptionPane.showMessageDialog(null, "Deporte agregado exitosamente");
    }

    public void consultarDeportes() {
        if (deportes.size() == 0) {
            JOptionPane.showMessageDialog(null, "No hay deportes registrados");
            return;
        }
        String s = "";
        for (int i = 0; i < deportes.size(); i++) {
            Deporte d = deportes.get(i);
            String estado;
            if (d.isActivo() == true) {
                estado = "Activo";
            } else {
                estado = "Inactivo";
            }
            s = s + (i + 1) + ") " + d.getNombre()
                    + " - Características: " + d.getCaracteristicas()
                    + " - " + estado + "\n";
        }
        JOptionPane.showMessageDialog(null, "Deportes registrados:\n" + s);
    }

    public void editarDeporte() {
        if (deportes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay deportes registrados.");
            return;
        }
        String nombreBus = JOptionPane.showInputDialog("Digite el nombre del deporte a editar:");
        boolean encontrado = false;

        for (int i = 0; i < deportes.size(); i++) {
            Deporte d = deportes.get(i);
            if (d.getNombre().equalsIgnoreCase(nombreBus)) {
                String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre del deporte:", d.getNombre());
                String nuevasCaract = JOptionPane.showInputDialog("Nuevas características:", d.getCaracteristicas());

                d.setNombre(nuevoNombre);
                d.setCaracteristicas(nuevasCaract);

                JOptionPane.showMessageDialog(null, "Deporte editado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un deporte con ese nombre.");
        }
    }

    public void inactivarDeporte() {
        if (deportes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay deportes registrados.");
            return;
        }
        String nombreBus = JOptionPane.showInputDialog("Digite el nombre del deporte a inactivar:");
        boolean encontrado = false;

        for (int i = 0; i < deportes.size(); i++) {
            Deporte d = deportes.get(i);
            if (d.getNombre().equalsIgnoreCase(nombreBus)) {
                d.setActivo(false);
                JOptionPane.showMessageDialog(null, "Deporte inactivado correctamente.");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró un deporte con ese nombre.");
        }
    }

    // ===================== RUTINAS DEPORTE =====================

    private boolean existeDeporteActivo(String nombreDep) {
        for (int i = 0; i < deportes.size(); i++) {
            Deporte d = deportes.get(i);
            if (d.getNombre().equalsIgnoreCase(nombreDep) && d.isActivo()) {
                return true;
            }
        }
        return false;
    }

    private boolean existeRutina(String descripcion, String deporte) {
        for (int i = 0; i < rutinasDeporte.size(); i++) {
            RutinaDeporte r = rutinasDeporte.get(i);
            if (r.getDescripcion().equalsIgnoreCase(descripcion)
                    && r.getDeporte().equalsIgnoreCase(deporte)) {
                return true;
            }
        }
        return false;
    }

    public void agregarRutinaDeporte() {
        if (deportes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay deportes registrados. Debe agregar deportes primero.");
            return;
        }

        String descripcion = JOptionPane.showInputDialog("Descripción de la rutina:");
        String nombreDep = JOptionPane.showInputDialog("Deporte al que corresponde la rutina:");

        // Punto 4: verificar que el deporte exista
        if (!existeDeporteActivo(nombreDep)) {
            JOptionPane.showMessageDialog(null, "El deporte '" + nombreDep + "' no existe o está inactivo. No se puede agregar la rutina.");
            return;
        }

        // Punto 4: verificar que la rutina no esté ya registrada
        if (existeRutina(descripcion, nombreDep)) {
            JOptionPane.showMessageDialog(null, "Ya existe una rutina con esa descripción para ese deporte.");
            return;
        }

        String tiempo = JOptionPane.showInputDialog("Tiempo de duración (ej: 30 minutos):");

        RutinaDeporte r = new RutinaDeporte();
        r.setDescripcion(descripcion);
        r.setDeporte(nombreDep);
        r.setTiempoDuracion(tiempo);
        r.setActivo(true);

        rutinasDeporte.add(r);
        JOptionPane.showMessageDialog(null, "Rutina agregada exitosamente");
    }

    public void consultarRutinasDeporte() {
        if (rutinasDeporte.size() == 0) {
            JOptionPane.showMessageDialog(null, "No hay rutinas registradas");
            return;
        }
        String s = "";
        for (int i = 0; i < rutinasDeporte.size(); i++) {
            RutinaDeporte r = rutinasDeporte.get(i);
            String estado;
            if (r.isActivo() == true) {
                estado = "Activo";
            } else {
                estado = "Inactivo";
            }
            s = s + (i + 1) + ") " + r.getDescripcion()
                    + " - Deporte: " + r.getDeporte()
                    + " - Duración: " + r.getTiempoDuracion()
                    + " - " + estado + "\n";
        }
        JOptionPane.showMessageDialog(null, "Rutinas registradas:\n" + s);
    }

    public void editarRutinaDeporte() {
        if (rutinasDeporte.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay rutinas registradas.");
            return;
        }
        String descBus = JOptionPane.showInputDialog("Digite la descripción de la rutina a editar:");
        String depBus = JOptionPane.showInputDialog("Digite el deporte de la rutina a editar:");
        boolean encontrado = false;

        for (int i = 0; i < rutinasDeporte.size(); i++) {
            RutinaDeporte r = rutinasDeporte.get(i);
            if (r.getDescripcion().equalsIgnoreCase(descBus)
                    && r.getDeporte().equalsIgnoreCase(depBus)) {

                String nuevaDesc = JOptionPane.showInputDialog("Nueva descripción:", r.getDescripcion());
                String nuevoDep = JOptionPane.showInputDialog("Nuevo deporte:", r.getDeporte());
                String nuevoTiempo = JOptionPane.showInputDialog("Nuevo tiempo de duración:", r.getTiempoDuracion());

                // Si cambian el deporte, validar que exista
                if (!existeDeporteActivo(nuevoDep)) {
                    JOptionPane.showMessageDialog(null, "El deporte '" + nuevoDep + "' no existe o está inactivo. No se puede cambiar la rutina a ese deporte.");
                    return;
                }

                // Verificar que no genere duplicado
                if (!nuevoDep.equalsIgnoreCase(depBus) || !nuevaDesc.equalsIgnoreCase(descBus)) {
                    if (existeRutina(nuevaDesc, nuevoDep)) {
                        JOptionPane.showMessageDialog(null, "Ya existe una rutina con esa descripción para ese deporte.");
                        return;
                    }
                }

                r.setDescripcion(nuevaDesc);
                r.setDeporte(nuevoDep);
                r.setTiempoDuracion(nuevoTiempo);

                JOptionPane.showMessageDialog(null, "Rutina editada correctamente.");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró una rutina con esa descripción y deporte.");
        }
    }

    public void inactivarRutinaDeporte() {
        if (rutinasDeporte.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay rutinas registradas.");
            return;
        }
        String descBus = JOptionPane.showInputDialog("Digite la descripción de la rutina a inactivar:");
        String depBus = JOptionPane.showInputDialog("Digite el deporte de la rutina a inactivar:");
        boolean encontrado = false;

        for (int i = 0; i < rutinasDeporte.size(); i++) {
            RutinaDeporte r = rutinasDeporte.get(i);
            if (r.getDescripcion().equalsIgnoreCase(descBus)
                    && r.getDeporte().equalsIgnoreCase(depBus)) {
                r.setActivo(false);
                JOptionPane.showMessageDialog(null, "Rutina inactivada correctamente.");
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró una rutina con esa descripción y deporte.");
        }
    }
}
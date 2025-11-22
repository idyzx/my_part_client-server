
package proyectomodulo21;

import java.util.ArrayList;
import javax.swing.JOptionPane;


public class GestionUsuarios {
    
    ArrayList<Usuario> usuarios = new ArrayList<>();
    
    public void agregar() {
        int n=0;
        try {
            n=Integer.parseInt(JOptionPane.showInputDialog("Cuantos usuarios desea agregar?."));
        }catch(Exception ex) {
        
            JOptionPane.showMessageDialog(null, "Entrada invalida: "+ex);
            return;
        }
        for (int i = 0; i < n; i++) {
            Usuario u = new Usuario();
            u.setNombre(JOptionPane.showInputDialog("Nombre del usuario #"+(i+1)+":"));
            u.setApellidos(JOptionPane.showInputDialog("Apellidos del usuario #"+(i+1)+":"));
            
            String nick=JOptionPane.showInputDialog("Nick del usuario #"+(i+1)+":");
            if (existeNickname(nick)) {
                JOptionPane.showMessageDialog(null, "El nickname "+nick+" ya existe. No se puede agregar este usuario.");
                i=i-1;
                continue;
            }
            u.setNickname(nick);
            u.setPassword(JOptionPane.showInputDialog("Password del usuario #"+(i+1)+":"));
            int respuesta = JOptionPane.showConfirmDialog(null, "El usuario estará ACTIVO?", "Estado",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            u.setActivo(respuesta==JOptionPane.YES_OPTION);
            usuarios.add(u);
        }
        JOptionPane.showMessageDialog(null, "Se intento agregar "+n+" usuario(s). "+"Total actuales: "+usuarios.size());
    }
    public void consultar() {
        if (usuarios.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay usuarios registrados");
            return;
        }
        String s = "";
        for (int i=0;i<usuarios.size();i++) {
            Usuario u =usuarios.get(i);
            s=s
            +i+") "
            +"Nombre: "+u.getNombre()+" "
            +u.getApellidos()+"\n"
            +"    Nickname:    "+u.getNickname()+"\n"
            +"    Password:    "+u.getPassword()+"\n"
            +"    Estado:    "+(u.isActivo()?"Activo":"Inactivo")+"\n\n";                         
        }
        JOptionPane.showMessageDialog(null,"Usuarios registrados:\n"+s);
    }
    private boolean existeNickname(String nick) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getNickname().equalsIgnoreCase(nick)) {
                return true;
            }
        }
        return false;
    }
    
     public void menuUsuarios() {
        int opcion = -1;
        while (opcion != 0) {            
            String menu = "MODULO DE USUARIOS\n"
                    + "1) Agregar usuarios\n"
                    + "2) Consultar usuarios\n"
                    + "0) Volver al menú principal\n"
                    + "Digite una opción:";
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            } catch (Exception ex) {
                opcion = -1;
            }
            switch (opcion) {
                case 1:
                    agregar();
                    break;
                case 2:
                    consultar();
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null, "Volviendo al menú principal......");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción inválida");
            }
        }
    }
     
    
    
    
}

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Contacto {
    private String nombre;
    private String telefono;
    private String email;
    
    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nTeléfono: " + telefono + "\nEmail: " + email;
    }
}

class GestorAgenda {
    private List<Contacto> contactos;
    
    public GestorAgenda() {
        this.contactos = new ArrayList<>();
    }
    
    // Agregar un nuevo contacto
    public void agregarContacto(String nombre, String telefono, String email) {
        Contacto nuevoContacto = new Contacto(nombre, telefono, email);
        contactos.add(nuevoContacto);
        System.out.println("✓ Contacto '" + nombre + "' agregado exitosamente.\n");
    }
    
    // Buscar contacto por nombre
    public void buscarPorNombre(String nombre) {
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("--- Contacto encontrado ---");
                System.out.println(contacto);
                System.out.println();
                return;
            }
        }
        System.out.println("✗ Contacto '" + nombre + "' no encontrado.\n");
    }
    
    // Buscar contacto por teléfono
    public void buscarPorTelefono(String telefono) {
        for (Contacto contacto : contactos) {
            if (contacto.getTelefono().equals(telefono)) {
                System.out.println("--- Contacto encontrado ---");
                System.out.println(contacto);
                System.out.println();
                return;
            }
        }
        System.out.println("✗ Contacto con teléfono '" + telefono + "' no encontrado.\n");
    }
    
    // Eliminar contacto por nombre
    public void eliminarContacto(String nombre) {
        for (int i = 0; i < contactos.size(); i++) {
            if (contactos.get(i).getNombre().equalsIgnoreCase(nombre)) {
                contactos.remove(i);
                System.out.println("✓ Contacto '" + nombre + "' eliminado exitosamente.\n");
                return;
            }
        }
        System.out.println("✗ Contacto '" + nombre + "' no encontrado.\n");
    }
    
    // Mostrar todos los contactos
    public void mostrarTodos() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.\n");
            return;
        }
        System.out.println("--- TODOS LOS CONTACTOS ---");
        for (int i = 0; i < contactos.size(); i++) {
            System.out.println((i + 1) + ". " + contactos.get(i).getNombre());
        }
        System.out.println();
    }
}

public class agenda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        agenda agendaContactos = new agenda();
        GestorAgenda gestor = new GestorAgenda();
        int opcion;
        
        do {
            System.out.println("=== AGENDA DE CONTACTOS ===");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar por nombre");
            System.out.println("3. Buscar por teléfono");
            System.out.println("4. Ver todos los contactos");
            System.out.println("5. Eliminar contacto");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer
            
            switch (opcion) {
                case 1:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    gestor.agregarContacto(nombre, telefono, email);
                    break;
                    
                case 2:
                    System.out.print("Ingresa el nombre a buscar: ");
                    String nombreBusca = scanner.nextLine();
                    gestor.buscarPorNombre(nombreBusca);
                    break;
                    
                case 3:
                    System.out.print("Ingresa el teléfono a buscar: ");
                    String telefonoBusca = scanner.nextLine();
                    gestor.buscarPorTelefono(telefonoBusca);
                    break;
                    
                case 4:
                    gestor.mostrarTodos();
                    break;
                    
                case 5:
                    System.out.print("Ingresa el nombre del contacto a eliminar: ");
                    String nombreEliminar = scanner.nextLine();
                    gestor.eliminarContacto(nombreEliminar);
                    break;
                    
                case 6:
                    System.out.println("¡Hasta luego!");
                    break;
                    
                default:
                    System.out.println("✗ Opción no válida.\n");
            }
        } while (opcion != 6);
        
        scanner.close();
    }
}
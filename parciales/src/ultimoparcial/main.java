package ultimoparcial;
import java.util.LinkedList;
import java.util.Queue;

class Cliente {
    private String documento;
    private String nombre;
    private String tramite;
    private String transaccion;

    public Cliente(String documento, String nombre, String tramite, String transaccion) {
        this.documento = documento;
        this.nombre = nombre;
        this.tramite = tramite;
        this.transaccion = transaccion;
    }

    public String toString() {
        return nombre + " (" + documento + ") - Trámite: " + tramite + ", Transacción: " + transaccion;
    }
}

class Cooperativa {
    private Queue<Cliente> pendientes; // Cola para los clientes pendientes
    private LinkedList<Cliente> historico; // Lista para el histórico de clientes atendidos

    public Cooperativa() {
        this.pendientes = new LinkedList<>();
        this.historico = new LinkedList<>();
    }

    public void registrarCliente(String documento, String nombre, String tramite, String transaccion) {
        Cliente cliente = new Cliente(documento, nombre, tramite, transaccion);
        pendientes.add(cliente);
        System.out.println("Cliente registrado: " + cliente);
    }

    public void atenderCliente() {
        if (!pendientes.isEmpty()) {
            Cliente cliente = pendientes.poll(); // Extrae el cliente del frente de la cola
            historico.add(cliente); // Lo agrega al histórico
            System.out.println("Atendiendo a: " + cliente);
        } else {
            System.out.println("No hay clientes pendientes por atender.");
        }
    }

    public void verHistorico() {
        if (!historico.isEmpty()) {
            System.out.println("Histórico de clientes atendidos:");
            for (Cliente cliente : historico) {
                System.out.println(cliente);
            }
        } else {
            System.out.println("No hay clientes en el histórico.");
        }
    }

    public void verPendientes() {
        if (!pendientes.isEmpty()) {
            System.out.println("Clientes pendientes: " + pendientes.size());
            for (Cliente cliente : pendientes) {
                System.out.println(cliente);
            }
        } else {
            System.out.println("No hay clientes pendientes por atender.");
        }
    }

    public void verPrimerCliente() {
        if (!pendientes.isEmpty()) {
            System.out.println("Primer cliente para atender: " + pendientes.peek());
        } else {
            System.out.println("No hay clientes pendientes por atender.");
        }
    }

    public void verUltimoCliente() {
        if (!pendientes.isEmpty()) {
            System.out.println("Último cliente para atender: " + ((LinkedList<Cliente>) pendientes).getLast());
        } else {
            System.out.println("No hay clientes pendientes por atender.");
        }
    }
}

public class SistemaAtencionClientes {
    public static void main(String[] args) {
        Cooperativa cooperativa = new Cooperativa();

        // Registro de clientes
        cooperativa.registrarCliente("12345", "Juan Pérez", "Caja", "Pagos");
        cooperativa.registrarCliente("67890", "Ana Gómez", "Créditos", "Solicitud de crédito");
        cooperativa.registrarCliente("54321", "Luis Torres", "Productos", "Apertura de cuenta");

        // Consultas
        System.out.println("\nClientes pendientes:");
        cooperativa.verPendientes();

        System.out.println("\nPrimer cliente:");
        cooperativa.verPrimerCliente();

        System.out.println("\nÚltimo cliente:");
        cooperativa.verUltimoCliente();

        // Atención de clientes
        System.out.println("\nAtendiendo clientes:");
        cooperativa.atenderCliente();
        cooperativa.atenderCliente();

        // Histórico
        System.out.println("\nHistórico de clientes atendidos:");
        cooperativa.verHistorico();

        System.out.println("\nClientes pendientes:");
        cooperativa.verPendientes();
    }
}

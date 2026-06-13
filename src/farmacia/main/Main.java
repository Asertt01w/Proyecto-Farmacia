package farmacia.main;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import farmacia.dominio.Cliente;
import farmacia.dominio.Controlado;
import farmacia.dominio.DeMarca;
import farmacia.dominio.EstadoMedicamento;
import farmacia.dominio.Farmacia;
import farmacia.dominio.Generico;
import farmacia.dominio.Medicamento;
import farmacia.excepcion.MedicamentoNoDisponibleException;
import farmacia.repositorio.IRepositorio;
import farmacia.repositorio.RepositorioArchivo;
import farmacia.ui.Menu;

public class Main {

    public static void main(String[] args) {

        // Menú principal
        Menu menu = new Menu();
        menu.iniciar();

        // Pruebas
        Farmacia farmacia = new Farmacia();

        Medicamento m1 = new Generico(
                "Paracetamol",
                2500,
                10,
                EstadoMedicamento.DISPONIBLE);

        Medicamento m2 = new DeMarca(
                "Ibuprofeno",
                3500,
                5,
                EstadoMedicamento.DISPONIBLE);

        Medicamento m3 = new Controlado(
                "Clonazepam",
                5000,
                2,
                EstadoMedicamento.DISPONIBLE);

        farmacia.agregarMedicamento(m1);
        farmacia.agregarMedicamento(m2);
        farmacia.agregarMedicamento(m3);

        Cliente cliente = new Cliente(
                "Juan",
                "Perez",
                12345678);

        farmacia.agregarCliente(cliente);

        try {

            m1.dispensar();
            cliente.agregarCompra(m1);

        } catch (MedicamentoNoDisponibleException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Operacion finalizada");
        }

        System.out.println(
                "Total gastado: $" +
                cliente.totalGastado());

        farmacia.obtenerDisponibles()
                .forEach(System.out::println);

        // HashSet
        Set<Cliente> clientes = new HashSet<>();
        clientes.add(cliente);

        // HashMap
        HashMap<Integer, Cliente> mapaClientes =
                new HashMap<>();

        mapaClientes.put(
                cliente.getDni(),
                cliente);

        // Persistencia
        IRepositorio<Medicamento> repositorio =
                new RepositorioArchivo<>("medicamentos.dat");

        repositorio.guardar(
                farmacia.getMedicamentos());

        List<Medicamento> medicamentos =
                repositorio.consultar();

        medicamentos.forEach(
                System.out::println);
    }
}

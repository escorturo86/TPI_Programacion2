/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import entities.CodigoBarras;
import entities.Producto;
import entities.TipoCodigo;
import service.CodigoBarrasService;
import service.ProductoService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class AppMenu {
    private final Scanner sc = new Scanner(System.in);
    private final ProductoService productoService = new ProductoService();
    private final CodigoBarrasService codigoService = new CodigoBarrasService();

    public static void main(String[] args) {
        new AppMenu().run();
    }

    public void run() {
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1) Crear Producto + Código");
            System.out.println("2) Listar Productos");
            System.out.println("3) Buscar Producto por ID");
            System.out.println("4) Buscar Código por ID de producto");                    
            System.out.println("5) Buscar Código por valor");
            System.out.println("6) Actualizar Producto");
            System.out.println("7) Baja lógica de Producto");
            System.out.println("8) Actualizar Código de barras (por ID de producto)");
            System.out.println("9) Baja lógica de Código de barras");
            System.out.println("0) Salir");
            int op = leerEntero("Opción: ");

            switch (op) {
                case 1 -> crearProductoConCodigo();
                case 2 -> listarProductos();
                case 3 -> buscarProductoPorId();
                case 4 -> buscarCodigoPorId();
                case 5 -> buscarCodigoPorValor();
                case 6 -> actualizarProducto();
                case 7 -> bajaLogicaProducto();
                case 8 -> actualizarCodigoBarras();
                case 9 -> bajaLogicaCodigoBarras();
                case 0 -> {
                    System.out.println("Hasta luego.");
                    System.exit(0);
                }
                default -> System.out.println("Opción inválida");
            }
        }
    }

    // =======================
    // Helpers de entrada segura
    // =======================
    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    private long leerLong(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Long.parseLong(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número (puede tener decimales).");
            }
        }
    }

    // =======================
    // 1) Crear Producto + Código (alta compuesta con transacción)
    // =======================
    private void crearProductoConCodigo() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Marca: ");
        String marca = sc.nextLine();
        System.out.print("Categoria: ");
        String cat = sc.nextLine();
        double precio = leerDouble("Precio: ");

        System.out.print("Peso (ENTER para null): ");
        String pstr = sc.nextLine();
        Double peso = pstr.isBlank() ? null : Double.parseDouble(pstr);

        TipoCodigo tipo;
        while (true) {
            System.out.print("Tipo (EAN13/EAN8/UPC): ");
            String tipoStr = sc.nextLine().trim().toUpperCase();
            try {
                tipo = TipoCodigo.valueOf(tipoStr);
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Tipo inválido. Use EAN13, EAN8 o UPC.");
            }
        }

        System.out.print("Valor (único): ");
        String valor = sc.nextLine();

        CodigoBarras cb = new CodigoBarras(null, false, tipo, valor, LocalDate.now(), "");
        Producto p = new Producto(null, false, nombre, marca, cat, precio, peso, null);

        try {
            productoService.crearProductoConCodigo(p, cb);
            System.out.println("OK -> " + p);
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // =======================
    // 2) Listar Productos
    // =======================
    private void listarProductos() {
        List<Producto> lista = productoService.getAll();
        if (lista.isEmpty()) {
            System.out.println("No hay productos cargados.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    // =======================
    // 3) Buscar Producto por ID
    // =======================
    private void buscarProductoPorId() {
        long id = leerLong("ID de producto: ");
        Producto p = productoService.getById(id);
        if (p == null) {
            System.out.println("No existe producto con ID " + id);
        } else {
            System.out.println("Producto encontrado: " + p);
        }
    }

    // =======================
    // 4) Buscar Código por ID de producto
    // =======================
    private void buscarCodigoPorId() {
        long idProd = leerLong("ID de producto asociado al código: ");

        Producto p = productoService.getById(idProd);
        if (p == null) {
            System.out.println("No existe producto con ID " + idProd);
            return;
        }

        CodigoBarras cb = p.getCodigoBarras();
        if (cb == null) {
            System.out.println("Ese producto no tiene código de barras asociado.");
        } else {
            System.out.println("Código de barras del producto " + idProd + ":");
            System.out.println(cb);
        }
    }


    // =======================
    // 5) Buscar Código por valor
    // =======================
    private void buscarCodigoPorValor() {
        System.out.print("Valor: ");
        String v = sc.nextLine();
        CodigoBarras cb = codigoService.buscarPorValor(v);
        if (cb == null) {
            System.out.println("No se encontró ningún código con ese valor.");
        } else {
            System.out.println(cb);
        }
    }

    // =======================
    // 6) Actualizar Producto
    // =======================
    private void actualizarProducto() {
        long id = leerLong("ID de producto a actualizar: ");
        Producto p = productoService.getById(id);
        if (p == null) {
            System.out.println("No existe producto con ID " + id);
            return;
        }

        System.out.println("Producto actual: " + p);
        System.out.println("Dejá vacío para mantener el valor actual.");

        System.out.print("Nuevo nombre (" + p.getNombre() + "): ");
        String nombre = sc.nextLine();
        if (!nombre.isBlank()) p.setNombre(nombre);

        System.out.print("Nueva marca (" + p.getMarca() + "): ");
        String marca = sc.nextLine();
        if (!marca.isBlank()) p.setMarca(marca);

        System.out.print("Nueva categoría (" + p.getCategoria() + "): ");
        String cat = sc.nextLine();
        if (!cat.isBlank()) p.setCategoria(cat);

        System.out.print("Nuevo precio (" + p.getPrecio() + "): ");
        String precioStr = sc.nextLine();
        if (!precioStr.isBlank()) p.setPrecio(Double.parseDouble(precioStr));

        System.out.print("Nuevo peso (" + p.getPeso() + ", ENTER para dejar igual): ");
        String pesoStr = sc.nextLine();
        if (!pesoStr.isBlank()) {
            p.setPeso(Double.parseDouble(pesoStr));
        }

        try {
            productoService.actualizar(p);
            System.out.println("Producto actualizado: " + p);
        } catch (Exception e) {
            System.out.println("ERROR al actualizar: " + e.getMessage());
        }
    }

    // =======================
    // 7) Baja lógica de Producto
    // =======================
    private void bajaLogicaProducto() {
        long id = leerLong("ID de producto a dar de baja: ");
        Producto p = productoService.getById(id);
        if (p == null) {
            System.out.println("No existe producto con ID " + id);
            return;
        }

        System.out.println("Vas a dar de baja: " + p);
        System.out.print("Confirmar (S/N): ");
        String conf = sc.nextLine().trim().toUpperCase();
        if (!conf.equals("S")) {
            System.out.println("Operación cancelada.");
            return;
        }

        try {
            productoService.eliminar(id);
            System.out.println("Producto dado de baja (eliminado = 1).");
        } catch (Exception e) {
            System.out.println("ERROR al dar de baja: " + e.getMessage());
        }
    }

    // =======================
    // 8) Actualizar Código de barras (por ID de producto)
    // =======================
    private void actualizarCodigoBarras() {
        long idProd = leerLong("ID de producto cuyo código querés actualizar: ");
        Producto p = productoService.getById(idProd);
        if (p == null) {
            System.out.println("No existe producto con ID " + idProd);
            return;
        }

        CodigoBarras cb = p.getCodigoBarras();
        if (cb == null) {
            System.out.println("Ese producto no tiene código de barras asociado.");
            return;
        }

        System.out.println("Código actual: " + cb);
        System.out.println("Dejá vacío para mantener el valor actual.");

        System.out.print("Nuevo tipo (" + cb.getTipo() + "): ");
        String tipoStr = sc.nextLine();
        if (!tipoStr.isBlank()) {
            try {
                cb.setTipo(TipoCodigo.valueOf(tipoStr.trim().toUpperCase()));
            } catch (IllegalArgumentException e) {
                System.out.println("Tipo inválido, se mantiene el anterior.");
            }
        }

        System.out.print("Nuevo valor (" + cb.getValor() + "): ");
        String valor = sc.nextLine();
        if (!valor.isBlank()) {
            cb.setValor(valor);
        }

        System.out.print("Nueva fecha de asignación (" + cb.getFechaAsignacion()
                + ", AAAA-MM-DD, ENTER para mantener): ");
        String fechaStr = sc.nextLine();
        if (!fechaStr.isBlank()) {
            cb.setFechaAsignacion(LocalDate.parse(fechaStr));
        }

        System.out.print("Nuevas observaciones (" + cb.getObservaciones() + "): ");
        String obs = sc.nextLine();
        if (!obs.isBlank()) {
            cb.setObservaciones(obs);
        }

        try {
            codigoService.actualizar(cb);
            System.out.println("Código actualizado: " + cb);
        } catch (Exception e) {
            System.out.println("ERROR al actualizar código: " + e.getMessage());
        }
    }


    // =======================
    // 9) Baja lógica de Código de barras
    // =======================
    private void bajaLogicaCodigoBarras() {
        long id = leerLong("ID de código de barras a dar de baja: ");
        CodigoBarras cb = codigoService.getById(id);
        if (cb == null) {
            System.out.println("No existe código con ID " + id);
            return;
        }

        System.out.println("Vas a dar de baja: " + cb);
        System.out.print("Confirmar (S/N): ");
        String conf = sc.nextLine().trim().toUpperCase();
        if (!conf.equals("S")) {
            System.out.println("Operación cancelada.");
            return;
        }

        try {
            codigoService.eliminar(id);
            System.out.println("Código dado de baja (eliminado = 1).");
        } catch (Exception e) {
            System.out.println("ERROR al dar de baja código: " + e.getMessage());
        }
    }
}

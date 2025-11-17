package Dependencias;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        // 1. Crear la jerarquía de empleados (HERENCIA + POLIMORFISMO)
        Presidente presidente = new Presidente(
                "EMP-001", "Lucía", "Santos", "+52 55 1234 5678",
                "lucia@hoopmanager.com", "Av. Centro 100", 150_000, 300_000, 12.5);

        Director directorDeportivo = new Director(
                "EMP-002", "Marco", "Ramírez", "+52 55 8888 9999",
                "marco@hoopmanager.com", "Av. Centro 150", 90_000,
                "Dirección Deportiva", 25_000);

        Gerente gerenteOperaciones = new Gerente(
                "EMP-003", "Elena", "Torres", "+52 81 2222 3333",
                "elena@hoopmanager.com", "Av. Norte 120",
                65_000, "Región Norte", 8_000, 400_000);

        Coordinador coordinadorScouting = new Coordinador(
                "EMP-004", "Diego", "Pérez", "+52 33 1234 0000",
                "diego@hoopmanager.com", "Av. Sur 321", 45_000,
                "Scouting", 6_000);

        EmpleadoOperativo analistaVideo = new EmpleadoOperativo(
                "EMP-005", "Valeria", "López", "+52 55 7777 5555",
                "valeria@hoopmanager.com", "Av. Este 456", 28_000,
                "Analista de video", "Scouting", "Nocturno", true);

        // 2. Departamentos y proyectos (ABSTRACCIÓN + COMPOSICIÓN)
        Departamento deptoScouting = new Departamento("Scouting", directorDeportivo);
        deptoScouting.agregarIntegrante(gerenteOperaciones);
        deptoScouting.agregarIntegrante(coordinadorScouting);
        deptoScouting.agregarIntegrante(analistaVideo);

        Proyecto torneoJuvenil = new Proyecto(
                "PRJ-2025-01", "Programa Talentos U18",
                "Detección de talento nacional", 150_000,
                LocalDate.now(), LocalDate.now().plusMonths(4));
        torneoJuvenil.asignarColaborador(coordinadorScouting);
        torneoJuvenil.asignarColaborador(analistaVideo);
        deptoScouting.registrarProyecto(torneoJuvenil);

        // 3. Proveedores y clientes
        Proveedor proveedorUniformes = new Proveedor(
                "PRV-001", "Laura", "Mendoza", "+52 55 1212 3434",
                "proveedor@gearpro.com", "Bodega Central", "GearPro");
        proveedorUniformes.agregarProducto("Uniformes edición 2025");
        proveedorUniformes.agregarProducto("Balones oficiales");

        Cliente patrocinador = new Cliente(
                "CLT-001", "Carlos", "Herrera", "+52 55 9898 1212",
                "carlos@energymax.com", "Insurgentes 450",
                "Patrocinador Platino", "Marketing");
        Contrato contratoPatrocinio = new Contrato(
                "CTR-001", "Patrocinio anual EnergyMax",
                LocalDate.now(), LocalDate.now().plusYears(1), 1_200_000);
        patrocinador.agregarContrato(contratoPatrocinio);

        // 4. Inventario, productos y facturas
        Producto jerseyLocal = new Producto("SKU-001", "Jersey Local 2025", "Merch", 1_499.99);
        Producto balonOficial = new Producto("SKU-002", "Balón oficial liga", "Equipamiento", 899.50);

        Inventario inventario = new Inventario();
        inventario.agregarProducto(jerseyLocal, 200);
        inventario.agregarProducto(balonOficial, 120);
        inventario.retirarProducto(balonOficial, 20);
        inventario.imprimirInventario();

        Factura facturaPatrocinio = new Factura("FAC-001", patrocinador);
        facturaPatrocinio.agregarProducto(jerseyLocal, 50);
        facturaPatrocinio.agregarProducto(balonOficial, 30);
        facturaPatrocinio.imprimirFactura();

        // 5. Nómina y reportes financieros
        Nomina nominaMensual = new Nomina("NOV-2025");
        nominaMensual.registrarEmpleado(presidente);
        nominaMensual.registrarEmpleado(directorDeportivo);
        nominaMensual.registrarEmpleado(gerenteOperaciones);
        nominaMensual.registrarEmpleado(coordinadorScouting);
        nominaMensual.registrarEmpleado(analistaVideo);
        nominaMensual.procesarPagos();

        ReporteFinanciero reporteTrimestral = new ReporteFinanciero("Q4-2025");
        reporteTrimestral.agregarFactura(facturaPatrocinio);
        reporteTrimestral.agregarNomina(nominaMensual);
        reporteTrimestral.registrarOtrosIngresos(35_000); // venta de boletos
        reporteTrimestral.registrarOtrosGastos(18_000);  // viajes y logística
        reporteTrimestral.imprimirResumen();

        // 6. Estructura geográfica
        Oficina oficinaCentral = new Oficina("Oficina Central", "Arena HoopManager", deptoScouting);
        Sucursal sucursalCDMX = new Sucursal("Sucursal CDMX", oficinaCentral);
        Region regionCentro = new Region("Centro");
        regionCentro.agregarSucursal(sucursalCDMX);
        regionCentro.imprimirResumen();

        // 7. Ejecución de métodos específicos (POLIMORFISMO)
        presidente.mostrarInformeEjecutivo();
        directorDeportivo.generarReporteArea();
        gerenteOperaciones.generarReporteGestion();
        coordinadorScouting.generarReporteProgreso();
        analistaVideo.generarReporteLaboral();

        System.out.println("\n--- Estado del proyecto ---");
        torneoJuvenil.registrarAvance(40);
        System.out.println(torneoJuvenil.generarResumen());
    }
}


package view;

import domain.Airplane;
import domain.Boat;
import domain.Bus;
import domain.Taxi;
import domain.Train;
import domain.TransportService;
import java.util.Scanner;

/**
 * Console view responsible for user interaction and polymorphic management of transport services.
 */
public class Main {
    private static final int MAX_SERVICES = 50;
    private static TransportService[] services = new TransportService[MAX_SERVICES];
    private static int serviceCount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option = 0;

        do {
            printMenu();
            try {
                option = Integer.parseInt(scanner.nextLine().trim());
                switch (option) {
                    case 1:
                        createServiceMenu(scanner);
                        break;
                    case 2:
                        showAllServices();
                        break;
                    case 3:
                        searchServiceById(scanner);
                        break;
                    case 4:
                        showTotalFares();
                        break;
                    case 5:
                        System.out.println("Saliendo del sistema de transporte...");
                        break;
                    default:
                        System.out.println("Error: Seleccione una opcion valida entre 1 y 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        } while (option != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== SISTEMA DE SERVICIOS DE TRANSPORTE ===");
        System.out.println("1. Crear un nuevo servicio de transporte");
        System.out.println("2. Mostrar todos los servicios almacenados");
        System.out.println("3. Consultar servicio por ID");
        System.out.println("4. Calcular valor total de todas las tarifas");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static void createServiceMenu(Scanner scanner) {
        if (serviceCount >= services.length) {
            System.out.println("Error: El arreglo de servicios ha alcanzado su capacidad maxima (" + MAX_SERVICES + ").");
            return;
        }

        System.out.println("\n--- Tipo de Servicio ---");
        System.out.println("1. Taxi");
        System.out.println("2. Bus");
        System.out.println("3. Train");
        System.out.println("4. Airplane");
        System.out.println("5. Boat");
        System.out.print("Elija el tipo de transporte: ");

        try {
            int type = Integer.parseInt(scanner.nextLine().trim());
            if (type < 1 || type > 5) {
                System.out.println("Error: Tipo de servicio no valido.");
                return;
            }

            System.out.print("Ingrese el ID unico del servicio: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (findServiceById(id) != null) {
                System.out.println("Error: Ya existe un servicio registrado con el ID " + id + ".");
                return;
            }

            TransportService newService = buildServiceByType(scanner, type, id);
            services[serviceCount] = newService;
            serviceCount++;
            System.out.println("Servicio registrado exitosamente: " + newService);

        } catch (NumberFormatException e) {
            System.out.println("Error de formato: Ingrese valores numericos validos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validacion: " + e.getMessage());
        }
    }

    private static TransportService buildServiceByType(Scanner scanner, int type, int id) {
        switch (type) {
            case 1: {
                double baseFare = readDouble(scanner, "Ingrese la tarifa base ($): ");
                double ratePerKm = readDouble(scanner, "Ingrese el valor por kilometro ($): ");
                double distance = readDouble(scanner, "Ingrese la distancia recorrida (km): ");
                return new Taxi(id, baseFare, ratePerKm, distance);
            }
            case 2: {
                double ratePerPassenger = readDouble(scanner, "Ingrese el valor fijo por pasajero ($): ");
                System.out.print("Ingrese la cantidad de pasajeros: ");
                int passengerCount = Integer.parseInt(scanner.nextLine().trim());
                return new Bus(id, ratePerPassenger, passengerCount);
            }
            case 3: {
                double ratePerKm = readDouble(scanner, "Ingrese el valor por kilometro ($): ");
                double distance = readDouble(scanner, "Ingrese la distancia recorrida (km): ");
                double railwayFee = readDouble(scanner, "Ingrese el cargo fijo ferroviario ($): ");
                return new Train(id, ratePerKm, distance, railwayFee);
            }
            case 4: {
                double baseFare = readDouble(scanner, "Ingrese la tarifa base ($): ");
                double ratePerKg = readDouble(scanner, "Ingrese el valor por kilogramo de equipaje ($): ");
                double luggageWeight = readDouble(scanner, "Ingrese el peso del equipaje (kg): ");
                return new Airplane(id, baseFare, ratePerKg, luggageWeight);
            }
            case 5: {
                double baseFare = readDouble(scanner, "Ingrese la tarifa base ($): ");
                double ratePerKm = readDouble(scanner, "Ingrese el valor por kilometro ($): ");
                double distance = readDouble(scanner, "Ingrese la distancia recorrida (km): ");
                double boardingFee = readDouble(scanner, "Ingrese el cargo fijo de embarque ($): ");
                return new Boat(id, baseFare, ratePerKm, distance, boardingFee);
            }
            default:
                throw new IllegalArgumentException("Unsupported transport service type.");
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
    }

    private static void showAllServices() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios de transporte registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE SERVICIOS REGISTRADOS ---");
        for (int i = 0; i < serviceCount; i++) {
            TransportService service = services[i];
            System.out.println(service.toString());
        }
    }

    private static void searchServiceById(Scanner scanner) {
        if (serviceCount == 0) {
            System.out.println("No hay servicios registrados para consultar.");
            return;
        }

        System.out.print("Ingrese el ID del servicio a consultar: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            TransportService found = findServiceById(id);
            if (found == null) {
                System.out.println("No se encontro ningun servicio con el ID " + id + ".");
            } else {
                System.out.println("Servicio encontrado -> " + found);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: El ID debe ser un numero entero valido.");
        }
    }

    private static void showTotalFares() {
        if (serviceCount == 0) {
            System.out.println("No hay servicios registrados. Total acumulado: $0.00");
            return;
        }

        double total = 0.0;
        for (int i = 0; i < serviceCount; i++) {
            total += services[i].calculateFare();
        }
        System.out.printf("Valor total de las tarifas (%d servicios): $%.2f%n", serviceCount, total);
    }

    private static TransportService findServiceById(int id) {
        for (int i = 0; i < serviceCount; i++) {
            if (services[i].getId() == id) {
                return services[i];
            }
        }
        return null;
    }
}
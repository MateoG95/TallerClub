package club;

import java.util.Scanner;
import club.Socio.Tipo;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        Club c = new Club();

        do{
            System.out.println("\n----- MENU PRINCIPAL -----");
            System.out.println("1. Afiliar un socio al club.");
            System.out.println("2. Registrar una persona autorizada por un socio.");
            System.out.println("3. Pagar una factura.");
            System.out.println("4. Registrar un consumo en la cuenta de un socio");
            System.out.println("5. Aumentar fondos de la cuenta de un socio");
            System.out.println("6. Salir");
            System.out.print("Ingrese una opcion: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op){
                case 1:{
                    System.out.println("\n----- AFILIAR SOCIO -----");
                    System.out.print("Ingrese cedula del socio: ");
                    String cedula = sc.nextLine();

                    System.out.print("Ingrese nombre del socio: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese tipo (VIP/REGULAR): ");
                    System.out.println("VIP: Cupo maximo 3");
                    System.out.println("REGULAR: Sin limite de cupo");
                    String tipoStr = sc.nextLine().toUpperCase();
                    Tipo tipo = null;

                    if( tipoStr.equals("VIP") )
                        tipo = Tipo.VIP;
                    else if( tipoStr.equals("REGULAR") )
                        tipo = Tipo.REGULAR;
                    else {
                        System.out.println("Tipo invalido. Use VIP o REGULAR");
                        break;
                    }

                    c.afiliarSocio( cedula, nombre, tipo );

                }break;
                case 2:{
                    System.out.println("\n----- REGISTRAR PERSONA AUTORIZADA -----");

                    // Verificar si hay socios registrados
                    if( c.darSocios().isEmpty() ) {
                        System.out.println("No hay socios registrados en el club.");
                        System.out.println("Debe registrar un socio primero (opcion 1).");
                        break;
                    }

                    String cedulaSocio;
                    Socio socio;

                    // Validacion de cedula con reintento
                    do {
                        System.out.print("Ingrese cedula del socio: ");
                        cedulaSocio = sc.nextLine();

                        socio = c.buscarSocio( cedulaSocio );
                        if( socio == null ) {
                            System.out.println("No existe socio con esa cedula. Intente nuevamente.");
                        }
                    } while( socio == null );

                    System.out.print("Ingrese nombre de la persona a autorizar: ");
                    String nombreAutorizado = sc.nextLine();

                    System.out.print("Ingrese cedula de la persona autorizada: ");
                    String cedulaAutorizado = sc.nextLine();

                    // Aqui se deberia implementar la logica para que las personas autorizadas
                    // puedan tener las mismas funciones que los socios
                    // Por ahora, solo registramos el nombre
                    c.agregarAutorizadoSocio( cedulaSocio, nombreAutorizado );

                }break;
                case 3:{
                    System.out.println("\n----- PAGAR FACTURA -----");

                    // Verificar si hay socios registrados
                    if( c.darSocios().isEmpty() ) {
                        System.out.println("No hay socios registrados en el club.");
                        System.out.println("Debe registrar un socio primero (opcion 1).");
                        break;
                    }

                    System.out.print("Ingrese cedula del socio o persona autorizada: ");
                    String cedula = sc.nextLine();

                    // Buscar si es socio
                    Socio socio = c.buscarSocio( cedula );
                    if( socio == null ) {
                        System.out.println("No se encuentra registrado ese socio/persona.");
                        System.out.println("Volviendo al menu principal...");
                        break;
                    }

                    // Verificar si tiene facturas
                    java.util.ArrayList<Factura> facturas = c.darFacturasSocio( socio.darCedula() );
                    if( facturas.isEmpty() ) {
                        System.out.println("El socio/persona no tiene ningun consumo realizado o facturas pendientes.");
                        System.out.println("Volviendo al menu principal...");
                        break;
                    }

                    System.out.println("\nFacturas pendientes:");
                    for( int i = 0; i < facturas.size(); i++ ) {
                        System.out.println( i + ". " + facturas.get(i) );
                    }

                    System.out.print("Ingrese numero de factura a pagar: ");
                    try {
                        int numFactura = Integer.parseInt(sc.nextLine());

                        if( numFactura < 0 || numFactura >= facturas.size() ) {
                            System.out.println("Numero de factura invalido.");
                            break;
                        }

                        c.pagarFacturaSocio( socio.darCedula(), numFactura );

                    } catch( NumberFormatException e ) {
                        System.out.println("Debe ingresar un numero valido.");
                    }

                }break;
                case 4:{
                    System.out.println("\n----- REGISTRAR CONSUMO -----");

                    // Verificar si hay socios registrados
                    if( c.darSocios().isEmpty() ) {
                        System.out.println("No hay un socio afiliado en el club.");
                        System.out.print("Desea agregar un nuevo socio? (Y/N): ");
                        String respuesta = sc.nextLine().toUpperCase();

                        if( respuesta.equals("Y") ) {
                            // Llamar a la funcion de afiliar socio
                            System.out.println("\n----- AFILIAR NUEVO SOCIO -----");
                            System.out.print("Ingrese cedula del socio: ");
                            String cedula = sc.nextLine();

                            System.out.print("Ingrese nombre del socio: ");
                            String nombre = sc.nextLine();

                            System.out.print("Ingrese tipo (VIP/REGULAR): ");
                            System.out.println("VIP: Cupo maximo 3");
                            System.out.println("REGULAR: Sin limite de cupo");
                            String tipoStr = sc.nextLine().toUpperCase();
                            Tipo tipo = null;

                            if( tipoStr.equals("VIP") )
                                tipo = Tipo.VIP;
                            else if( tipoStr.equals("REGULAR") )
                                tipo = Tipo.REGULAR;
                            else {
                                System.out.println("Tipo invalido. Use VIP o REGULAR");
                                break;
                            }

                            c.afiliarSocio( cedula, nombre, tipo );
                        }
                        System.out.println("Volviendo al menu principal...");
                        break;
                    }

                    String cedula;
                    Socio socio;

                    // Validacion de cedula con reintento
                    do {
                        System.out.print("Ingrese cedula del socio o persona autorizada: ");
                        cedula = sc.nextLine();

                        socio = c.buscarSocio( cedula );
                        if( socio == null ) {
                            System.out.println("No existe socio/persona con esa cedula. Intente nuevamente.");
                        }
                    } while( socio == null );

                    System.out.print("Ingrese nombre del consumidor: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese concepto del consumo: ");
                    String concepto = sc.nextLine();

                    System.out.print("Ingrese valor del consumo: ");
                    try {
                        double valor = Double.parseDouble(sc.nextLine());

                        c.registrarConsumo( socio.darCedula(), nombre, concepto, valor );

                    } catch( NumberFormatException e ) {
                        System.out.println("Debe ingresar un valor numerico valido.");
                    }

                }break;
                case 5:{
                    System.out.println("\n----- AUMENTAR FONDOS -----");

                    // Verificar si hay socios registrados
                    if( c.darSocios().isEmpty() ) {
                        System.out.println("No hay un socio afiliado en el club.");
                        System.out.print("Desea agregar un nuevo socio? (Y/N): ");
                        String respuesta = sc.nextLine().toUpperCase();

                        if( respuesta.equals("Y") ) {
                            // Llamar a la funcion de afiliar socio
                            System.out.println("\n----- AFILIAR NUEVO SOCIO -----");
                            System.out.print("Ingrese cedula del socio: ");
                            String cedula = sc.nextLine();

                            System.out.print("Ingrese nombre del socio: ");
                            String nombre = sc.nextLine();

                            System.out.print("Ingrese tipo (VIP/REGULAR): ");
                            System.out.println("VIP: Cupo maximo 3");
                            System.out.println("REGULAR: Sin limite de cupo");
                            String tipoStr = sc.nextLine().toUpperCase();
                            Tipo tipo = null;

                            if( tipoStr.equals("VIP") )
                                tipo = Tipo.VIP;
                            else if( tipoStr.equals("REGULAR") )
                                tipo = Tipo.REGULAR;
                            else {
                                System.out.println("Tipo invalido. Use VIP o REGULAR");
                                break;
                            }

                            c.afiliarSocio( cedula, nombre, tipo );
                        }
                        System.out.println("Volviendo al menu principal...");
                        break;
                    }

                    System.out.print("Ingrese cedula del socio: ");
                    String cedula = sc.nextLine();

                    Socio socio = c.buscarSocio( cedula );
                    if( socio == null ) {
                        System.out.println("No existe socio con esa cedula.");
                        break;
                    }

                    System.out.print("Ingrese monto a aumentar: ");
                    try {
                        double monto = Double.parseDouble(sc.nextLine());

                        c.aumentarFondosSocio( cedula, monto );

                    } catch( NumberFormatException e ) {
                        System.out.println("Debe ingresar un valor numerico valido.");
                    }

                }break;
                case 6:{
                    System.out.println("\nGracias por usar el sistema del Club!");
                    System.out.println("Saliendo...");
                }break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while(op != 6);

        sc.close();
    }
}
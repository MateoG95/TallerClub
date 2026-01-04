package club;
import java.util.ArrayList;
import club.Socio.Tipo;

/**
 * Clase que modela un club.
 */
public class Club
{

    // -----------------------------------------------------------------
    // Constantes
    // -----------------------------------------------------------------

    /**
     * Cantidad maxima de socios VIP que acepta el club.
     */
    public final static int MAXIMO_VIP = 3;

    // -----------------------------------------------------------------
    // Atributos
    // -----------------------------------------------------------------
    /**
     * Lista de socios del club.
     */
    private ArrayList<Socio> socios;

    // -----------------------------------------------------------------
    // Constructor
    // -----------------------------------------------------------------

    /**
     * Constructor de la clase. <br>
     * <b>post: </b> Se inicializo la lista de socios.
     */
    public Club( )
    {
        socios = new ArrayList<Socio>( );
    }

    // -----------------------------------------------------------------
    // Metodos
    // -----------------------------------------------------------------

    /**
     * Retorna los socios afiliados al club.
     * @return Lista de socios.
     */
    public ArrayList<Socio> darSocios( )
    {
        return socios;
    }

    /**
     * Afilia un nuevo socio al club. <br>
     * <b>pre: </b> La lista de socios esta inicializada. <br>
     * <b>post: </b> Se ha afiliado un nuevo socio en el club con los datos dados.
     * @param pCedula Cedula del socio a afiliar. pCedula != null && pCedula != "".
     * @param pNombre Nombre del socio a afiliar. pNombre != null && pNombre != "".
     * @param pTipo Es el tipo de subscripcion del socio. pTipo != null.
     *
     */
    public void afiliarSocio( String pCedula, String pNombre, Tipo pTipo )
    {

        // Revisar que no haya ya un socio con la misma cedula
        Socio s = buscarSocio( pCedula );

        if( s != null )
        {
            System.out.println( "El socio ya existe" );
            return;
        }

        if( pTipo == Tipo.VIP && contarSociosVIP( ) == MAXIMO_VIP )
        {
            System.out.println("El club en el momento no acepta mas socios VIP" );
            return;
        }

        // Se crea el objeto del nuevo socio (todavia no se ha agregado al club)
        Socio nuevoSocio = new Socio( pCedula, pNombre, pTipo );
        // Se agrega el nuevo socio al club
        socios.add( nuevoSocio );

        System.out.println( "Socio afiliado exitosamente" );
    }

    /**
     * Retorna el socio con la cedula dada. <br>
     * <b> pre:<b> La lista de socios esta inicializada.<br>
     * @param pCedulaSocio Cedula del socio buscado. pCedulaSocio != null && pCedulaSocio != "".
     * @return El socio buscado, null si el socio buscado no existe.
     */
    public Socio buscarSocio( String pCedulaSocio )
    {
        Socio elSocio = null;

        boolean encontre = false;
        int numSocios = socios.size( );
        for( int i = 0; i < numSocios && !encontre; i++ )
        {
            Socio s = socios.get( i );
            if( s.darCedula( ).equals( pCedulaSocio ) )
            {
                elSocio = s;
                encontre = true;
            }
        }

        return elSocio;
    }

    /**
     * Retorna la cantidad de socios VIP que tiene el club.<br>
     * <b> pre: </b> La lista de socios esta inicializada.
     * @return Numero de socios VIP.
     */
    public int contarSociosVIP( )
    {
        int conteo = 0;
        for( Socio socio : socios )
        {
            if( socio.darTipo( ) == Tipo.VIP )
            {
                conteo++;
            }
        }
        return conteo;
    }

    /**
     * Retorna la lista de autorizados del socio con la cedula dada.<br>
     * <b> pre: </b> La lista de socios esta inicializada.<br>
     * El socio buscado existe.
     * @param pCedulaSocio La cedula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de autorizados del socio.
     */
    public ArrayList<String> darAutorizadosSocio( String pCedulaSocio )
    {
        Socio s = buscarSocio( pCedulaSocio );
        ArrayList<String> autorizados = new ArrayList<String>( );

        autorizados.add( s.darNombre( ) );
        autorizados.addAll( s.darAutorizados( ) );

        return autorizados;
    }

    /**
     * Agrega una nueva persona autorizada por el socio con la cedula dada. <br>
     * <b>pre:<b/> El socio con la cedula dada existe. <b>post: </b> Se agrego el nuevo autorizado..
     * @param pCedulaSocio La cedula del socio al cual se va a agregar el autorizado. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreAutorizado El nombre de la persona a autorizar. pNombreAutorizado != null && poNmbre != "".
     *
     */
    public void agregarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            System.out.println( "No existe socio con esa cedula" );
            return;
        }
        s.agregarAutorizado( pNombreAutorizado );

    }

    /**
     * Elimina la persona autorizada por el socio con la cedula dada.
     * @param pCedulaSocio La cedula del socio que autorizo a la persona a eliminar.pCedulaSocio!= null && pCedulaSocio! ""
     * @param pNombreAutorizado El nombre del autorizado a eliminar. pNombreAutorizado!= null && pNombreAutorizado!=""
     *
     */
    public void eliminarAutorizadoSocio( String pCedulaSocio, String pNombreAutorizado )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            System.out.println( "No existe socio con esa cedula" );
            return;
        }
        s.eliminarAutorizado( pNombreAutorizado );
    }

    /**
     * Registra un consumo a un socio o a su autorizado. <br>
     * <b>post: </b> Se agrego una nueva factura al vector del socio.
     * @param pCedulaSocio La cedula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pNombreCliente El nombre la persona que realizo en consumo. pNombreCliente != null && pNombreCliente != "".
     * @param pConcepto El concepto del consumo. pConcepto != null && pConcepto != "".
     * @param pValor El valor del consumo. pValor >= 0.
     *
     */
    public void registrarConsumo( String pCedulaSocio, String pNombreCliente, String pConcepto, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            System.out.println( "No existe socio con esa cedula" );
            return;
        }
        s.registrarConsumo( pNombreCliente, pConcepto, pValor );
    }

    /**
     * Retorna la lista de facturas de un socio. <br>
     * <b>pre:<b> Existe el socio con la cedula dada.
     * @param pCedulaSocio La cedula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @return La lista de facturas del socio.
     */
    public ArrayList<Factura> darFacturasSocio( String pCedulaSocio )
    {
        return buscarSocio( pCedulaSocio ).darFacturas( );
    }
    /**
     * Realiza el pago de la factura de un socio. <br>
     * <b>post: </b> Se borro la factura del vector del socio. <br>
     * @param pCedulaSocio La cedula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pFacturaIndice El indice de la factura a pagar. pFacturaIndice >= 0.
     *
     */
    public void pagarFacturaSocio( String pCedulaSocio, int pFacturaIndice )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            System.out.println( "No existe socio con esa cedula" );
            return;
        }
        s.pagarFactura( pFacturaIndice );

    }

    /**
     * Aumenta los fondos de un socio en la cantidad dada. <br>
     * <b>post: </b> Los fondos del socio aumentaron en el valor especificado.
     * @param pCedulaSocio La cedula del socio. pCedulaSocio != null && pCedulaSocio != "".
     * @param pValor Valor por el cual se desean aumentar los fondos. pValor >= 0.
     *   */
    public void aumentarFondosSocio( String pCedulaSocio, double pValor )
    {
        Socio s = buscarSocio( pCedulaSocio );
        if( s == null )
        {
            System.out.println( "No existe socio con esa cedula" );
            return;
        }
        s.aumentarFondos( pValor );
    }

    // -----------------------------------------------------------------
    // Metodos requeridos por el PDF
    // -----------------------------------------------------------------

    /**
     * Retorna el valor correspondiente al total de consumos del socio con la cedula dada.
     * Si no existe el socio, lanza una excepcion.
     * @param pCedula Cedula del socio.
     * @return Total de consumos del socio, o 0 si no tiene consumos.
     * @throws IllegalArgumentException Si no existe socio con esa cedula.
     */
    public double darTotalConsumosSocio( String pCedula )
    {
        Socio s = buscarSocio( pCedula );
        if( s == null )
        {
            throw new IllegalArgumentException( "No existe socio con la cedula: " + pCedula );
        }
        return s.darTotalConsumos( );
    }

    /**
     * Verifica si un socio puede ser eliminado.
     * @param pCedula Cedula del socio a verificar.
     * @return 0 si puede eliminarse, o codigo de error segun las condiciones.
     */
    public int sePuedeEliminarSocio( String pCedula )
    {
        Socio s = buscarSocio( pCedula );

        // Caso 1: Que no exista un socio con la cedula recibida
        if( s == null )
        {
            return 1;
        }

        return s.sePuedeEliminar( );
    }

    /**
     * Verifica si la cedula dada corresponde a un socio.
     * @param pCedula Cedula a verificar.
     * @return El socio al que pertenece la cedula, o null si no se encuentra.
     */
    public Socio buscarSocioOAutorizado( String pCedula )
    {
        // Primero buscar si es socio
        Socio socio = buscarSocio( pCedula );
        if( socio != null )
        {
            return socio;
        }

        // Nota: Para implementar completamente la verificacion de autorizados por cedula,
        // necesitariamos almacenar las cedulas de los autorizados, no solo sus nombres

        return null;
    }

    // -----------------------------------------------------------------
    // Metodos de Extension (ya existian)
    // -----------------------------------------------------------------

    /**
     * Extension 1.
     * @return Resultado extension 1.
     */
    public String metodo1( )
    {
        return "respuesta1";
    }

    /**
     * Extension 2.
     * @return Resultado extension 2.
     */
    public String metodo2( )
    {
        return "respuesta2";
    }
}
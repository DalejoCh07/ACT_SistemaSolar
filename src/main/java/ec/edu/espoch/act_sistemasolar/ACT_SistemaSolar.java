package ec.edu.espoch.act_sistemasolar;

/**
 *
 * @author daalc
 */
public class ACT_SistemaSolar {

    public static void main(String[] args) {
        Planeta planeta1=new Planeta();
        planeta1.diametro=148564;
        planeta1.distanciaMediaSol=145896585;
        planeta1.masa=1254875;
        planeta1.nombre="Salchipapa";
        planeta1.satelites=7;
        planeta1.volumen=78854;
        
     planeta1.imprimirDatos();
     planeta1.calcularDensidad();
     planeta1.determinarPlanetaExterior();
     planeta1.imprimirInfoPlaneta();
    }
}

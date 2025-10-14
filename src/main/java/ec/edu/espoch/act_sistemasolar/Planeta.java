package ec.edu.espoch.act_sistemasolar;

public class Planeta {
    //Atributos
    public String nombre;
    public int satelites;
    public double masa;
    public double volumen;
    public double diametro;
    public long distanciaMediaSol;
    //Métodos
   
    public void imprimirDatos(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Satelites: "+satelites);
        System.out.println("Masa: "+masa);
        System.out.println("Volumen: "+volumen);
        System.out.println("Diametro: "+diametro);
        System.out.println("Distancia media al sol: "+distanciaMediaSol);
    }
    
    public double calcularDensidad(){
        return masa/volumen;
    }
    
    public boolean determinarPlanetaExterior(){
        double distancia=149597870;
        boolean exterior=true;
        double limiteSuperior=3.4*distancia;
        double limiteInferior=2.1*distancia;
        if(distanciaMediaSol<=limiteInferior){
            exterior=true;
        }else{
            if(distanciaMediaSol>=limiteSuperior)
            exterior=false; 
        }
        return exterior;
    }
    
    public void imprimirInfoPlaneta(){
        double densidad=calcularDensidad();
        boolean exterior=determinarPlanetaExterior();
        System.out.println("Densidad: "+densidad);
        if(exterior=true){
            System.out.println("El planeta es interior");
        } else{
            System.out.println("El planeta es exterior");
        }
        
    }
    
}

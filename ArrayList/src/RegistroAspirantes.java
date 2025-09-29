
import java.util.ArrayList;
import java.util.Iterator;

public class RegistroAspirantes {
   
    private ArrayList listaAspirantes;
    private int ultimoFolio;

    //1) Crear
    public RegistroAspirantes(){
        listaAspirantes = new ArrayList();
        ultimoFolio = 0;
    }

    public ArrayList getListaAspirantes() {
        return listaAspirantes;
    }

    public void agregarAspirante(Aspirante aspirante){
        
        if(listaAspirantes.isEmpty()) {
           
            aspirante.setFolio(1);
            ultimoFolio = 1;
        } else {
            
            ultimoFolio++;
            aspirante.setFolio(ultimoFolio);
        }
        listaAspirantes.add(aspirante);
    }
    
    
    public void mostrarListaAspirantes() {
        
        //Forma 1 - Ciclo FOR/WHILE/DO-WHILE
        for(int i=0; i<listaAspirantes.size(); i++) {
            System.out.printf("Aspirante: %d -------------\n", (i+1));
            Aspirante a = (Aspirante)listaAspirantes.get(i);
            System.out.println("\tFolio: " + a.getFolio() + " - Nombre: " + a.getNombre());
        }
        
        
        
        //Forma 2 - A traves de un objeto ITERADOR (Iterator)
        System.out.println("-------Forma 2 - A traves de un objeto ITERADOR (Iterator)-----------");
        Iterator iterador = listaAspirantes.iterator();
        
        while(iterador.hasNext()) {
            Aspirante a = (Aspirante) iterador.next();
            System.out.println("Folio: " + a.getFolio() + " - Dirección: " + a.getDireccion());
        }
            


        
        //Forma 3
        System.out.println("-------Forma 3 - A traves de un FOR MEJORADO (Enhacement For)------");
        System.out.println("-------Tambien conocido como FOREACH ------");
        
        String numControles[] = {"S01", "S02", "S03"};
        for(String nc : numControles)
            System.out.println(nc);
        
        
        for(Object a : listaAspirantes) {
            Aspirante aspirante = (Aspirante)a;
            System.out.println("Folio: " + aspirante.getFolio() + " - Bachillerato: " + aspirante.getBachillerato());
        }
        
        //GENERICOS !!!!!!!!
    }
    

}
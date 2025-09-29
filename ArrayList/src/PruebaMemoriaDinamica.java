
class Perro{
    
}
public class PruebaMemoriaDinamica {

    public static void main(String[] args) {
        RegistroAspirantes ra = new RegistroAspirantes();

        
        ra.agregarAspirante(new Aspirante("Luke",
                                        "Skywalker",
                                        "-",
                                        (byte)50,
                "Aldeeran",
                "5678904321",
                "FB, X",
                "ISC, IM",
                "Prepa FGS",
                "FM"));
        ra.agregarAspirante(new Aspirante("Leia",
                                        "Organa",
                                        "-",
                                        (byte)48,
                "Aldeeran",
                "1234567890",
                "FB, IG",
                "ISC, IM",
                "Prepa FGS",
                "FM"));
        ra.agregarAspirante(new Aspirante("Han",
                                        "Solo",
                                        "-",
                                        (byte)52,
                "Corellia",
                "0987654321",
                "X, TW",
                "ISC",
                "Prepa Corellia",
                "FM"));
        
        //ra.agregarAspirante(new Perro());
        //ra.agregarAspirante(new Object());
        
        System.out.println(ra.getListaAspirantes());//muestra todos
        //moatrar con folio
        ra.mostrarListaAspirantes();
        
        
    }//main
}//class

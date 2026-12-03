public class HiloSumasRestas implements Runnable{

    private static int numero=1000;


    private String operacion;
    private int numveces;
    public HiloSumasRestas( int numveces ,  String operacion){
        this.numveces=numveces;
        this.operacion=operacion;
    }

    public int incrementar(int numveces){

        numero=numero+numveces;
         
         System.out.println("Ha incrementado hasta "+numero);
            
        return numero;
    }

    public int decrementar(int numveces){
        numero=numero-numveces; 
         System.out.println("Ha decrementado hasta "+numero ); 
            
        return numero ;


    }

    public void run(){
        if(operacion.equalsIgnoreCase("+")){
            incrementar(numveces);
            
          
        }else if(operacion.equalsIgnoreCase("-")){
            decrementar(numveces);
     
            
        }
        
    }
}
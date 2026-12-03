public class HiloParImpar implements Runnable{

    private  int tipo;



    public HiloParImpar( int tipo){
        this.tipo=tipo;
        
    }

    public  void generarMayor100Impares(){

        for(int i=101; i<=200 ;i++){
            if(i%2!=0){
                System.out.println("Generando numero impar :"+ i);
                try{
                Thread.sleep(1000);
                }catch(InterruptedException ie){}
               
            }
        }
            
       
    }

    public  void generarMenores100Pares(){
        for(int i=0; i<=100 ;i++){
            if(i%2==0){
                System.out.println("Generando numero par :"+ i);
                try{
                Thread.sleep(1000);
                }catch(InterruptedException ie){}
               
            }
        }
    }

    public void run(){
        if(tipo==2){
            
            generarMayor100Impares();
          
        }
        if(tipo==1)
        {
            generarMenores100Pares();
        }
        
    }
}

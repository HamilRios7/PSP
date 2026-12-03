public class HiloParImparEjecutar  {

    public static void main(String []arg){
    HiloParImpar hilo1= new HiloParImpar(1);
    Thread XX = new Thread(hilo1);
  

    HiloParImpar hilo2=new HiloParImpar(2);
    Thread YY = new Thread(hilo2);
   

        XX.start();
        YY.start();
       


    }
}

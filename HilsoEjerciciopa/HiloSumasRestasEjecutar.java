public class HiloSumasRestasEjecutar  {

    public static void main(String []arg){
    HiloSumasRestas hilo1= new HiloSumasRestas(100, "+");
    Thread t1 = new Thread(hilo1);
  

    HiloSumasRestas hilo2=new HiloSumasRestas(100,"-");
    Thread t2 = new Thread(hilo2);
   

    HiloSumasRestas hilo3= new HiloSumasRestas(1,"+");
    Thread t3 = new Thread(hilo3);

    HiloSumasRestas hilo4=new HiloSumasRestas(1,"-");
    Thread t4 = new Thread(hilo4);


        t1.start();
         try  
        {    
            t1.join();   
         
        }catch(Exception e){System.out.println(e);}   


        t2.start();
          try  
        {    
            
            t2.join();
      
        }catch(Exception e){System.out.println(e);}  

        t3.start();
          try  
        {    
            t3.join(); 
        }catch(Exception e){System.out.println(e);}  

        
        t4.start();
       
       


    }
}

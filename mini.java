import java.util.Scanner;
public class mini {
    public static void main(String[] args) {
        
       crear micuenta = new crear("rony",1600.80, 7440);
       micuenta.mostar();
       micuenta.depositar();
       micuenta.retirar();
    }
    
}
class crear 
{
String usuario ;
double saldo;
int numcuebta;
 public crear(String usuario, double saldo , int numcuebta){
    this.numcuebta= numcuebta;
    this .saldo= saldo;
    this . usuario= usuario;
}
public void mostar (){
System.out.println("cuenta creada ");
System.out.println("usuario : "+ usuario+"  saldo : "+saldo +" numero de cuenta :"+numcuebta );



}
public void depositar (){

     Scanner scanner = new Scanner(System.in);                                                                       
    System.out.println("monto a depositar ");
  double monto = scanner.nextDouble();
    saldo = saldo + monto;
    System.out.println(saldo +": salo actual");

}
public void retirar (){

Scanner scanner = new Scanner(System.in);                                                                       
    System.out.println("monto a retirar ? ");
  double monto2 = scanner.nextDouble();
  if (monto2 < saldo){


      saldo = saldo - monto2;
      System.out.println(saldo +": salo actual");
  }
  else {
    System.out.println("no se pude retirar un saldo mayor al de su cuenta");
  }

} 



}


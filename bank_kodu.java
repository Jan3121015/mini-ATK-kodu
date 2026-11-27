package bank;
import java.util.Scanner;
public class bank_kodu {

	public static void main(String[] args) {
	double bakiye=500;
	
	Scanner klavye=new Scanner(System.in); 
	int no=0;
	
	
while (no!=4) { 
	
    System.out.println("Bakiye görüntüle (1 basın):");
    System.out.println("Para yatır (2 basın):");
    System.out.println("Para çek (3 basın):");
	System.out.println("çıkış yap (4 basın):");
	  no=klavye.nextInt();
	  
switch (no) {
case 1 : System.out.println("Bakiye görüntüle: "+ bakiye);
break ;  



case 2 : System.out.println("yatırılmak istediğinz miktarı yazınız :");
double  ymiktar=klavye.nextDouble();
if (ymiktar<=0) {
	System.out.println("Geçersiz sayı girdiniz!");}
	else {
	System.out.println(ymiktar + "TL hesabınıza yatırıldı." );
bakiye= bakiye + ymiktar ;
         System.out.println("Yeni bakiyenizin :" + bakiye);
  System.out.println(ymiktar + "TL hesabınıza yatırıldı." );
}
break ;



case 3 :System.out.println("  Çekmek istediğinz miktarı yazınız:"); 
      double cmiktar=klavye.nextDouble();
      if (cmiktar<=0) { System.out.println("Geçersiz sayı girdiniz!"); }
      else { 
      
if (cmiktar>bakiye) {
	System.out.println("yeterli para bulunmuyor hesabınızda.");
}else { bakiye = bakiye - cmiktar;
		System.out.println(cmiktar+"TL Başarıyla çektiniz.");
        System.out.println("Kalan bakiyeniz:" + bakiye);	
} }break ;

case 4 : System.out.println("Başarıyla hesaptan çıktınız!");}}}}


	
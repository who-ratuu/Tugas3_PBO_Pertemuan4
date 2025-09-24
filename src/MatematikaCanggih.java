public class MatematikaCanggih extends Matematika {
 String nim;
 String nama;

 MatematikaCanggih(String nim, String nama){
  this.nim=nim;
  this.nama=nama;
 }

 double perkalian(double a, double b){
  return a*b;
 }

 double pembagian(double a, double b){
  return a/b;
 }

 double modulus(double a, double b){
  return a%b;
 }
}

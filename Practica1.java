import java.util.Scanner;

public class Practica1 {
    public static void main(String[] args){

    //Instancia de variables y métodos
    Scanner sc = new Scanner(System.in);
    Practica1 p = new Practica1();

    System.out.println("Bienvenido a la Practica 1");
    //Llamada al método menu
    p.menu(0, sc);
    //p.ejercicio2(7);
    //p.ejercicio3(10, 2);
    }

    
    public void menu(int op, Scanner sc){ 
        int var; 
        do{
             //Menu de opciones
            System.out.println("======================================================================");
            System.out.println("            MENU DE OPCIONES");
            System.out.println("1. Tabla de multiplicar");
            System.out.println("2. Verifica si un numero es primo");
            System.out.println("3. Cantidad de numeros pares e impares");
            System.out.println("4. Divisores de un numero");
            System.out.println("0. Salir");
            System.out.println("======================================================================");
             System.out.println("Por favor, seleccione el ejercicio que desea ejecutar:");
            op = sc.nextInt(); 
            switch(op){
                    case 1:
                        System.out.println("----------------------------------------------------------------------");
                        System.out.println("Ingrese la tabla de multiplicar que desea ver:");
                        int n = sc.nextInt();

                        // Validación para que el número sea mayor a 1
                        validacion(n, sc); 

                        // Llamada al método ejercicio1
                        ejercicio1(n);

                        break;  
                    case 2:
                        System.out.println("----------------------------------------------------------------------");
                        System.out.println("Ingrese el numero que desea verificar");
                        int num = sc.nextInt();
                        
                        validacion(num, sc);

                        ejercicio2(num);

                        break;
                    case 3:
                        System.out.println("----------------------------------------------------------------------");
                        System.out.println("Ingrese el primer numero:");
                        int num1 = sc.nextInt();
                        System.out.println("Ingrese el segundo numero:");
                        int num2 = sc.nextInt();
                         
                        ejercicio3(num1, num2);
                        break;
                    case 4:
                        System.out.println("----------------------------------------------------------------------");
                        System.out.println("Ingrese el numero para ver sus divisores:");
                        int num3 = sc.nextInt();
                        validacionMayorCero(num3, sc);
                        ejercicio4(num3);
                        break;
                    default:
                        System.out.println("Saliendo del programa. ;)"); 
                        break;
                    }
            if (op != 0) {
            System.out.println("----------------------------------------------------------------------");
            System.out.println("¿Desea volver al menú o salir? Volver al menu(1), Salir(0) ");
            System.out.println("----------------------------------------------------------------------");
            var = sc.nextInt();
            validacion2(var, sc);
            if (var == 0) {
                System.out.println("Saliendo del programa.");
                break;
            }
        }     
        }while(op != 0);
    }
    
    //Creacion de metodos para el switch
    //Metodo 1 - Tabla de multiplicar
    public void ejercicio1(int n){
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Tabla del " + n + ":");
        for(int i = 1; i<=10 ; i++){ 
            System.out.println(n + " * " + i + " = " + (n * i));
        } 
    }

    //Metodo 2 - Verifica si un numero es primo
    public void ejercicio2(int num){
        System.out.println("----------------------------------------------------------------------");
        boolean bool = false;

        for(int i = 2; i<=num; i++){
            //System.out.println(bool);
            if(num % i == 1){
                System.out.println("El numero " + num + " es primo.");
                //System.out.println(bool);
                bool = true;  
                break; 
            }else {
                System.out.println("El numero " + num + " no es primo.");
                //System.out.println(bool);
                bool = true;  
                break;
            }
        }
    }

    public void ejercicio3(int num1, int num2){
        System.out.println("----------------------------------------------------------------------");
        int result = 0 , result2 = 0;
        if(num1 > num2){
            for(int i = num2; i<= num1; i++){
                if(i % 2 == 0){
                    result ++;
                }else{
                    result2 ++;
                }
            }
            System.out.println("La cantidad de numeros pares es: " + result);
            System.out.println("La cantidad de numeros impares es: " + result2);
        }else if(num1 < num2){
            for(int i = num1; i<= num2; i++){
                if(i % 2 == 0){
                    result ++;
                }else{
                    result2 ++;
                }
            }
            System.out.println("La cantidad de numeros pares es: " + result);
            System.out.println("La cantidad de numeros impares es: " + result2);
        }  
    }
    public void ejercicio4(int num1){
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Los divisores de " + num1 + " son: ");
        for(int i = 1 ; i <= num1; i++){
            if(num1 % i == 0){
                System.out.print(i + ",");   
            }
        } 
            System.out.println(" ");
    }
    
    //Validaciones para que el numero sea mayor a 1
    public void validacion(int n, Scanner sc){
        while(n < 1 || n == 1){
            System.out.println("Por favor ingrese un numero que sea mayor a 1");
            n = sc.nextInt();
        }
    }

    public void validacionMayorCero(int n, Scanner sc){
        while(n < 0 || n == 0){
            System.out.println("Por favor ingrese un numero que sea mayor a 0");
            n = sc.nextInt();
        }
    }

    public void validacion2(int n, Scanner sc){
        if(n == 1){
            System.out.println("Regresando al menu.");
            menu(0, sc);
        }else if(n != 1){
            System.out.println(">()");
        }
    }
    
}

  
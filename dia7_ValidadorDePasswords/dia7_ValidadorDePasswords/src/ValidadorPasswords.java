import java.util.Scanner;

public class ValidadorPasswords {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("----------Validador de Passwords----------");
            System.out.println("Introduce una password para validarla: ");
            String password = teclado.nextLine();

            validarContrasena(password);

            System.out.println("\n ¿Desea validar otra password? (s/n)");
            String respuesta = teclado.nextLine();
            continuar = respuesta.equalsIgnoreCase("s");
        }
        teclado.close();
        System.out.println("Gracias por usar el Validador de Passwords. ¡Hasta luego!");
    }

    // Método para validar la contraseña
    public static void validarContrasena(String password) {
        boolean mayusOK = contieneMayus(password);
        boolean minusOK = contieneMinus(password);
        boolean numeroOK = contieneNumero(password);
        boolean longitudOK = password.length() >= 8;
        boolean caracterEspecialOK = contieneCaracterEspecial(password);

        System.out.println("\nResultados de la validación: ");
        System.out.println("Contiene al menos una letra mayúscula: " + (mayusOK ? "Sí" : "No"));
        System.out.println("Contiene al menos una letra minúscula: " + (minusOK ? "Sí" : "No"));
        System.out.println("Contiene al menos un número: " + (numeroOK ? "Sí" : "No"));
        System.out.println("Longitud mínima de 8 caracteres: " + (longitudOK ? "Sí" : "No"));
        System.out.println("Contiene al menos un carácter especial: " + (caracterEspecialOK ? "Sí" : "No"));

        int puntos = 0;
        if (mayusOK) puntos++;
        if (minusOK) puntos++;
        if (numeroOK) puntos++;
        if (longitudOK) puntos++;
        if (caracterEspecialOK) puntos++;

        if (puntos == 5) {
            System.out.println ("\n¡La Contraseña es segura!");
        } else if (puntos >= 3){
            System.out.println("\nLa contraseña es aceptable.");
        } else {
            System.out.println("\nLa contraseña es débil. Intenta mejorarla.");
        }
}

//Metodos auxiliares

    public static boolean contieneMayus(String texto) {
    for (char c : texto.toCharArray()) {
        if (Character.isUpperCase(c)) {
            return true;
        } 
    }
    return false;
    }

    public static boolean contieneMinus(String texto) {
        for (char c : texto.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            } 
        }   
        return false;
    }
        
    public static boolean contieneNumero(String texto) {
        for (char c: texto.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            } 
        }
        return false;
    }

    public static boolean contieneCaracterEspecial(String texto) {
        String simbolos = "!@#$%^&*()-+?¿=~[]{}<>;:,._";
        for (char c : texto.toCharArray()) {
            if (simbolos.contains(String.valueOf(c))) {
                return true;
            } 
        }
        return false;
    }
}
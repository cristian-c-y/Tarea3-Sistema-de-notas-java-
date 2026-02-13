import javax.swing.*;
void main() {

    /* Le pide al usuario ingresar la cantdad de notas que necesite */
    int cantidadNotas = Integer.parseInt( JOptionPane.showInputDialog
                        (null, "ingrese el numero de notas"));

    /* hace el arreglo con los espacios que el usuario pidio y le pide que agregue cada nota */
    double[] notas= new double[cantidadNotas];

        for (int i = 0; i < notas.length; i++) {
            notas[i] = Double.parseDouble
            (JOptionPane.showInputDialog(null,"ingrese la nota # " + (i + 1)));
    }

    String mensaje = "Las notas ingresadas son:\n";
        for (double nota : notas) {
            mensaje += nota + "\n";
    }
    JOptionPane.showMessageDialog(null, mensaje);


/* este es el metodo burbuja que ayuda a organizar el arreglo
   comparando numeros vecinos he intercambiadolos */

    for (int i = 0; i < notas.length; i++) {
        for (int j = 0; j < notas.length -i -1; j++) {
            if (notas[j] > notas[j+1]){
                double temp = notas[j];
                notas[j] = notas[j+1];
                notas[j +1] = temp;
            }
        }
    }

    double definitiva = calcularNotaFinal(notas);
        JOptionPane.showMessageDialog(null,"la nota definitiva es: " + definitiva);

    double mayor = calcularNotaMayor(notas);
    JOptionPane.showMessageDialog(null,"la nota mayor es: " + mayor);

    double menor = calcularNotaMenor(notas);
    JOptionPane.showMessageDialog(null,"la nota menor es: " + menor);

    double ganadas = calcularNotasGanadas(notas, definitiva);
    JOptionPane.showMessageDialog(null,"las notas ganadas en total son: " + ganadas);

    String resumen = "--- Resumen de notas --- \n";

    resumen += "Notas ordenadas \n";
        for (double nota : notas) {
            resumen += nota + "\n";
        }

        resumen += "\n promedio = " + definitiva;
        resumen += "\n Nota Mayor = " + mayor;
        resumen += "\n Nota menor = " + menor;
        resumen += "\n Notas ganadas = " + ganadas;

    JOptionPane.showMessageDialog(null, resumen);
}



/**
 * Este metodo calcula cual es la nota final del usuario
 * @param notas
 * @return
 */
public static double calcularNotaFinal(double[] notas){
    double notaFinal=0;
    double suma =0;

    for (int i = 0; i < notas.length; i++) {
        suma += notas[i];
    }
    notaFinal = suma/notas.length;
    return notaFinal;
}

/**
 * Este metodo calcula la mota mayor que tuvo el usuario
 * @param notas
 * @return
 */
public static double calcularNotaMayor(double[] notas){
    double notaMayor = 0;

    for (int i = 0; i < notas.length; i++) {
        if (notas[i] > notaMayor){
            notaMayor= notas[i];
        }
    }

    return notaMayor;
}

/**
 * Este metodo calcula la mota menor que tuvo el usuario
 * @param notas
 * @return
 */
public static double calcularNotaMenor(double[] notas){
    double notaMenor = 5;

    for (int i = 0; i < notas.length; i++) {
        if (notas[i] < notaMenor){
            notaMenor= notas[i];
        }
    }

    return notaMenor;
}

/**
 * este metodo da la cantidad de notas ganadas
 * @param notas
 * @param promedio
 * @return
 */
public static double calcularNotasGanadas(double[] notas, double promedio){
    double contador=0;

    for (int i = 0; i < notas.length; i++) {
        if (i >= promedio){
           contador ++;
        }
    }
    return contador;
}

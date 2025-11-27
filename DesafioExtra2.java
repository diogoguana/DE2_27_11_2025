import javax.swing.JOptionPane;

public class DesafioExtra2 {
    public static void main(String[] args) {

        int limitemaximo = (int) Float.parseFloat(JOptionPane.showInputDialog(null, "Ingresar el límite máximo de productos del día: "));
        int limiteescalar = 0;

        float totalFinal = 0f;

        String[] dias = { "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo" };
        String Opcion = (String) JOptionPane.showInputDialog(null,
                "Seleecione un día", "Opciones",JOptionPane.QUESTION_MESSAGE,null, dias,dias[0]);

        while (limiteescalar < limitemaximo) {
            JOptionPane.showMessageDialog(null, "Producto " + (limiteescalar + 1) );

            String nombre = JOptionPane.showInputDialog(null, "Ingrese el nombre del producto: ");
            float precioBase;
            do {
                precioBase= Float.parseFloat(JOptionPane.showInputDialog(null, "Ingrese el precio del producto: "));
            } while (precioBase < 0);

            JOptionPane.showMessageDialog(null, "Nombre: " + nombre + "\nPrecio: " + precioBase,"Producto ingresado:",JOptionPane.PLAIN_MESSAGE);

            totalFinal += precioBase;

            limiteescalar++;
        }

        JOptionPane.showMessageDialog(null, "Cantidad total de productos ingresados: " + limitemaximo + "\nTotal recaudado en el dia: " + totalFinal,"=== RESUMEN DEL DÍA ===",JOptionPane.INFORMATION_MESSAGE);
    }
}
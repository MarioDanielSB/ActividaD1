package Actividad;

public class Videojuego {

    private String titulo;
    private double precio;
    private int copias;
    private String estado; // DISPONIBLE, AGOTADO, DESCONTINUADO
    private boolean enOferta;
    private double porcentajeDescuento;

    public Videojuego(String titulo, double precio, int copias) {
        this.titulo = titulo;

        if (precio < 0) {
            throw new IllegalArgumentException("Precio inválido");
        }
        this.precio = precio;

        if (copias < 0) {
            throw new IllegalArgumentException("Copias inválidas");
        }
        this.copias = copias;

        this.estado = "DISPONIBLE";
        this.enOferta = false;
        this.porcentajeDescuento = 0;
    }

    public void activarOferta(double porcentaje) {
        if (porcentaje < 0.05 || porcentaje > 0.70) {
            throw new IllegalArgumentException("Descuento inválido");
        }
        this.enOferta = true;
        this.porcentajeDescuento = porcentaje;
    }

    public double getPrecioFinal() {
        if (enOferta) {
            return precio - (precio * porcentajeDescuento);
        }
        return precio;
    }

    public void vender() {
        if (estado.equals("DESCONTINUADO")) {
            System.out.println("No se puede vender");
            return;
        }

        if (copias > 0) {
            copias--;
        }

        if (copias == 0) {
            estado = "AGOTADO";
        }
    }

    public void descontinuar() {
        estado = "DESCONTINUADO";
    }


    public String getTitulo() {
        return titulo;
    }

    public int getCopias() {
        return copias;
    }

    public String getEstado() {
        return estado;
    }
}

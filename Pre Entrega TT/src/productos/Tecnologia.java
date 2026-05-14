package productos;
public class Tecnologia extends Productos {
    private String tamañoPantalla;
    private String procesador;
    private String memoriaRAM;
    private String almacenamiento;

    public Tecnologia(String nombre, double precio, int cantidadStock,int categoriaProducto, String tamañoPantalla, String procesador, String memoriaRAM, String almacenamiento) {
        super(nombre, precio, cantidadStock,categoriaProducto);
        this.tamañoPantalla = tamañoPantalla;
        this.procesador = procesador;
        this.memoriaRAM = memoriaRAM;
        this.almacenamiento = almacenamiento;
    }
    public String getTamañoPantalla() {
        return tamañoPantalla;
    }   
    public String getProcesador() {
        return procesador;
    }
    public String getMemoriaRAM() {
        return memoriaRAM;
    }
    public String getAlmacenamiento() {
        return almacenamiento;
    }
    public void setTamañoPantalla(String tamañoPantalla) {
        this.tamañoPantalla = tamañoPantalla;
    }
    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }
    public  void setMemoriaRAM(String memoriaRAM) {
        this.memoriaRAM = memoriaRAM;
    }
    public void setAlmacenamiento(String almacenamiento) {
        this.almacenamiento = almacenamiento;
    }
    @Override
    public String toString() {
        return super.toString() +
                "| TamañoPantalla:" + tamañoPantalla  +
                "| Procesador:" + procesador +
                "| MemoriaRAM:" + memoriaRAM + 
                "| Almacenamiento:" + almacenamiento  ;
    }   
    
}

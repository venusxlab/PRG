public class Inventario {

    //Se define como mascotas y podemos guardar cualquier tipo de animales ahi dentro
    private Mascotas [] inventario = new Mascotas[10];
    private int numMascotas;

    private String nombre;

    //Constructor solo con el nombre
    public Inventario(String nombre) {
        this.nombre = nombre;
        this.numMascotas = 0;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Mascotas getMascotasByNombre(){
        if (this.numMascotas >0){
            for (int i = 0; i < numMascotas; i++) {
                if(this.inventario[i].nombre.equalsIgnoreCase(nombre)){
                    return this.inventario[i];
                }
            }
        }
        return null;
    }

    public String getInfoInventario(){
        StringBuilder s = new StringBuilder();
        if (this.numMascotas >0){
            for (int i = 0; i < numMascotas; i++) {
                s.append(this.inventario[i].muestra()).append("\n");
            }
        }
        return s.toString();
    }

}

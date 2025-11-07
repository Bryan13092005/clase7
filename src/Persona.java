public class Persona {
    String cedula,nombre;
    int edad;

    public Persona(String cedula,String nombre,int edad){
        this.edad=edad;
        this.nombre=nombre;
        this.cedula=cedula;
    }

    public String imprimir(){
        return  "DATOS PERSONALES\n"+
                "cedula= " + cedula + '\n' +
                "nombre= " + nombre + '\n' +
                "edad= " + edad;
    }
}
    class Estudiante extends Persona{
        String codigo;
        public Estudiante(String cedula,String nombre,int edad,String codigo){
            super(cedula,nombre,edad);
            this.codigo=codigo;
        }

        //@Override
        public String imprimir() {
            return super.imprimir()+"\ncodigo= "+codigo;
        }
    }

    class Docente extends Persona{
        String materias;
        public Docente(String nombre,String cedula,String materias,int edad){
            super(cedula,nombre,edad);
            this.materias=materias;
        }

        //@Override
        public String imprimir() {
                return super.imprimir()+"\nmaterias= "+materias;
        }
    }

    class Administracion{

    }
public class Main {
    public static void main(String[] args){
        Estudiante e1=new Estudiante("1753655172","Bryan Salvador",21,"BS212");
        Docente d1=new Docente("Carlos Puente","1703365278","Fisica",30);
        System.out.println(e1.imprimir());
        System.out.println(d1.imprimir());
    }
}
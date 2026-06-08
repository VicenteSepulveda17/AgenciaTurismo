import Exceptions.RutInvalidoException;
import model.Direccion;
import model.GuiaTuristico;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Direccion direccion;
    String nombre;
    String rut;
    String telefono;
    int aniosexperiencia;
    String especialidad;


    Direccion direccion1 = new Direccion(
            "Av Costanera",
            "Llanquihue",
            123
    );

    GuiaTuristico guia1 = new GuiaTuristico(
            direccion1,
            "Pedro Gonzalez",
            "12.345.678-8",
            "+56 9 1234 5678",
            8,
            "Turismo Aventura"
    );

    GuiaTuristico guia2 = new GuiaTuristico(
            direccion1,
            "Carlos Campos",
            "14.543.678-4",
            "+56 9 8765 4321",
            5,
            "Turismo Aventura"
    );

    GuiaTuristico guia3 = new GuiaTuristico(
            direccion1,
            "Leonel Sanchez",
            "11.444.555-6",
            "+56 9 3344 5566",
            7,
            "Turismo Aventura"
    );

    System.out.println("----Guia 1----");
    System.out.println(guia1);

    System.out.println();

    System.out.println("----Guia 2----");
    System.out.println(guia2);

    System.out.println();

    System.out.println("----Guia 3----");
    System.out.println(guia3);

    try {

        guia1.setRut("");

    } catch (RutInvalidoException e) {

        System.out.println("\nERROR DETECTADO:");
        System.out.println(e.getMessage());

    }

}


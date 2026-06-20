import java.io.*;
import java.util.ArrayList;

public class ArchivoEstudiante {

    private final String archivo = "estudiantes.txt";

    public void crear(Estudiante e) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(archivo, true))) {

            bw.write(e.getCodigo() + ";"
                    + e.getNombre() + ";"
                    + e.getCarrera());

            bw.newLine();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public Estudiante buscar(String codigo) {

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String datos[] = linea.split(";");

                if (datos[0].equals(codigo)) {

                    return new Estudiante(
                            datos[0],
                            datos[1],
                            datos[2]
                    );
                }
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }

        return null;
    }

    public void actualizar(Estudiante nuevo) {

        ArrayList<String> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String datos[] = linea.split(";");

                if (datos[0].equals(nuevo.getCodigo())) {

                    lista.add(
                            nuevo.getCodigo() + ";"
                            + nuevo.getNombre() + ";"
                            + nuevo.getCarrera()
                    );

                } else {

                    lista.add(linea);
                }
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }

        guardarLista(lista);
    }

    public void eliminar(String codigo) {

        ArrayList<String> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String datos[] = linea.split(";");

                if (!datos[0].equals(codigo)) {
                    lista.add(linea);
                }
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }

        guardarLista(lista);
    }

    private void guardarLista(ArrayList<String> lista) {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(archivo))) {

            for (String s : lista) {
                bw.write(s);
                bw.newLine();
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
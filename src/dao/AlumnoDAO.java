package dao;

import java.util.List;

public interface AlumnoDAO {
    void insertar(ui.AlumnoGUI alumno);ui.AlumnoGUI buscarPorCarnet(String carnet);
    List<ui.AlumnoGUI> listarPorSeccion(int seccionId);
    void eliminar(String carnet);
}
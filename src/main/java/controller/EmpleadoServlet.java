package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Empleado;
import model.Departamento;
import utils.HibernateUtil;

@WebServlet("/EmpleadoServlet")
public class EmpleadoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "delete":
                deleteEmpleado(request, response);
                break;
            case "edit":
                mostrarFormularioEditar(request, response);
                break;
            default:
                listData(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addEmpleado(request, response);
        } else if ("delete".equals(action)) {
            deleteEmpleado(request, response);
        } else if ("actualizar".equals(action)) {
            updateEmpleado(request, response);
        } else {
            listData(request, response);
        }
    }

    private void addEmpleado(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nombre = request.getParameter("nombre");
        String direccion = request.getParameter("direccion");
        String telefono = request.getParameter("telefono");
        Long deptoId = Long.parseLong(request.getParameter("departamento"));

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Departamento d = session.get(Departamento.class, deptoId);

        Empleado e = new Empleado();
        e.setNombre(nombre);
        e.setDireccion(direccion);
        e.setTelefono(telefono);
        e.setDepartamento(d);

        session.save(e);
        tx.commit();
        session.close();

        response.sendRedirect("EmpleadoServlet");
    }

    private void deleteEmpleado(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Empleado e = session.get(Empleado.class, id);
        if (e != null) {
            session.delete(e);
        }

        tx.commit();
        session.close();

        response.sendRedirect("EmpleadoServlet");
    }

    private void updateEmpleado(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String direccion = request.getParameter("direccion");
        String telefono = request.getParameter("telefono");
        Long deptoId = Long.parseLong(request.getParameter("departamento"));

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Empleado e = session.get(Empleado.class, id);
        Departamento d = session.get(Departamento.class, deptoId);

        if (e != null && d != null) {
            e.setNombre(nombre);
            e.setDireccion(direccion);
            e.setTelefono(telefono);
            e.setDepartamento(d);

            session.update(e);
            tx.commit();
        }

        session.close();
        response.sendRedirect("EmpleadoServlet");
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));

        Session session = HibernateUtil.getSessionFactory().openSession();
        Empleado e = session.get(Empleado.class, id);
        List<Departamento> departamentos = session.createQuery("from Departamento", Departamento.class).list();
        session.close();

        request.setAttribute("empleado", e);
        request.setAttribute("departamentos", departamentos);
        request.getRequestDispatcher("editEmpleado.jsp").forward(request, response);
    }

    private void listData(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Empleado> empleados = session.createQuery("from Empleado", Empleado.class).list();
        List<Departamento> departamentos = session.createQuery("from Departamento", Departamento.class).list();
        session.close();

        request.setAttribute("empleados", empleados);
        request.setAttribute("departamentos", departamentos);

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}

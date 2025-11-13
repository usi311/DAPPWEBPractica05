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

import model.Departamento;
import utils.HibernateUtil;

@WebServlet("/DepartamentoServlet")
public class DepartamentoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "delete":
                deleteDepartamento(request, response);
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
            addDepartamento(request, response);
        } else if ("delete".equals(action)) {
            deleteDepartamento(request, response);
        } else if ("actualizar".equals(action)) {
            updateDepartamento(request, response);
        } else {
            listData(request, response);
        }
    }

    private void addDepartamento(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String nombre = request.getParameter("nombre");

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Departamento d = new Departamento();
        d.setNombre(nombre);

        session.save(d);
        tx.commit();
        session.close();

        response.sendRedirect("DepartamentoServlet");
    }

    private void deleteDepartamento(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Departamento d = session.get(Departamento.class, id);
        if (d != null) {
            session.delete(d);
        }

        tx.commit();
        session.close();

        response.sendRedirect("DepartamentoServlet");
    }

    private void updateDepartamento(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        String nombre = request.getParameter("nombre");

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Departamento d = session.get(Departamento.class, id);
        if (d != null) {
            d.setNombre(nombre);
            session.update(d);
            tx.commit();
        }

        session.close();
        response.sendRedirect("DepartamentoServlet");
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));

        Session session = HibernateUtil.getSessionFactory().openSession();
        Departamento d = session.get(Departamento.class, id);
        session.close();

        request.setAttribute("departamento", d);
        request.getRequestDispatcher("editDepartamento.jsp").forward(request, response);
    }

    private void listData(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Departamento> departamentos = session.createQuery("from Departamento", Departamento.class).list();
        session.close();

        request.setAttribute("departamentos", departamentos);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}

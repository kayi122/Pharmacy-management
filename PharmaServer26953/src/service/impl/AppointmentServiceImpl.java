package service.impl;

import dao.AppointmentDao;
import model.AppointmentModel;
import service.AppointmentService;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.List;

public class AppointmentServiceImpl extends UnicastRemoteObject implements AppointmentService {
    private AppointmentDao appointmentDao;
    
    public AppointmentServiceImpl() throws RemoteException {
        super();
        this.appointmentDao = new AppointmentDao();
    }
    
    @Override
    public boolean saveAppointment(AppointmentModel appointment) throws RemoteException {
        try {
            return appointmentDao.saveAppointment(appointment);
        } catch (Exception e) {
            throw new RemoteException("Error saving appointment", e);
        }
    }
    
    @Override
    public boolean updateAppointment(AppointmentModel appointment) throws RemoteException {
        try {
            return appointmentDao.updateAppointment(appointment);
        } catch (Exception e) {
            throw new RemoteException("Error updating appointment", e);
        }
    }
    
    @Override
    public boolean deleteAppointment(int appointmentId) throws RemoteException {
        try {
            return appointmentDao.deleteAppointment(appointmentId);
        } catch (Exception e) {
            throw new RemoteException("Error deleting appointment", e);
        }
    }
    
    @Override
    public AppointmentModel getAppointmentById(int appointmentId) throws RemoteException {
        try {
            return appointmentDao.getAppointmentById(appointmentId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving appointment", e);
        }
    }
    
    @Override
    public List<AppointmentModel> getAllAppointments() throws RemoteException {
        try {
            return appointmentDao.getAllAppointments();
        } catch (Exception e) {
            throw new RemoteException("Error retrieving all appointments", e);
        }
    }
    
    @Override
    public List<AppointmentModel> getAppointmentsByPatient(int patientId) throws RemoteException {
        try {
            return appointmentDao.getAppointmentsByPatient(patientId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving appointments by patient", e);
        }
    }
    
    @Override
    public List<AppointmentModel> getAppointmentsByDoctor(int doctorId) throws RemoteException {
        try {
            return appointmentDao.getAppointmentsByDoctor(doctorId);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving appointments by doctor", e);
        }
    }
    
    @Override
    public List<AppointmentModel> getAppointmentsByDate(String date) throws RemoteException {
        try {
            return appointmentDao.getAppointmentsByDate(date);
        } catch (Exception e) {
            throw new RemoteException("Error retrieving appointments by date", e);
        }
    }
}
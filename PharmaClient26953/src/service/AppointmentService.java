package service;

import model.AppointmentModel;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface AppointmentService extends Remote {
    boolean saveAppointment(AppointmentModel appointment) throws RemoteException;
    boolean updateAppointment(AppointmentModel appointment) throws RemoteException;
    boolean deleteAppointment(int appointmentId) throws RemoteException;
    AppointmentModel getAppointmentById(int appointmentId) throws RemoteException;
    List<AppointmentModel> getAllAppointments() throws RemoteException;
    List<AppointmentModel> getAppointmentsByPatient(int patientId) throws RemoteException;
    List<AppointmentModel> getAppointmentsByDoctor(int doctorId) throws RemoteException;
    List<AppointmentModel> getAppointmentsByDate(String date) throws RemoteException;
}

package service;

import model.DoctorModel;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface DoctorService extends Remote {
    boolean saveDoctor(DoctorModel doctor) throws RemoteException;
    boolean updateDoctor(DoctorModel doctor) throws RemoteException;
    boolean deleteDoctor(int doctorId) throws RemoteException;
    DoctorModel getDoctorById(int doctorId) throws RemoteException;
    List<DoctorModel> getAllDoctors() throws RemoteException;
    List<DoctorModel> getDoctorsBySpecialization(String specialization) throws RemoteException;
}
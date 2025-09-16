package service;

import model.CompanyModel;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface CompanyService extends Remote {
    boolean saveCompany(CompanyModel company) throws RemoteException;
    boolean updateCompany(CompanyModel company) throws RemoteException;
    boolean deleteCompany(int companyId) throws RemoteException;
    CompanyModel getCompanyById(int companyId) throws RemoteException;
    List<CompanyModel> getAllCompanies() throws RemoteException;
    List<CompanyModel> searchCompaniesByName(String name) throws RemoteException;
}
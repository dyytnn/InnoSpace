/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BUS;

import DAO.WorkspaceDAO;
import DTO.Workspace;

import java.util.ArrayList;

/**
 *
 */
public class WorkspaceBUS {
    private ArrayList<Workspace> listWorkspace = new ArrayList<>();
    public WorkspaceBUS() {
        this.listWorkspace = WorkspaceDAO.getInstance().selectAll();
    }

    public ArrayList<Workspace> getAll(){
        return this.listWorkspace;
    }

    public boolean add(Workspace apartment){
        boolean check = WorkspaceDAO.getInstance().insert(apartment)!=0;
        if (check){
            this.listWorkspace.add(apartment);
        }
        return check;
    }

    public boolean delete(Workspace apartment){
        boolean check = WorkspaceDAO.getInstance().delete(apartment.getWorkspaceID())!=0;
        if (check){
            this.listWorkspace.remove(apartment);
        }
        return check;
    }

    public boolean update(Workspace apartment){
        boolean check = WorkspaceDAO.getInstance().update(apartment)!=0;
        if (check){
            this.listWorkspace.set(getIndexByWorkspaceID(apartment.getWorkspaceID()), apartment);
        }
        return check;
    }

    public int getIndexByWorkspaceID(String workspaceID){
        int i=0;
        int vitri=-1;
        while (i < this.listWorkspace.size() && vitri == -1){
            if (listWorkspace.get(i).getWorkspaceID().equals(workspaceID)){
                vitri = i;
            } else {
                i++;
            }
        }
        return vitri;
    }

    public ArrayList<Workspace> getWorkspaceByFacilityID(String facilityID){
        ArrayList<Workspace> apartments = new ArrayList<>();
        WorkspaceBUS apartmentBUS = new WorkspaceBUS();
        for (Workspace apartment : apartmentBUS.getAll()) {
            if (apartment.getFacilityID().equals(facilityID)){
                apartments.add(apartment);
            }
        }

        return apartments;
    }

    public ArrayList<Workspace> searchWorkspaces(String keyword, String spaceManagerID) {
        return WorkspaceDAO.getInstance().search(keyword, spaceManagerID);
    }
}

package eredua.bean;

import java.io.Serializable;
import java.sql.Date;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Named;

@Named("home")
@ApplicationScoped	
public class HomeBean implements Serializable {
	
	BLFacade facadeBL=FacadeBean.getBusinessLogic();

	
	public String createEraman() {
		return "create";
	}
	
	public String queryEraman() {
		return "query";
	}

	/*
	public String egiaztatu() {
		if (izena.length()!=pasahitza.length()){
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage("Errorea: izenaren eta pasahitzaren luzera desberdinak dira."));
			return null;
		}
		if (izena.equals("pirata"))
			return "error";
		else
			return "ok";
	}
	
	public void onDateSelect(SelectEvent event) {
		FacesContext.getCurrentInstance().addMessage(null,
		 new FacesMessage("Data aukeratua: "+event.getObject()));
	}
	
	public ridesBean() {
	}
	
	
	public void onEventSelect(SelectEvent event) {
		this.mota=(ErabiltzailearenMota)event.getObject();
		// Egia esan, selection="#{login.mota}" atributuarekin ere lortzen da
		FacesContext.getCurrentInstance().addMessage("nireForm:mezuak",
		 new FacesMessage("Erabiltzailearen mota (taula):"+mota.getKodea()+"/"+mota.getErabMota()));}
		 */
}

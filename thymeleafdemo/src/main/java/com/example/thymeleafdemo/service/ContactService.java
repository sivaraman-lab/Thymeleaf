package com.example.thymeleafdemo.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.thymeleafdemo.constants.ThymeleafConstants;
import com.example.thymeleafdemo.model.Contact;
import com.example.thymeleafdemo.repository.ContactRepository;


@Service
public class ContactService {
	
	private static Logger log= LoggerFactory.getLogger(ContactService.class);
	
	@Autowired
	private ContactRepository contactRepository;
	
	
	public boolean saveMessageDetails(Contact contact) {
		
		
		boolean isSaved=false;
		
		contact.setStatus(ThymeleafConstants.OPEN);
		Contact result= contactRepository.save(contact);
		log.info(result.toString());
		if(null != result && result.getContactId()>0) {
			isSaved=true;
		}
		return isSaved;
		
	}
	
	
	public List<Contact> displayOpenContacts(){
		
		
		List<Contact> contacts= contactRepository.findByStatus(ThymeleafConstants.OPEN);
		
		return contacts;
		
	}
	
	public boolean updateMsgStatus(int id) {
		
		boolean isUpdated=false;
		
		Optional<Contact> result=	contactRepository.findById(id);
		
		result.ifPresent(contact->{
			contact.setStatus(ThymeleafConstants.CLOSE);
		});
		
		Contact savedResult= contactRepository.save(result.get());
		
		if(null != savedResult && savedResult.getUpdatedBy() !=null ) {
			isUpdated=true;
		}
		return isUpdated;
		
	}

}

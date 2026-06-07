package in.sp.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Contact;
import in.sp.main.repository.ContactRepository;
@Service
public class ContactServiceImpl implements ContactService{
@Autowired
private ContactRepository contactRepository;
	@Override
	public Contact createcontact(Contact contact) {
		
		return contactRepository.save(contact);
	}
	@Override
	public List<Contact> getAllContact() {
	
		return contactRepository.findAll();
	}
	@Override
	public Contact UpdateContact(int id, Contact newcontact) {
	Contact  contactdata=	contactRepository.findById(id).orElse(null);
	if(contactdata!=null) {
		
		return contactRepository.save(newcontact);
	}
		 throw new RuntimeException("contact not found id:"+id);
	}
	@Override
	public void DeleteContact(int id) {
		
	 contactRepository.deleteById(id) ;
	}

}

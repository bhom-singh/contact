package in.sp.main.service;

import java.util.List;

import in.sp.main.entities.Contact;

public interface ContactService {

	Contact createcontact(Contact contact);
	public List<Contact> getAllContact();
	public Contact UpdateContact(int id,Contact contact);
	public void DeleteContact(int id);
	

}

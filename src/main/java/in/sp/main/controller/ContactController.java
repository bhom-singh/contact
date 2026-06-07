package in.sp.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.sp.main.entities.Contact;
import in.sp.main.service.ContactService;

@RestController
public class ContactController {
	@Autowired
	private ContactService contactService;
	@PostMapping("/contact")
public Contact CreateContact(@RequestBody Contact contact) {
	return contactService.createcontact(contact);
	
}
	@GetMapping("/contact")
	public List<Contact> getAllContact() {
		return contactService.getAllContact();
		
	}
	@PutMapping("/contact/{id}")
	public ResponseEntity<Contact> UpdateContact(@PathVariable int id, @RequestBody Contact contact){
		
	Contact updateContact=	contactService.UpdateContact(id, contact);
	if(updateContact!=null) {
		return  ResponseEntity.ok().body(updateContact);
	}else {
		return  ResponseEntity.notFound().build();
	}
	}
	@DeleteMapping("/contact/{id}")
	public ResponseEntity<Void> DeleteContact(@PathVariable  int id){
		
		contactService.DeleteContact(id);
		return  ResponseEntity.noContent().build();
		
	}
	
}

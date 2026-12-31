package com.example.NagarajuStudent.service;
import org.springframework.stereotype.Service;
import com.example.NagarajuStudent.repository.StudentRepo;
import java.util.List;
import com.example.NagarajuStudent.entity.*;

@Service
public class StudentService {
	private final StudentRepo repo;
	
	public StudentService(StudentRepo repo) {
		this.repo=repo;
	}
	
	//getallstudents
	public List<Student> getAllStudents(){
		return repo.findAll();
	}
	
	//getByid
	public Student getById(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	//add
	public Student addStd(Student std) {
		return repo.save(std);
	}
	//deletebyid
	public void deleteById(Long id) {
		repo.deleteById(id);
	}
	
	public Student updateStd(Long id,Student std) {
		
		 Student existing=repo.findById(id).orElse(null);
		 
		 if(existing!=null) {
			 existing.setName(std.getName());
			 existing.setCourse(std.getCourse());
			 existing.setFee(std.getFee());	
			 
			 return repo.save(existing);
		 }	
		 
		 
		 /*
		  public Student updateStd(Long id, Student std) {

    Student existing = repo.findById(id).orElse(null);

    if (existing != null) {

        Student updated = new Student(
            id,
            std.getName(),
            std.getCourse(),
            std.getFee()
        );

        return repo.save(updated);
    }

    return null;
}
		  public Student patchStd(Long id, Student std) {

    Student existing = repo.findById(id).orElse(null);

    if (existing != null) {

        Student updated = new Student(
            id,
            std.getName() != null ? std.getName() : existing.getName(),
            std.getCourse() != null ? std.getCourse() : existing.getCourse(),
            std.getFee() != null ? std.getFee() : existing.getFee()
        );

        return repo.save(updated);
    }

    return null;
}
		  * 
		  * */
		 
		 
		 
		 
		 
		return null;
	}
	
	public Student patchStd(Long id,Student std) {
		Student exists=repo.findById(id).orElse(null);
		
		if(exists!=null) {	
			
			if(std.getName()!=null) {
				exists.setName(std.getName());
			}
			if(std.getCourse()!=null) {
				exists.setCourse(std.getCourse());
			}
			if(std.getFee()!=null) {
				exists.setFee(std.getFee());
			}
			
			return repo.save(exists);
		}
		
		
		return null;
	}

}

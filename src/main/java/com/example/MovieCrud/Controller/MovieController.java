package com.example.MovieCrud.Controller;


import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.MovieCrud.Repository.MovieRepository;
import com.example.MovieCrud.dto.Movie;

import ch.qos.logback.core.model.Model;

@Controller
public class MovieController {
	@Autowired
	MovieRepository movieRepository;
	
	@GetMapping("/")
	public String loadmain() {
		return "main.html";
	}
	
	@GetMapping("/insert")
	public String loadinsertform() {
		return "insert.html";
	}
	
	@PostMapping("/insert")
	public String saverecord(@ModelAttribute Movie movie, ModelMap map) {
		movieRepository.save(movie);
		map.put("message", "Movie  added successfully");
		return "main.html";
	}
	@GetMapping("/fetch")
	public String fetch(ModelMap map) {
		List<Movie> movies=movieRepository.findAll();
		if(movies.isEmpty()) {
			map.put("message", "no records found");
			return "main.html";
		}
		map.put("movies", movies);
		return "fetch.html";
		
	}
	@GetMapping("/delete")
	public String removeById(@RequestParam long id,ModelMap map) {
//		System.out.println(id);
		movieRepository.deleteById(id);
		map.put("message","record deleted");
		return fetch(map);
	}

   @GetMapping("/update")
   public String getUpdateForm(@RequestParam long id, ModelMap model) {
	   Optional<Movie> o=movieRepository.findById(id);
	   model.put("movie", o.get());
	   return "update.html";
   }
		
	
	@PostMapping("/update")
	public String update(@ModelAttribute Movie movie) {
		movieRepository.save(movie);
		return "redirect:/fetch";
	}
	

}

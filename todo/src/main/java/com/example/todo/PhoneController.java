package com.example.todo;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/phones")
public class PhoneController {

    private final PhoneRepository phoneRepository;

    public PhoneController(PhoneRepository phoneRepository) {
        this.phoneRepository = phoneRepository;
    }

    @GetMapping
    public List<Phone> getAllPhones() {
        return phoneRepository.findAll();
    }

    @PostMapping
    public Phone createPhone(@RequestBody Phone phone) {
        return phoneRepository.save(phone);
    }

    @GetMapping("/{id}")
    public Phone getPhoneById(@PathVariable Long id) {
        return phoneRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Phone updatePhone(@PathVariable Long id, @RequestBody Phone phoneData) {
        Phone phone = phoneRepository.findById(id).orElse(null);

        if (phone == null) {
            return null;
        }

        phone.setName(phoneData.getName());
        phone.setBrand(phoneData.getBrand());
        phone.setPrice(phoneData.getPrice());
        phone.setStock(phoneData.getStock());
        phone.setImageUrl(phoneData.getImageUrl());
        phone.setDescription(phoneData.getDescription());

        return phoneRepository.save(phone);
    }

    @DeleteMapping("/{id}")
    public String deletePhone(@PathVariable Long id) {
        phoneRepository.deleteById(id);
        return "Deleted phone with id: " + id;
    }
}
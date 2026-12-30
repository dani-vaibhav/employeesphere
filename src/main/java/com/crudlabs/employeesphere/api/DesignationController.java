package com.crudlabs.employeesphere.api;

import com.crudlabs.employeesphere.domain.Designation;
import com.crudlabs.employeesphere.repo.DesignationRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/designations")
public class DesignationController {
    private final DesignationRepository repository;

    public DesignationController(DesignationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Designation> list(@RequestParam(defaultValue = "20") int limit, @RequestParam(defaultValue = "0") int offset) {
        int page = offset / Math.max(limit, 1);
        return repository.findAll(PageRequest.of(page, Math.min(Math.max(limit, 1), 100))).getContent();
    }

    @GetMapping("/{id}")
    public Designation get(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException("designation not found"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Designation create(@Valid @RequestBody Designation body) {
        return repository.save(body);
    }

    @PutMapping("/{id}")
    public Designation update(@PathVariable Long id, @Valid @RequestBody Designation body) {
        Designation current = get(id);
        current.setTitle(body.getTitle());
        return repository.save(current);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("designation not found");
        }
        repository.deleteById(id);
    }
}
